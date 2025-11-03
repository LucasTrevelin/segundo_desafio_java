package br.com.minhaclasse.carros;

public class CalculadoraDePrecos {
    private double menorPreco;
    private double maiorPreco;

    public void calculaMenorPreco(Carro carro, double[] precos){
        double menor = precos[0];
        for (double preco : precos){
            if (preco < menor){
                menor = preco;
            }
            this.menorPreco = menor;
        }
        System.out.println("O menor preço entre os ano foi: "+ menorPreco);
    }

    public void calculaMaiorPreco(Carro carro, double[] precos){
        double maior = precos[0];
        for (double preco : precos){
            if (preco > maior){
                maior = preco;
            }
            this.maiorPreco = maior;
        }
        System.out.println("O maior preço entre os ano foi: "+ maiorPreco);
    }
}
