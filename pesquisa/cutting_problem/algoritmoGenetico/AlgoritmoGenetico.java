package cutting_problem.algoritmoGenetico;

import cutting_problem.Start;
import cutting_problem.criaInstancia.Peca;
import java.util.Random;

public class AlgoritmoGenetico {

    private int tamanhoPopulacao;
    private int geracoes;
    private double taxaMutacao;
    private Cromossomo[] populacao, novaPopulacao;

    public AlgoritmoGenetico(
        int tamanhoPopulacao,
        int geracoes,
        double taxaMutacao
    ) {
        this.tamanhoPopulacao = tamanhoPopulacao;
        this.geracoes = geracoes;
        this.taxaMutacao = taxaMutacao;
        this.populacao = new Cromossomo[tamanhoPopulacao];
        this.novaPopulacao = new Cromossomo[tamanhoPopulacao];
    }

    public void inicializar(Peca[] pecas) {
        int sum = 0;
        int pai1, pai2;
        Cromossomo filho = null;

        inicializarPopulacao(pecas);

        for (int i = 0; i < this.geracoes; i++) {
            sum = avaliarPopulacao(pecas);

            for (int j = 0; j < this.tamanhoPopulacao; j++) {
                pai1 = selecaoRoleta(sum);
                pai2 = selecaoRoleta(sum);
            
                filho = crossoverUmPonto(pai1, pai2);
                filho = mutacao(filho);
                
                this.novaPopulacao[j] = filho;
            }
            for (int k = 0; k < this.tamanhoPopulacao; k++) {
                this.populacao[k] = this.novaPopulacao[k];
            }
        }
        Cromossomo melhorSolucao = verificarMelhor(populacao);
        System.out.printf("%d;", melhorSolucao.avaliacao(pecas));
    }

    public void inicializarPopulacao(Peca[] pecas) {
        Cromossomo individuo;

        for (int i = 0; i < this.tamanhoPopulacao; i++) {
            individuo = new Cromossomo(pecas);
            this.populacao[i] = individuo;
        }
    }

    public int avaliarPopulacao(Peca[] pecas) {
        int sum = 0;

        for (Cromossomo cromossomo : this.populacao) {
            sum += cromossomo.avaliacao(pecas);
        }
        return sum;
    }

    public int selecaoRoleta(int total) {
        int escolhido;
        int sum = 0;
        int count = 0;

        escolhido = Start.RAND.nextInt(total);

        for (Cromossomo cromossomo : this.populacao) {
            if (sum + cromossomo.getValorAvaliacao() > escolhido) {
                return count;
            }
            sum += cromossomo.getValorAvaliacao();
            count++;
        }
        return 0;
    }
    
    public Cromossomo mutacao(Cromossomo filho) {
        int size = filho.getTamanho();
        int pos = 0;
        int key = 0;
        for (int i = 0; i < size; i++) {
            if (Start.RAND.nextDouble() < this.taxaMutacao) {
                pos = Start.RAND.nextInt(size);
                key = filho.getGenePosicao(i);
                filho.setGenePosicao(i, filho.getGenePosicao(pos));
                filho.setGenePosicao(pos, key);
            }
        }
        return filho;
    }
    
    public Cromossomo crossoverUmPonto(int pai1, int pai2) {
        int size = populacao[pai1].getTamanho();
        Cromossomo filho = new Cromossomo(populacao[pai1]);
        
        int pontoEscolhido = (Start.RAND.nextInt(size - 2)) + 1;
     
        int j = 0;
        for (int i = pontoEscolhido; i < size; ) {
            filho.setGenePosicao(i, populacao[pai2].getGenePosicao(j));

            
            boolean aux = false;
            for (int k = 0; k < i; k++) {
                if (filho.getGenePosicao(k) == filho.getGenePosicao(i)) {
                    aux = true;
                    j++;
                    break;
                }
            }
            if (!aux) i++;
        }
        
        return filho;
    }

    public Cromossomo verificarMelhor(Cromossomo[] populacao) {
        int melhorValor = populacao[0].getValorAvaliacao();
        Cromossomo melhorSolucao = populacao[0];

        for (Cromossomo c : populacao) {
            if (c.getValorAvaliacao() < melhorValor) {
                melhorValor = c.getValorAvaliacao();
                melhorSolucao = c;
            }
        }
        return melhorSolucao;
    }
}

