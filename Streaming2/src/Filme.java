public class Filme extends ConteudoAudiovisual{
    private int duracaoMinutos;
    private String diretor;

    public Filme(int id, String nome, int anoLancamento, String genero, int duracaoMinutos, String diretor)
    {
        super(id, nome, anoLancamento, genero);
        this.duracaoMinutos = duracaoMinutos;
        this.diretor = diretor;
    }

    public void exibirDetalhes(){
        System.out.println("--- FILME ---");
        super.exibirDetalhes();
        System.out.println("Ano de lançamento: " + getAnoLancamento());
        System.out.println("Genero: " + getGenero());
        System.out.println("Duracao: " + duracaoMinutos + " minutos");
        System.out.println("Diretor: " + diretor);
    }

    public void assistir(){
        System.out.println("Assistindo ao filme " + getNome() + "...");
    }
}
