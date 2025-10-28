public class Main {
    public static void main(String[] args) {
        
        Car car1 = new Car(1, "Toyota", "Camry", 2018, "Black", 25000, "A123BC");
        Car car2 = new Car(2, "Honda", "Civic", 2019, "White", 22000, "B456DE");
        Car car3 = new Car(3, "Toyota", "Corolla", 2015, "Red", 20000, "C789FG");
        Car car4 = new Car(4, "Toyota", "RAV4", 2020, "Blue", 30000, "D012GH");
        
        Car[] cars = {car1, car2, car3, car4};
        
        Car[] toyotas = getCarByBrend(cars, "Toyota");
        System.out.println("Все Toyota: " + toyotas.length);
        
        Car[] oldToyotas = getCarByBrendAndYearOperational(cars, "Toyota", 5);
        System.out.println("Toyota старше 5 лет: " + oldToyotas.length);
        for (Car car : oldToyotas) {
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear());
        }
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
        int currentYear = 2024;
        int count = 0;
        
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