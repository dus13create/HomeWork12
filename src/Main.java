//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Author tolstoy = new Author("Лев ", "Толстой");

        Book warPeas = new Book("Война и Мир ", tolstoy, 1868);

        System.out.println("Автор книги - " + warPeas.getAuthor());
        System.out.println("Название книги - " + warPeas.getTitle());
        System.out.println("Год пуликации -  " + warPeas.getPublisher());
        warPeas.setPublisher(1869);
        System.out.println("Год коррекции публикации - " + warPeas.getPublisher());


    }
}