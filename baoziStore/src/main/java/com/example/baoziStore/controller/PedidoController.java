package com.example.baoziStore.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.baoziStore.model.Cliente;
import com.example.baoziStore.model.Pedido;
import com.example.baoziStore.model.Produto;
import com.example.baoziStore.repository.ClienteRepository;
import com.example.baoziStore.repository.PedidoRepository;
import com.example.baoziStore.repository.ProdutoRepository;

@RestController
@RequestMapping({"/pedidos"})
public class PedidoController {

	private ClienteRepository clienteRepository;
	private ProdutoRepository produtoRepository;
	private PedidoRepository pedidoRepository;
	
	public PedidoController(ClienteRepository clienteRepository, ProdutoRepository produtoRepository,
			PedidoRepository pedidoRepository) {
		this.clienteRepository = clienteRepository;
		this.produtoRepository = produtoRepository;
		this.pedidoRepository = pedidoRepository;
	}
	
	@GetMapping
	public List<?> findAll(){
		return pedidoRepository.findAll();
	}
	
	@GetMapping(path = "/{id}")
	public ResponseEntity<?> findById(@PathVariable long id){
		return pedidoRepository.findById(id).map(record -> ResponseEntity.ok().body(record)).orElse(ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public ResponseEntity<?> create(@RequestBody Pedido pedido) {
		Optional<Cliente> cliente = clienteRepository.findById(pedido.getCliente().getId());
		Optional<Produto> produto = produtoRepository.findById(pedido.getProduto().getId());
		
		if(cliente.isPresent() && produto.isPresent()) {
			pedido.setCliente(cliente.get());
			pedido.setProduto(produto.get());
			return ResponseEntity.ok().body(pedidoRepository.save(pedido));
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping(path = "/{id}")
	public ResponseEntity<?> delete(@PathVariable long id){
		return pedidoRepository.findById(id).map(record -> {
			pedidoRepository.deleteById(id);
			return ResponseEntity.ok().build();
		}).orElse(ResponseEntity.notFound().build());
	}
}
