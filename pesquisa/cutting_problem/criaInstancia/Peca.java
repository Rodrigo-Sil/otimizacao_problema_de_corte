package cutting_problem.criaInstancia;

public class Peca {

    private int id;
    private int largura;
    private int comprimento;

    public void setlargura(int largura) {
        this.largura = largura;
    }

    public void setComprimento(int comprimento) {
        this.comprimento = comprimento;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public int getLargura() {
        return largura;
    }

    public int getComprimento() {
        return comprimento;
    }

    public Peca(int id, String[] partes) {
        this.id = id;
        this.comprimento = Integer.parseInt(partes[0]);
        this.largura = Integer.parseInt(partes[1]);
    }

    public Peca(int id, int comprimento, int largura) {
        this.id = id;
        this.comprimento = comprimento;
        this.largura = largura;
    }

    public String toString() {
        return (
            "Medidas da peca:" +
            "\nPiece ID: " +
            id +
            "\nLargura: " +
            largura +
            "\nComprimento: " +
            comprimento
        );
    }
}
