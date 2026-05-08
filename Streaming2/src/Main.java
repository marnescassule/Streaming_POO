//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Filme filme = new Filme(101, "Interestelar", 2014, "Ficcao Cientifica", 169, "Christopher Nolan");
        Serie serie = new Serie(201, "Dark", 2017, "Ficcao Cientifica", 3);
        Ator ator = new Ator(300, "Ator Generico", "01/01/1980", "Brasileira", "Personagem X", 100000.0);
        Diretor diretor = new Diretor(400, "Christopher Nolan", "30/07/1970", "Britanica", "Cinema autoral");
        AtorPrincipal atorPrincipal = new AtorPrincipal(301, "Milliw Bobby Brown", "19/02/2004", "Britanica", "Eleven", 350000.0, "Screen Actors Guild Award");

        filme.exibirDetalhes();
        filme.assistir();
        System.out.println();

        serie.exibirDetalhes();
        serie.assistir();

        System.out.println();

        System.out.println("---- ATOR ----");
        ator.apresentarSe();
        ator.atuar();

        System.out.println();
        System.out.println("--- ATOR PRINCIPAL ---");
        atorPrincipal.apresentarSe();
        atorPrincipal.atuar();
        atorPrincipal.receberPremio();
    }
}