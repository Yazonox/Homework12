public class App {



    public static void main(String[] args) {

        System.out.println("Домашняя работа 12");

        Author Herbert = new Author("Фрэнк","Герберт" );
        Author Norton = new Author("Андрэ", "Нортон");

        Book Dune = new Book("Дюна", Herbert, 1999);
        Book QuinOfSun = new Book("Королева солнца", Norton,1985);

        System.out.println("Книга: " + QuinOfSun.getTitle() + ", автора: " + QuinOfSun.getAuthor().getFirstName() + " " + QuinOfSun.getAuthor().getSurname() + ", " + QuinOfSun.getYear() + " года издания");

        QuinOfSun.setYear(1990);

        System.out.println("Книга: " + QuinOfSun.getTitle() + ", автора: " + Norton.getFirstName() + " " + Norton.getSurname() + ", " + QuinOfSun.getYear() + " года издания");
        System.out.println("Книга: " + Dune.getTitle() + ", автора: " + Herbert.getFirstName() + " " + Herbert.getSurname() + ", " + Dune.getYear() + " года издания");
    }
}
