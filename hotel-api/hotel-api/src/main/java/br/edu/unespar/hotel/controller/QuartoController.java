package br.edu.unespar.hotel.controller;

import br.edu.unespar.hotel.service.QuartoService;
import br.edu.unespar.hotel.model.Disponibilidade;
import br.edu.unespar.hotel.model.Quarto;
import br.edu.unespar.hotel.model.Tipo;
import br.edu.unespar.hotel.model.TipoTarifa;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController  
@RequestMapping("/quartos")  
public class QuartoController {  
  
    private final QuartoService service;  
  
    public QuartoController(QuartoService service) {  
        this.service = service;  
    }  
    
  @GetMapping 
  public List<Quarto> listar() {
      return service.listar();
  }

  @GetMapping("/disponiveis")
  public List<Quarto> listarDisponiveis() {
      return service.buscarDisponiveis();
  }

  @GetMapping("/consulta")
  public List<Quarto> consultar(
          @RequestParam(required = false) Tipo tipo,
          @RequestParam(required = false) Double valorMaximo,
          @RequestParam(required = false) Disponibilidade disponibilidade) {
      return service.consultar(tipo, valorMaximo, disponibilidade);
  }

  @GetMapping("/{id}/preco")
  public Double calcularPreco(
          @PathVariable Integer id,
          @RequestParam int dias,
          @RequestParam TipoTarifa tipoTarifa) {
      return service.calcularPreco(id, dias, tipoTarifa);
  }
  
  @GetMapping("/{id}")
  public Quarto buscar(@PathVariable Integer id) {
      return service.buscarPorId(id);
  }
  
  @PostMapping  
  public Quarto adicionar(@RequestBody Quarto quarto) {  
      return service.adicionar(quarto);  
  }
  
  @PutMapping("/{id}")
  public Quarto atualizar(@PathVariable Integer id, @RequestBody Quarto quarto) {
      return service.atualizar(id, quarto);
  }
  
  @DeleteMapping("/{id}")
  public void remover(@PathVariable Integer id) {
      service.remover(id);
  }
  
  @GetMapping("/tipo")  
  public List<Quarto> buscarPorTipo(@RequestParam Tipo tipo) {  
      return service.buscarPorTipo(tipo);  
  }
}