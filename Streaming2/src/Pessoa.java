public class Pessoa extends ItemCatalogo{
    private String dataNascimento;
    private String nacionalidade;

    public Pessoa(int id, String nome, String dataNascimento, String nacionalidade)
    {
        super(id, nome);
        this.dataNascimento = dataNascimento;
        this.nacionalidade = nacionalidade;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void apresentarSe()
    {
        System.out.println("Ola, meu nome eh " + getNome() + ".");
        System.out.println("Data de nascimento: " + dataNascimento);
        System.out.println("Nacionalidae: " + nacionalidade);
    }
}
