public class Serie extends ConteudoAudiovisual{


    private int numeroTemporadas;

    public Serie(int id, String nome, int anoLancamento, String genero, int numeroTemporadas)
    {
        super(id, nome, anoLancamento, genero);
        this.numeroTemporadas = numeroTemporadas;
    }

    public int getNumeroTemporadas() {
        return numeroTemporadas;
    }

    public void exibirDetalhes(){
        System.out.println("---- SERIE ----");
        super.exibirDetalhes();
        System.out.println("Ano Lancamenot: " + getAnoLancamento());
        System.out.println("Genero: " + getGenero());
        System.out.println("Temporadas: " + numeroTemporadas);
    }

    public void assistir() {
        System.out.println("Assistindo a serie " + getNome() + "...");
    }
}
