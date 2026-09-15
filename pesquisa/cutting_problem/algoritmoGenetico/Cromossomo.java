package cutting_problem.algoritmoGenetico;

import cutting_problem.Start;
import cutting_problem.criaInstancia.ReaderInstancia;
import cutting_problem.criaInstancia.Peca;

public class Cromossomo {

    private int[] genes;
    private int tamanho;
    private int avaliacao;

    public Cromossomo(Cromossomo cromossomo) {
        this.genes = cromossomo.getGenes().clone();
        this.avaliacao = 0;
        this.tamanho = this.genes.length;
    }

    public Cromossomo(Peca[] pecas) {
        genes = new int[pecas.length];
        this.tamanho = genes.length;

        int i = 1;
        for (; i <= tamanho; i++) {
            genes[i - 1] = i;
        }

        for (i = 0; i < tamanho / 2 + 5; i++) {
            int j = Start.RAND.nextInt(tamanho);
            int k = Start.RAND.nextInt(tamanho);
            int chave = genes[j];
            genes[j] = genes[k];
            genes[k] = chave;
        }
    }

    public int avaliacao(Peca[] pecas) {
        int larguraPlaca = ReaderInstancia.LARGURAPLACA;
        int comprimentoPlaca = ReaderInstancia.COMPRIMENTOPLACA;
        int placas = 1;
        int chave = 0;
        int maxAltura = 0;
       
        for (int i = 0; i < this.tamanho; i++) {
            chave = genes[i];
            if (pecas[chave - 1].getComprimento() <= comprimentoPlaca){
                if (pecas[chave - 1].getLargura() <= larguraPlaca){
                    comprimentoPlaca = comprimentoPlaca - pecas[chave - 1].getComprimento();
                    if (pecas[chave - 1].getLargura() > maxAltura){
                        maxAltura = pecas[chave - 1].getLargura();
                    }
                }else{
                    comprimentoPlaca = ReaderInstancia.COMPRIMENTOPLACA;
                    larguraPlaca = ReaderInstancia.LARGURAPLACA;
                    maxAltura = 0;
                    ++placas;
                    --i;
                }
            }else{
                comprimentoPlaca = ReaderInstancia.COMPRIMENTOPLACA;
                larguraPlaca = larguraPlaca - maxAltura;
                maxAltura = 0;
                --i;
            }
        }

        if (maxAltura != 0){
            larguraPlaca = larguraPlaca - maxAltura;
        }
        this.avaliacao = ReaderInstancia.LARGURAPLACA * placas - larguraPlaca;
        return this.avaliacao;
    }

    public int[] getGenes() {
        return this.genes;
    }

    public int getGenePosicao(int pos) {
        return this.genes[pos];
    }

    public void setGenePosicao(int pos, int valor) {
        this.genes[pos] = valor;
    }

    public int getValorAvaliacao() {
        return this.avaliacao;
    }

    public int getTamanho() {
        return this.tamanho;
    }
    
    public void printar(){
        System.out.print("\n[");
        for (int i = 0; i < this.tamanho; i++){
            System.out.printf(" %d", genes[i]);
        }
        System.out.println("]");
    }
    
    
}
