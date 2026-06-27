public class App {



    public static void main(String[] args) {

        System.out.println("Домашняя работа 12");

        Author Herbert = new Author("Фрэнк","Герберт" );
        Author Norton = new Author("Андрэ", "Нортон");

        Book Dune = new Book("Дюна", Herbert, 1999);
        Book QueenOfSun = new Book("Королева солнца", Norton,1985);

        System.out.println("Книга: " + QueenOfSun.getTitle() + ", автора: " + QueenOfSun.getAuthor().getFirstName() + " " + QueenOfSun.getAuthor().getSurname() + ", " + QueenOfSun.getYear() + " года издания");

        QueenOfSun.setYear(1990);

        System.out.println("Книга: " + QueenOfSun.getTitle() + ", автора: " + Norton.getFirstName() + " " + Norton.getSurname() + ", " + QueenOfSun.getYear() + " года издания");
        System.out.println("Книга: " + Dune.getTitle() + ", автора: " + Herbert.getFirstName() + " " + Herbert.getSurname() + ", " + Dune.getYear() + " года издания");
    }
}
