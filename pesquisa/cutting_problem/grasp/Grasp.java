package cutting_problem.grasp;

import cutting_problem.Start;
import cutting_problem.criaInstancia.ReaderInstancia;
import cutting_problem.criaInstancia.Peca;

import java.util.*;

public class Grasp {
    
    private int[] solucaoGrasp;
    private int avaliacao;

    public Grasp(Peca[] pecas) {
        solucaoGrasp = new int[pecas.length];
        this.avaliacao = ReaderInstancia.LARGURAPLACA * 10;
    }

    public void inicializar(int numeroIteracoes, Peca[] pecas, int construcao) {
        int[] solucaoConstrucao = null;
        int[] solucao = null;
        for (int i = 0; i < numeroIteracoes; i++) {

            switch (construcao) {
                case 1:
                    solucaoConstrucao = construirSolucao(pecas);
                    break;
                case 2:
                    solucaoConstrucao = construirSolucaoPrimeiraAleatoria(pecas);                    
                    break;
                case 3:
                    solucaoConstrucao = construirSolucaoAleatoriaUniforme(pecas);
                    break;
                case 5:
                    solucaoConstrucao = construirSolucaoTorneio(pecas);
                    break;

            }
            solucao = buscaLocal(solucaoConstrucao, pecas).clone();
      
            if (avaliacao(solucao, pecas) < this.avaliacao) {
                this.solucaoGrasp = solucao.clone();
                this.avaliacao = avaliacao(this.solucaoGrasp, pecas);
            }
        }
        System.out.printf("%d;",this.avaliacao);
    }

    public int[] construirSolucao(Peca[] pecas) {
        int i = 0, sum = 0, maiorLarguraAtual = 0, tamanho = pecas.length, inicio = 0;
        int[] solucaoConstrucao = new int[tamanho];
        int[] array = new int[tamanho];
        int maiorID = 0;
        maiorLarguraAtual = 0;
        for (; i < tamanho; i++) {
            array[i] = pecas[i].getId();
            if(pecas[i].getLargura() > maiorLarguraAtual) {
                maiorID = pecas[i].getId();
                maiorLarguraAtual = pecas[maiorID - 1].getLargura();
            }
        }
        solucaoConstrucao[0] = maiorID;
        
        inicio = remove(array, tamanho, inicio, maiorID);
        
        for (i = 1; i < tamanho;i++) {
            ArrayList<Integer> listaCandidatos = new ArrayList<>();
            int auxID = 0;
            int auxLargura = 0;
            for (int j = inicio; j < tamanho; j++) {
                int atual = array[j];
                    if (pecas[atual - 1].getLargura() > maiorLarguraAtual) {
                       if (listaCandidatos.isEmpty() && pecas[atual - 1].getLargura() > auxLargura){
                           auxLargura = pecas[atual - 1].getLargura();
                           auxID = atual;
                        }
                        continue;
                    }
                    sum += pecas[atual - 1].getLargura();
                    listaCandidatos.add(atual);
            }
            if (listaCandidatos.isEmpty()) {
                maiorID = auxID;
                maiorLarguraAtual = auxLargura;
                inicio = remove(array, tamanho, inicio, maiorID);
                if(inicio == -1) {
                    solucaoConstrucao[i] = array[tamanho-1];
                    break;
                }
                solucaoConstrucao[i] = maiorID;
            } else{
                int retorno = selecaoRoleta(sum, listaCandidatos, pecas);
                if (retorno != -1) {
                    solucaoConstrucao[i] = retorno;
                    inicio = remove(array, tamanho, inicio, solucaoConstrucao[i]);
                    if(inicio == -1) {
                        solucaoConstrucao[i] = array[tamanho-1];
                        break;
                    }
                    maiorLarguraAtual = pecas[solucaoConstrucao[i] - 1].getLargura();
                    sum = 0;
                }
            }
        }
        return solucaoConstrucao;
    }

    public int[] construirSolucaoPrimeiraAleatoria(Peca[] pecas) {
        int i = 0, sum = 0, tamanho = pecas.length, inicio = 0;
        int[] solucaoConstrucao = new int[tamanho];
        int[] array = new int[tamanho];

        for (; i < tamanho; i++) {
            array[i] = pecas[i].getId();
            
        }
        
        int indicePecaInit = Start.RAND.nextInt(tamanho);

        solucaoConstrucao[0] = indicePecaInit + 1;  

        inicio = remove(array, tamanho, inicio, solucaoConstrucao[0]);
                
        int larguraAtual = pecas[indicePecaInit].getLargura();

        for (i = 1; i < tamanho;i++) {
            ArrayList<Integer> listaCandidatos = new ArrayList<>();
            for (int j = inicio; j < tamanho; j++) {
                int atual = array[j];
                    if (pecas[atual - 1].getLargura() > larguraAtual) {
                        continue;
                    }
                    sum += pecas[atual - 1].getLargura();
                    listaCandidatos.add(atual);
            }
            
            if (listaCandidatos.isEmpty()) {
                int indicePecaRandom = inicio + Start.RAND.nextInt(tamanho - inicio);
                int pecaId = array[indicePecaRandom];
                larguraAtual = pecas[indicePecaRandom].getLargura();
                inicio = remove(array, tamanho, inicio, pecaId);
                if(inicio == -1) {
                    solucaoConstrucao[i] = array[tamanho-1];
                    break;
                }
                solucaoConstrucao[i] = pecaId;
            } else{
                int retorno = selecaoRoleta(sum, listaCandidatos, pecas);
                if (retorno != -1) {
                    solucaoConstrucao[i] = retorno;
                    inicio = remove(array, tamanho, inicio, solucaoConstrucao[i]);
                    if(inicio == -1) {
                        solucaoConstrucao[i] = array[tamanho-1];
                        break;
                    }
                    larguraAtual = pecas[solucaoConstrucao[i] - 1].getLargura();
                    sum = 0;
                }
            }
        }
        return solucaoConstrucao;
    }
 
    public int[] construirSolucaoAleatoriaUniforme(Peca[] pecas) {
        int i = 0;
        int tamanho = pecas.length;
        int[] solucaoConstrucao = new int[tamanho];

        for (; i < tamanho; i++) {
            solucaoConstrucao[i] = pecas[i].getId();
            
        }

        for (i = 0; i < tamanho / 2 + 5; i++) {
            int j = Start.RAND.nextInt(tamanho);
            int k = Start.RAND.nextInt(tamanho);
            int chave = solucaoConstrucao[j];
            solucaoConstrucao[j] = solucaoConstrucao[k];
            solucaoConstrucao[k] = chave;
        }
        return solucaoConstrucao;
    }


    public int[] construirSolucaoTorneio(Peca[] pecas) {
        int tamanho = pecas.length;
        int[] solucaoCostrucao = new int[tamanho];
        int[] array = new int[tamanho];
        int i = 0;
        
        ArrayList<Integer> lista = new ArrayList<>();
        for (; i < tamanho; i++) {
            lista.add(i + 1);
        }

        for(i = 0; i < tamanho; i++)
        {
            if (lista.size() <= 1) {
                solucaoCostrucao[i] = lista.get(0);
                lista.remove(Integer.valueOf(solucaoCostrucao[1]));
                break;
            }
            solucaoCostrucao[i] = lista.get(selecaoTorneio(pecas, lista, 2));
            lista.remove(Integer.valueOf(solucaoCostrucao[i]));
        }
        return solucaoCostrucao;
    }

    public int selecaoTorneio(Peca[] pecas, ArrayList<Integer> lista, int k) {
        int concorrente = 0;
        int escolhidoIndice = Start.RAND.nextInt(lista.size());
        
        for (int i = 0; i < k; i++){
            concorrente = Start.RAND.nextInt(lista.size());
            if (pecas[escolhidoIndice].getLargura() < pecas[concorrente].getLargura()) {
                escolhidoIndice = concorrente;
            }
        }
        return escolhidoIndice;
    }   

    public int selecaoRoleta(int total, ArrayList<Integer> listaCandidatos, Peca[] pecas) {
        int escolhido = Start.RAND.nextInt(total);  

        int sum = 0;

        for (int i = 0; i < listaCandidatos.size(); i++) {
            int id = listaCandidatos.get(i);

            sum += pecas[id - 1].getLargura();

            if (sum > escolhido) {
                return id;
            }
        }
        return -1;
    }

    public int[] buscaLocal(int[] solucaoConstrucao, Peca[] pecas) {
        int[] solucaoTemp = solucaoConstrucao.clone();
        int avaliacao = avaliacao(solucaoTemp, pecas);
        int[] solucaoAux = solucaoConstrucao.clone();
        int aux = Start.RAND.nextInt(solucaoConstrucao.length);
        int chave = 0;

        for (int i = 0; i < solucaoConstrucao.length; i++) {
            if (i == aux) {
                continue;
            }
            chave = solucaoAux[aux];
            solucaoAux[aux] = solucaoAux[i];
            solucaoAux[i] = chave;

            if (avaliacao(solucaoAux, pecas) < avaliacao) {
                solucaoTemp = solucaoAux.clone();
                avaliacao = avaliacao(solucaoTemp, pecas);
            }
            solucaoAux = solucaoConstrucao.clone();
        }
        return solucaoTemp;
    }

    public int avaliacao(int[] solucao, Peca[] pecas) {
        int tamanho = pecas.length;
        int larguraPlaca = ReaderInstancia.LARGURAPLACA;
        int comprimentoPlaca = ReaderInstancia.COMPRIMENTOPLACA;
        int placas = 1;
        int chave = 0;
        int maxAltura = 0;
        int valorAvaliacao;

        for (int i = 0; i < tamanho; i++) {
            chave = solucao[i];
            if (pecas[chave - 1].getComprimento() <= comprimentoPlaca) {
                if (pecas[chave - 1].getLargura() <= larguraPlaca) {
                    comprimentoPlaca = comprimentoPlaca - pecas[chave - 1].getComprimento();
                    if (pecas[chave - 1].getLargura() > maxAltura) {
                        maxAltura = pecas[chave - 1].getLargura();
                    }
                } else {
                    comprimentoPlaca = ReaderInstancia.COMPRIMENTOPLACA;
                    larguraPlaca = ReaderInstancia.LARGURAPLACA;
                    maxAltura = 0;
                    ++placas;
                    --i;
                }
            } else {
                comprimentoPlaca = ReaderInstancia.COMPRIMENTOPLACA;
                larguraPlaca = larguraPlaca - maxAltura;
                maxAltura = 0;
                --i;
            }
        }

        if (maxAltura != 0) {
            larguraPlaca = larguraPlaca - maxAltura;
        }

        valorAvaliacao = ReaderInstancia.LARGURAPLACA * placas - larguraPlaca;
        return valorAvaliacao;
    }
    
    public int remove(int[] array, int tamanho, int inicio, int id) {
        int init = inicio;
        for(int i = inicio; i < tamanho; i++){
            if (array[i] == id && i == 0) {
                init++;
                return init;
            }else{
                int key = 0;
                if(array[i] == id){
                    key = array[inicio];
                    array[i] = key;
                    init++;
                    return init; 
                }
            }
        }
        return -1;
    }
}
