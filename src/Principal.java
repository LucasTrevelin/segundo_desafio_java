import br.com.minhaclasse.carros.CalculadoraDePrecos;
import br.com.minhaclasse.carros.Carro;
import br.com.minhaclasse.carros.ModeloCarro;
import br.com.minhaclasse.carros.PrecoAno;

public class Principal {
    public static void main(String[] args) {
        Carro meuCarro = new Carro();
        meuCarro.setModelo("Fox");
        meuCarro.setPrecos(new double[] {15000.500, 16000.600, 17000.700});
        double media = meuCarro.getPrecoMedioPorAno();


        ModeloCarro meuModelo = new ModeloCarro();
        meuModelo.setModelo("Fox Highlight - serie 12345");
        meuModelo.setPrecos(new double[] {15000.500, 16000.600, 17000.700});
        meuModelo.setCustoEspecificoDeAssinaturaDaSerie(1000.800);
        double mediaEspecifica = meuModelo.getPrecoMedioPorAno();

        System.out.println("O custo médio entre os três últimos anos foi: " + media);
        System.out.println("O custo médio ESPECÍFICO entre os três últimos anos foi: " + mediaEspecifica);

        CalculadoraDePrecos calcula = new CalculadoraDePrecos();
        calcula.calculaMenorPreco(meuModelo, meuModelo.getPrecos());
        calcula.calculaMaiorPreco(meuCarro, meuCarro.getPrecos());

    }
}