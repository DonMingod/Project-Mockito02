package com.huisa.service;

import com.huisa.model.Cliente;
import com.huisa.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public List<Cliente> list(){
        return clienteRepository.findAll();
    }

    public Cliente create (Cliente cliente){
        return clienteRepository.save(cliente);
    }

    public Cliente buscar (Long id){
        return clienteRepository.findById(id).orElse(null);
    }

    public Cliente update (Long id , Cliente cliente){
        cliente.setId(id);
        return clienteRepository.save(cliente);
    }

    public boolean delete (Long id ){
        if (clienteRepository.existsById(id)){
            clienteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
