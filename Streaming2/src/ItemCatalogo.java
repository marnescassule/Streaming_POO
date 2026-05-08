public class ItemCatalogo {
    private int id;
    private String nome;

    public ItemCatalogo(int id, String nome)
    {
        this.id = id;
        this.nome = nome;
    }


    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void exibirDetalhes()
    {
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
    }
}
