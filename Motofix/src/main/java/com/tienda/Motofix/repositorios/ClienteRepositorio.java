package com.tienda.Motofix.repositorios;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tienda.Motofix.model.Cliente;

public interface ClienteRepositorio extends JpaRepository<Cliente, Integer> {
    
}
