package br.edu.unespar.hotel.Strategy;

public class PrecoPromocional implements EstrategiaPreco {

    @Override
    public double calcular(double valorDiariaBase, int dias) {
        double totalBruto = valorDiariaBase * dias;
        return totalBruto * 0.85; 
    }
}