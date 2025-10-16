import com.defitech.tp.*;

import java.time.LocalDate;
import java.time.Month;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TestBibliotheque {
    public static void main(String[] args) throws LivreInexistantException, LivreNonDispoibleException {
        Auteur auteur1 = new Auteur("JOHN", "Claude", "Togolaise");
        Auteur auteur2 = new Auteur("GEORGES", "Martin", "Togolaise");
        Bibliotheque b1 = new Bibliotheque();
        Livre l1 = new Livre("Amour Impossible", "2525122532", auteur1, LocalDate.of(2003, Month.APRIL, 12));
        Livre l2 = new Livre("A La recherche de mon eve ", "2525122517", auteur2, LocalDate.of(2005, Month.DECEMBER, 18));
        b1.ajouterLivre(l2);
        b1.emprunterLivre(l1, "koffi");
        b1.afficherLivreDisponibles();
        b1.afficherLivresEmpruntes();
        System.out.println(l1);
        System.out.println(l2);
    }
}