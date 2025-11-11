package com.huisa.controller;

import com.huisa.model.Cliente;
import com.huisa.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/")
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping
    public List<Cliente> list(){
        return clienteService.list();
    }

    @PostMapping
    public Cliente create (@RequestBody Cliente cliente){
        return clienteService.create(cliente);
    }

    @GetMapping("/{id}")
    public Cliente search (@PathVariable Long id){
        return  clienteService.buscar(id);
    }
    @PutMapping("/{id}")
    public Cliente update(@PathVariable Long id, @RequestBody Cliente cliente) {
        return clienteService.update(id, cliente);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return clienteService.delete(id);
    }
}
