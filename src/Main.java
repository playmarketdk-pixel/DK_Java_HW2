public class Main {
    public static void main(String[] args) {

        int ticketPrice = 13676;
        int rublesPerMile = 20;

        int miles = ticketPrice / rublesPerMile;

        System.out.println("Стоимость билета: " + ticketPrice + " руб.");
        System.out.println("Начислено бонусных миль: " + miles);
    }
}
