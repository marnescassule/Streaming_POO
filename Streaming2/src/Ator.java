public class Ator extends Pessoa{
    private String papelPrincipal;
    private double cachePorProducao;

    public Ator(int id, String nome, String dataNascimento, String nacionalidade, String papelPrincipal, double cachePorProducao)
    {
        super(id, nome, dataNascimento, nacionalidade);
        this.papelPrincipal = papelPrincipal;
        this.cachePorProducao = cachePorProducao;
    }


    public String getPapelPrincipal() {
        return papelPrincipal;
    }

    public double getCachePorProducao() {
        return cachePorProducao;
    }

    public void atuar(){
        System.out.println(getNome() + " esta atuando como " + papelPrincipal + ".");
    }
}
