public class RestaurantMain {
    public static void main(String[] args) {
        Restaurant menu =  new Restaurant();

        menu.tambahMenuMakanan("Pizza", 1000, 20);

        menu.tambahMenuMakanan("Spageti", 80000, 20);

        menu.tambahMenuMakanan("Tenderloin Steak", 60000, 30);

        menu.tambahMenuMakanan("Chicken Steak", 45000, 1);

        menu.pesanMenuMakanan("Pizza", 10);

        menu.tampilMenuMakanan();

    }
}
