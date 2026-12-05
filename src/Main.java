import dao.StatsDao;
import dao.StatsDaoImpl;
import entities.Stat;

void main() {
    StatsDao dao = new StatsDaoImpl();

    IO.println("=== Les 5 livres les plus empruntes ===");
    int rang = 1;
    for (Stat s : dao.topBorrowedBooks(5)) IO.println(rang++ + " - " + s.getLabel() + " : " + s.getTotal());

    IO.println("=== Emprunts par categorie ===");
    for (Stat s : dao.loansByCategory()) IO.println(s.getLabel() + " : " + s.getTotal());

    IO.println("=== Les 5 etudiants les plus actifs ===");
    rang = 1;
    for (Stat s : dao.topStudents(5)) IO.println(rang++ + " - " + s.getLabel() + " : " + s.getTotal());

    IO.println("=== Taux d'occupation ===");
    IO.println(String.format("%.1f", dao.occupancyRate()) + " %");
}
