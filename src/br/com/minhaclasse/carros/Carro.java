package br.com.minhaclasse.carros;

import java.util.ArrayList;
import java.util.List;

public class Carro {
    String modelo;
    private double precoAno1;
    private double precoAno2;
    private double precoAno3;

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double[] getPrecos (){
      return new double[] {this.precoAno1, this.precoAno2, this.precoAno3};
    };
    public void setPrecos(double[] precos) {
        this.precoAno1 = precos[0];
        this.precoAno2 = precos[1];
        this.precoAno3 = precos[2];
    }

    public double getPrecoMedioPorAno() {
        if (this.precoAno1 != 0 && this.precoAno2 != 0 && this.precoAno3 != 0){
            return (this.precoAno1 + this.precoAno2 + this.precoAno3)/3;
        }
        else {
            System.out.println("Não temos todos os precos de todos anos ainda, por favor aguarde informações atualizadas!.");
            return 0;
        }
    }
}
