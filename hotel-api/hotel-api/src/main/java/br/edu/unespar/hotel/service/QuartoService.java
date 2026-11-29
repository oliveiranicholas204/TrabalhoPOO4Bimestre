package br.edu.unespar.hotel.service;  

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import br.edu.unespar.hotel.Strategy.EstrategiaPreco;
import br.edu.unespar.hotel.Strategy.PrecoNormal;
import br.edu.unespar.hotel.Strategy.PrecoPromocional;
import br.edu.unespar.hotel.model.Disponibilidade;
import br.edu.unespar.hotel.model.Quarto;
import br.edu.unespar.hotel.model.Tipo;
import br.edu.unespar.hotel.model.TipoTarifa;

@Service
public class QuartoService {

    private final List<Quarto> quartos = new ArrayList<>();
    private Integer proximoId = 1;

    public QuartoService() {
        quartos.add(new Quarto(proximoId++, 101, 180.0, Tipo.SIMPLES, Disponibilidade.DISPONIVEL));
        quartos.add(new Quarto(proximoId++, 102, 250.0, Tipo.DUPLO, Disponibilidade.OCUPADO));
        quartos.add(new Quarto(proximoId++, 103, 280.0, Tipo.DUPLO, Disponibilidade.DISPONIVEL));
    }

    public List<Quarto> listar() {
        return quartos;
    }
    
    public Quarto buscarPorId(Integer id) {
        if (id == null) {
            return null;
        }
        return quartos.stream().filter(q -> id.equals(q.getId())).findFirst().orElse(null);
    }
    
    public Quarto adicionar(Quarto quarto) {
        quarto.setId(proximoId++);
        if (quarto.getDisponibilidade() == null) {
            quarto.setDisponibilidade(Disponibilidade.DISPONIVEL);
        }
        quartos.add(quarto);
        return quarto;
    }

    public Quarto atualizar(Integer id, Quarto novosDados) {    
        Quarto quarto = buscarPorId(id);  
        if (quarto == null) {  
            return null;  
        }        
        quarto.setNumero(novosDados.getNumero());  
        quarto.setValorDiaria(novosDados.getValorDiaria());  
        quarto.setTipo(novosDados.getTipo());
        quarto.setDisponibilidade(novosDados.getDisponibilidade());  
        return quarto;  
    }
    
    public boolean remover(Integer id) {  
        return quartos.removeIf(q -> q.getId().equals(id));  
    }
    
    public List<Quarto> buscarPorTipo(Tipo tipo) {  
        return quartos.stream().filter(q -> q.getTipo() == tipo).toList();  
    }

    public List<Quarto> buscarDisponiveis() {
        return quartos.stream().filter(q -> q.getDisponibilidade() == Disponibilidade.DISPONIVEL).toList();
    }

    public List<Quarto> consultar(Tipo tipo, Double valorMaximo, Disponibilidade disponibilidade) {
        Predicate<Quarto> filtro = q -> true;

        if (tipo != null) {
            filtro = filtro.and(q -> q.getTipo() == tipo);
        }
        if (valorMaximo != null) {
            filtro = filtro.and(q -> q.getValorDiaria() <= valorMaximo);
        }
        if (disponibilidade != null) {
            filtro = filtro.and(q -> q.getDisponibilidade() == disponibilidade);
        }

        return quartos.stream().filter(filtro).toList();
    }

    public Double calcularPreco(Integer idQuarto, int dias, TipoTarifa tipoTarifa) {
        Quarto quarto = buscarPorId(idQuarto);
        if (quarto == null) {
            return null; 
        }

        EstrategiaPreco estrategia;
        if (tipoTarifa == TipoTarifa.PROMOCIONAL) {
            estrategia = new PrecoPromocional();
        } else {
            estrategia = new PrecoNormal();
        }

        return estrategia.calcular(quarto.getValorDiaria(), dias);
    }
}