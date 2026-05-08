public class Diretor extends Pessoa{
    private String estiloDirecao;

    public Diretor(int id, String nome, String dataNascimento, String nacionalidade, String estiloDirecao)
    {
        super(id, nome, dataNascimento, nacionalidade);
        this.estiloDirecao = estiloDirecao;
    }

    public String getEstiloDirecao() {
        return estiloDirecao;
    }

    public void dirigirFilme()
    {
        System.out.println(getNome() +  " esta dirigindo um filme com estilo " + estiloDirecao +  ".");
    }
}
