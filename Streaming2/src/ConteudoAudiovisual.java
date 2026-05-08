public class ConteudoAudiovisual extends ItemCatalogo{

    private int anoLancamento;
    private String genero;

    public ConteudoAudiovisual(int id, String nome, int anoLancamento, String genero)
    {
        super(id, nome);
        this.anoLancamento = anoLancamento;
        this.genero = genero;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public String getGenero() {
        return genero;
    }

    public void assistir()
    {
        System.out.println("Reproduzindo o conteudo: " + getNome() + "...");
    }

}
