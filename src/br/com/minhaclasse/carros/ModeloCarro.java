package br.com.minhaclasse.carros;

public class ModeloCarro extends Carro{
    private String numeroDeSerie;
    private boolean temCorreiaBanhadaAOleo;
    private double custoEspecificoDeAssinaturaDaSerie;

    public void setCustoEspecificoDeAssinaturaDaSerie(double custoEspecificoDeAssinaturaDaSerie) {
        this.custoEspecificoDeAssinaturaDaSerie = custoEspecificoDeAssinaturaDaSerie;
    }

    @Override
    public double getPrecoMedioPorAno(){
        double media = super.getPrecoMedioPorAno();
        return media + custoEspecificoDeAssinaturaDaSerie;
    }
}

