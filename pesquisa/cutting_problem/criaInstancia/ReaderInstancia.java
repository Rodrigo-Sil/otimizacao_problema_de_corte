package cutting_problem.criaInstancia;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReaderInstancia {

    public static int LARGURAPLACA = 0;
    public static int COMPRIMENTOPLACA = 0;

    public static Peca[] createVector(String arquivo) throws IOException {    
        BufferedReader br = new BufferedReader(
            new FileReader(arquivo)
        );
        String linha;

        String[] partes = new String[2];
        Peca[] pecas = null;

        if ((linha = br.readLine()) != null) {
            partes = linha.split("\n");
            int tam = Integer.parseInt(partes[0]);

            partes = br.readLine().split(" ");
            COMPRIMENTOPLACA = Integer.parseInt(partes[0]);
            LARGURAPLACA = Integer.parseInt(partes[1]);
    
            pecas = new Peca[tam];

            int id = 1;
            while ((linha = br.readLine()) != null) {
                partes = linha.split(" ");
                Peca peca = new Peca(id, partes);
                pecas[id - 1] = peca;
                id++;
            }
        }
        br.close();
        return pecas;
    }
}
