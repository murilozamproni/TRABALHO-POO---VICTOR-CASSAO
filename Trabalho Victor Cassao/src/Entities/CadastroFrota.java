package Entities;

public class CadastroFrota {
    private String marca;
    private String modelo;
    private int ano;
    private String placa;
    private boolean alugado;
    private double valorDiaria;
    private boolean premium;

    public CadastroFrota(String marca, String modelo, int ano, String placa, boolean alugado, double valorDiaria, boolean premium){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.placa = placa;
        this.alugado = alugado;
        this.valorDiaria = valorDiaria;
        this.premium = premium;
    }

    public void setMarca(String marca){ this.marca = marca; }
    public String getMarca(){ return marca; }

    public void setModelo(String modelo){ this.modelo = modelo; }
    public String getModelo(){ return modelo; }

    public void setAno(int ano){ this.ano = ano; }
    public int getAno(){ return ano; }

    public void setPlaca(String placa){ this.placa = placa; }
    public String getPlaca(){ return placa; }

    public void setAlugado(boolean alugado){ this.alugado = alugado; }
    public boolean getAlugado(){ return alugado; }

    public void setValorDiaria(double valorDiaria){ this.valorDiaria = valorDiaria; }
    public double getValorDiaria(){ return valorDiaria; }

    public void setPremium(boolean premium){ this.premium = premium; }
    public boolean isPremium(){ return premium; }

    @Override
    public String toString() {
        return marca + " " + modelo + " (" + ano + ") - Placa: " + placa + " - Diária: R$" + valorDiaria + (premium ? " [Premium]" : " [Comum]") + (alugado ? " [ALUGADO]" : " [DISPONÍVEL]");
    }
}