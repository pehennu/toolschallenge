package com.br.toolschallenge.controller;

import com.br.toolschallenge.domain.Transacao;
import com.br.toolschallenge.dto.PagamentoRequestDTO;
import com.br.toolschallenge.dto.TransacaoResponseDTO;
import com.br.toolschallenge.dto.TransacaoWrapperDTO;
import com.br.toolschallenge.service.PagamentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transacoes")
@Tag(name = "Transações", description = "Operações de pagamento, estorno e consulta de transações")
public class TransacaoController {

    private final PagamentoService pagamentoService;

    public TransacaoController(PagamentoService pagamentoService) {
        this.pagamentoService = pagamentoService;
    }

    @PostMapping("/pagamentos")
    @Operation(summary = "Realizar pagamento", description = "Processa uma nova transação de pagamento com cartão de crédito")
    public ResponseEntity<TransacaoWrapperDTO<TransacaoResponseDTO>> pagar(
            @RequestBody @Valid TransacaoWrapperDTO<PagamentoRequestDTO> requestWrapper) {

        PagamentoRequestDTO request = requestWrapper.transacao();

        Transacao transacao = pagamentoService.processarPagamento(
                request.id(),
                request.cartao(),
                request.descricao().valor(),
                request.descricao().dataHora(),
                request.descricao().estabelecimento(),
                request.formaPagamento().toDomain()
        );

        TransacaoResponseDTO response = TransacaoResponseDTO.fromDomain(transacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(new TransacaoWrapperDTO<>(response));
    }

    @PostMapping("/{id}/estornos")
    @Operation(summary = "Estornar transação", description = "Realiza o estorno de uma transação autorizada a partir do seu ID")
    public ResponseEntity<TransacaoWrapperDTO<TransacaoResponseDTO>> estornar(@PathVariable String id) {
        Transacao transacaoEstornada = pagamentoService.estornar(id);
        TransacaoResponseDTO response = TransacaoResponseDTO.fromDomain(transacaoEstornada);
        return ResponseEntity.ok(new TransacaoWrapperDTO<>(response));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar por ID", description = "Busca os detalhes de uma transação específica pelo seu identificador")
    public ResponseEntity<TransacaoWrapperDTO<TransacaoResponseDTO>> consultarPorId(@PathVariable String id) {
        Transacao transacao = pagamentoService.buscarPorId(id);
        TransacaoResponseDTO response = TransacaoResponseDTO.fromDomain(transacao);
        return ResponseEntity.ok(new TransacaoWrapperDTO<>(response));
    }

    @GetMapping
    @Operation(summary = "Listar todas as transações", description = "Retorna todas as transações registradas em memória")
    public ResponseEntity<List<TransacaoWrapperDTO<TransacaoResponseDTO>>> consultarTodas() {
        List<TransacaoWrapperDTO<TransacaoResponseDTO>> lista = pagamentoService.listarTodas()
                .stream()
                .map(transacao -> new TransacaoWrapperDTO<>(TransacaoResponseDTO.fromDomain(transacao)))
                .toList();

        return ResponseEntity.ok(lista);
    }
}
