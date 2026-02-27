public class Main {
    public static void main(String[] args) {

        Author dostoevsky = new Author("Федор", "Достоевский");
        Book idiot = new Book("Идиот", dostoevsky, 1869);

        Author dreiser = new Author("Теадор","Драйзер");
        Book financier = new Book("Финансист", dreiser, 1912);

        System.out.println("До изменения: " + idiot.getPublicationYear() + " Идиот");
        idiot.setPublicationYear(2026);
        System.out.println("После изменения: " + idiot.getPublicationYear() + " Идиот");
        System.out.println("До изменения: " + financier.getPublicationYear() + " Финансист");
        financier.setPublicationYear(2026);
        System.out.println("После изменения: " + financier.getPublicationYear() + " Финансист");
        //
         //
    }
}