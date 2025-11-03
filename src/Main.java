public class Main {
    public static void main(String[] args) {
        BonusMilesService service = new BonusMilesService();

        // Тест 1
        int price = 10_000;
        int miles = service.calculate(price); // должно получиться 500
        System.out.println("За билет стоимостью " + price + " рублей начислено " + miles + " миль");

        // Тест 2
        price = 13_676;
        miles = service.calculate(price); // должно получиться 683
        System.out.println("За билет стоимостью " + price + " рублей начислено " + miles + " миль");

        // Тест 3
        price = 5_000;
        miles = service.calculate(price); // должно получиться 250
        System.out.println("За билет стоимостью " + price + " рублей начислено " + miles + " миль");
    }
}