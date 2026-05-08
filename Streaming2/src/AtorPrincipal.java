public class AtorPrincipal extends Ator{

    private String premioPrincipal;

    public AtorPrincipal(int id, String nome, String dataNascimento, String nacionalidade, String papelPrincipal, double cachePorProducao, String premioPrincipal)
    {
        super(id, nome, dataNascimento, nacionalidade, papelPrincipal,cachePorProducao);
        this.premioPrincipal = premioPrincipal;
    }

    public String getPremioPrincipal() {
        return premioPrincipal;
    }

    public void receberPremio()
    {
        System.out.println(getNome() + " recebeu o premio " + premioPrincipal + ".");
    }

}
