package Entities;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Aluguel {
    private CadastroFrota carro;
    private CadastroCliente cliente;
    private LocalDate dataInicio;
    private LocalDate dataTerminoPrevisto;
    private LocalDate dataTerminoReal;
    private double desconto;
    private double valorFinal;

    public Aluguel(CadastroFrota carro, CadastroCliente cliente, LocalDate dataInicio, LocalDate dataTerminoPrevisto) {
        this.carro = carro;
        this.cliente = cliente;
        this.dataInicio = dataInicio;
        this.dataTerminoPrevisto = dataTerminoPrevisto;
        this.carro.setAlugado(true);
    }

    public CadastroFrota getCarro() { return carro; }

    public void finalizarAluguel(LocalDate dataTerminoReal, double desconto) {
        this.dataTerminoReal = dataTerminoReal;
        this.desconto = desconto;
        this.carro.setAlugado(false);
        calcularValorFinal();
    }

    private void calcularValorFinal() {
        long diasPrevistos = ChronoUnit.DAYS.between(dataInicio, dataTerminoPrevisto);
        if (diasPrevistos == 0) diasPrevistos = 1;

        double valorBase = diasPrevistos * carro.getValorDiaria();

        long diasReais = ChronoUnit.DAYS.between(dataInicio, dataTerminoReal);
        if (diasReais == 0) diasReais = 1;

        double valorAtraso = 0;
        if (diasReais > diasPrevistos) {
            long diasAtraso = diasReais - diasPrevistos;
            double taxaAtraso = carro.isPremium() ? 1.5 : 1.2;
            valorAtraso = diasAtraso * (carro.getValorDiaria() * taxaAtraso);
        }

        this.valorFinal = (valorBase + valorAtraso) - desconto;
    }

    @Override
    public String toString() {
        return "Veículo: " + carro.getModelo() + " | Início: " + dataInicio + " | Fim Previsto: " + dataTerminoPrevisto + " | Fim Real: " + (dataTerminoReal != null ? dataTerminoReal : "Em andamento") + " | Valor Final: R$" + valorFinal;
    }
}