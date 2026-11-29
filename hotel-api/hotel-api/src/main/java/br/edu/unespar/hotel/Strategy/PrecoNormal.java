package br.edu.unespar.hotel.Strategy;

public class PrecoNormal implements EstrategiaPreco {

    @Override
    public double calcular(double valorDiariaBase, int dias) {
        return valorDiariaBase * dias;
    }
}