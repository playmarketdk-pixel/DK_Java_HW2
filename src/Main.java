public class Main {
    public static void main(String[] args) {
        // Входные данные
        int ticketPrice = 13676; // стоимость билета в рублях (можешь заменить)
        int rublesPerMile = 20;  // рублей за 1 милю

        // Рассчёт (целочисленное деление — дробные мили не начисляются)
        int miles = ticketPrice / rublesPerMile;

        // Вывод результата
        System.out.println("Стоимость билета: " + ticketPrice + " руб.");
        System.out.println("Начислено бонусных миль: " + miles);
    }
}