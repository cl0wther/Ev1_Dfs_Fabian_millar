package com.example.Prueba_Fabian_millar.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Prueba_Fabian_millar.model.Pedidos;
import com.example.Prueba_Fabian_millar.service.PedidosService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/pedidos")
public class PedidosController {

    @Autowired
    private PedidosService pedidoService;

    @GetMapping
    public ResponseEntity<List<Pedidos>> listarPedidos() {
        return ResponseEntity.ok(pedidoService.getPedidos());
    }

    @GetMapping("{id}")
    public ResponseEntity<Pedidos> buscarPedido(@PathVariable int id) {
        return ResponseEntity.ok(pedidoService.getPedidoPorId(id));
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Pedidos>> listarPorCliente(@PathVariable int clienteId) {
        return ResponseEntity.ok(pedidoService.getPedidosPorCliente(clienteId));
    }

    @GetMapping("/total")
    public ResponseEntity<Integer> totalPedidos() {
        return ResponseEntity.ok(pedidoService.totalPedidos());
    }

    @PostMapping
    public ResponseEntity<Pedidos> agregarPedido(@Valid @RequestBody Pedidos pedido) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.savePedido(pedido));
    }

    @PutMapping("{id}")
    public ResponseEntity<Pedidos> actualizarPedido(@PathVariable int id, @Valid @RequestBody Pedidos pedido) {
        return ResponseEntity.ok(pedidoService.updatePedido(id, pedido));
    }


    @PutMapping("{id}/estado")
    public ResponseEntity<Pedidos> cambiarEstado(@PathVariable int id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(pedidoService.cambiarEstado(id, body.get("estado")));
    }

    
    @DeleteMapping("{id}")
    public ResponseEntity<Void> eliminarPedido(@PathVariable int id) {
        pedidoService.deletePedido(id);
        return ResponseEntity.noContent().build();
    }
}