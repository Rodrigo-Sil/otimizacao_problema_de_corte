package cutting_problem;
import cutting_problem.criaInstancia.ReaderInstancia;
import cutting_problem.criaInstancia.Peca;
import cutting_problem.grasp.Grasp;
import cutting_problem.algoritmoGenetico.AlgoritmoGenetico;
import java.util.Random;
import java.io.IOException;

public class Start {
    public static Random RAND = new Random();
    public static void main(String[] args) throws IOException {
        int alg = Integer.parseInt(args[0]);
        RAND.setSeed(Integer.parseInt(args[1]));
        String arquivo = args[2];
        int tamanhoPopulacao, geracoes;
        double taxaMutacao;
        int numIteracoesGasp = 100;
        tamanhoPopulacao = 100;
        geracoes = 100;
        taxaMutacao = 0.1;
        long inicio, fim, duracaoNano, duracaoMillis;
        Peca[] pecas = ReaderInstancia.createVector(arquivo);
        Grasp grasp;
        
        
        switch(alg) {
            case 1:
            case 2:
            case 3:
                System.out.printf("%d;%s;%s;", alg, args[1], arquivo);
                inicio = System.nanoTime();
                grasp = new Grasp(pecas);
                grasp.inicializar(numIteracoesGasp, pecas, alg);
                fim = System.nanoTime();
                duracaoNano = fim - inicio;
                duracaoMillis = duracaoNano / 1_000_000;
                System.out.printf("%d\n", duracaoMillis);
                break;
            case 4:
                System.out.printf("%d;%s;%s;", alg, args[1], arquivo);
                inicio = System.nanoTime();
                AlgoritmoGenetico algoritimoGenetico = new AlgoritmoGenetico(tamanhoPopulacao, geracoes, taxaMutacao);
                algoritimoGenetico.inicializar(pecas);
                fim = System.nanoTime();
                duracaoNano = fim - inicio;
                duracaoMillis = duracaoNano / 1_000_000;
                System.out.printf("%d\n", duracaoMillis);
                break;
            case 5:
                System.out.printf("%d;%s;%s;", alg, args[1], arquivo);
                inicio = System.nanoTime();
                grasp = new Grasp(pecas);
                grasp.inicializar(numIteracoesGasp, pecas, alg);
                fim = System.nanoTime();
                duracaoNano = fim - inicio;
                duracaoMillis = duracaoNano / 1_000_000;
                System.out.printf("%d\n", duracaoMillis);
                break;
        }
    }
}
