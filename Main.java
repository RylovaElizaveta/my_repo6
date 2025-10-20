public class Main {
    public static void main(String[] args) {
        Car car1 = new Car(1, "Toyota", "Corolla", 2020, "Red", 15000, "ABC123");
        Car car2 = new Car(2, "Honda", "Civic", 2019, "Blue", 14000, "DEF456");
        Car car3 = new Car(3, "Toyota", "Camry", 2021, "Black", 20000, "GHI789");

        Car[] allCars = {car1, car2, car3};

        Car[] toyotaCars = getCarByBrend(allCars, "Toyota");
        System.out.println("Найдено Toyota: " + toyotaCars.length);

        Car[] nissanCars = getCarByBrend(allCars, "Nissan");
        System.out.println("Найдено Nissan: " + nissanCars.length);

	Car[] oldToyotaCars = getCarByBrendAndYearOperational(allCars, "Toyota", 4);
        System.out.println("Найдено Toyota старше 4  лет: " + oldToyotaCars.length);
    }

    public static Car[] getCarByBrend(Car[] cars, String brend) {
        int count = 0;
        for (int i = 0; i < cars.length; i++) {
            if (cars[i].getBrand().equals(brend)) {
                count++;
            }
        }
        Car[] result = new Car[count];
        int index = 0;
        for (int i = 0; i < cars.length; i++) {
            if (cars[i].getBrand().equals(brend)) {
                result[index] = cars[i];
                index++;
            }
        }
        return result;
    }
   public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        int count = 0;
        int currentYear = 2025;

        for (int i = 0; i < cars.length; i++) {
            int carAge = currentYear - cars[i].getYear();
            if (cars[i].getBrand().equals(brend) && carAge > years) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int index = 0;

        for (int i = 0; i < cars.length; i++) {
            int carAge = currentYear - cars[i].getYear();
            if (cars[i].getBrand().equals(brend) && carAge > years) {
                result[index] = cars[i];
                index++;
            }
        }
        return result;
    }
}
