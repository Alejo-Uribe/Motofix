package com.tienda.Motofix.controladores;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.tienda.Motofix.repositorios.ClienteRepositorio;
import com.tienda.Motofix.model.Cliente;

@Controller
@RequestMapping("/clientes")
public class ClienteControlador {
    
    private final ClienteRepositorio clienteRepositorio;

    public ClienteControlador(ClienteRepositorio clienteRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
    }

    @GetMapping
    public String ListarClientes(Model model) {
        model.addAttribute("clientes", clienteRepositorio.findAll());
        return "clientes/listar";
    }
    @GetMapping("/nuevo")
    public String NuevoCliente(Model model){
        model.addAttribute("cliente", new Cliente());
        return "clientes/nuevo";
    }
    @PostMapping("/guardar")
    public String GuardarCliente(@ModelAttribute Cliente cliente){
        clienteRepositorio.save(cliente);
        return "redirect:/clientes";
        }

   @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable int id) {
        clienteRepositorio.deleteById(id);
        return "redirect:/clientes";
    }
}
