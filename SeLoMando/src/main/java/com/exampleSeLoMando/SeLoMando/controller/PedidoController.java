package com.exampleSeLoMando.SeLoMando.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exampleSeLoMando.SeLoMando.model.Pedido;
import com.exampleSeLoMando.SeLoMando.service.PedidoService;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("api/v1/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public List<Pedido> listaPedido(){
        return pedidoService.getPedidos();
    }

    // le cambié "equipaje" a String para que devuelva el mensaje del service

    @PostMapping
    public Pedido agregarPedido(@RequestBody Pedido pedido){
        return pedidoService.savePedido(pedido);
    }

    @GetMapping("{id}")
    public Pedido buscarPedido(@PathVariable Integer id){
        return pedidoService.getPedido(id);
    }

    @PutMapping("{id}")
    public Pedido actualizarPedido(@PathVariable Integer id, @RequestBody Pedido pedido){
        return pedidoService.updatePedido(pedido);
    }

    @DeleteMapping("{id}")
    public String eliminarPedido(@PathVariable Integer id){
        return pedidoService.deletePedido(id);
        
    }

    @GetMapping("/historial/{rut_cliente}")
    public int historialClientes(@PathVariable String rut_cliente) {
        return pedidoService.getHistorialClientes(rut_cliente);
    }
    

}
