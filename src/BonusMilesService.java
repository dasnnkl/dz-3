public class BonusMilesService {
    public int calculate(int price) {
        int rublesPerMile = 20; // 20 рублей за 1 милю
        int miles = price / rublesPerMile; // расчёт миль
        return miles;
    }
}