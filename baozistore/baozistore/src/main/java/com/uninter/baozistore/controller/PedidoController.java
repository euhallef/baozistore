package com.uninter.baozistore.controller;

import com.uninter.baozistore.dto.PedidoRequestDTO;
import com.uninter.baozistore.dto.PedidoResponseDTO;
import com.uninter.baozistore.exception.ResourceNotFoundException;
import com.uninter.baozistore.model.Cliente;
import com.uninter.baozistore.model.Pedido;
import com.uninter.baozistore.model.Produto;
import com.uninter.baozistore.repository.ClienteRepository;
import com.uninter.baozistore.repository.PedidoRepository;
import com.uninter.baozistore.repository.ProdutoRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints REST para o registro de pedidos da Baozi Store.
 * Um pedido liga um cliente a um produto em determinada quantidade.
 * Base: /api/pedidos
 */
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoController(PedidoRepository pedidoRepository,
                             ClienteRepository clienteRepository,
                             ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    // POST /api/pedidos - criar
    @PostMapping
    public ResponseEntity<PedidoResponseDTO> criar(@RequestBody @Valid PedidoRequestDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente nao encontrado com id: " + dto.getClienteId()));

        Produto produto = produtoRepository.findById(dto.getProdutoId())
                .orElseThrow(() -> new ResourceNotFoundException("Produto nao encontrado com id: " + dto.getProdutoId()));

        Pedido pedido = new Pedido(cliente, produto, dto.getQuantidade());
        Pedido salvo = pedidoRepository.save(pedido);

        return ResponseEntity.status(HttpStatus.CREATED).body(new PedidoResponseDTO(salvo));
    }

    // GET /api/pedidos - listar todos
    @GetMapping
    public ResponseEntity<List<PedidoResponseDTO>> listarTodos() {
        List<PedidoResponseDTO> pedidos = pedidoRepository.findAll()
                .stream()
                .map(PedidoResponseDTO::new)
                .toList();
        return ResponseEntity.ok(pedidos);
    }

    // GET /api/pedidos/{id} - consultar por id
    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> buscarPorId(@PathVariable Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido nao encontrado com id: " + id));
        return ResponseEntity.ok(new PedidoResponseDTO(pedido));
    }

    // PUT /api/pedidos/{id} - atualizar (opcional)
    @PutMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid PedidoRequestDTO dto) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido nao encontrado com id: " + id));

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente nao encontrado com id: " + dto.getClienteId()));
        Produto produto = produtoRepository.findById(dto.getProdutoId())
                .orElseThrow(() -> new ResourceNotFoundException("Produto nao encontrado com id: " + dto.getProdutoId()));

        pedido.setCliente(cliente);
        pedido.setProduto(produto);
        pedido.setQuantidade(dto.getQuantidade());

        return ResponseEntity.ok(new PedidoResponseDTO(pedidoRepository.save(pedido)));
    }

    // DELETE /api/pedidos/{id} - apagar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Pedido nao encontrado com id: " + id);
        }
        pedidoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
