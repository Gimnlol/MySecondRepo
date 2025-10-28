public class Main {
    public static void main(String[] args) {
        Car car1 = new Car(1, "Toyota", "Camry", 2020, "Black", 25000, "A123BC");
        Car car2 = new Car(2, "Honda", "Civic", 2019, "White", 22000, "B456DE");
        Car car3 = new Car(3, "Toyota", "Corolla", 2021, "Red", 20000, "C789FG");
        
        Car[] cars = {car1, car2, car3};
        
        Car[] toyotas = getCarByBrend(cars, "Toyota");
        
        System.out.println("Найдено Toyota: " + toyotas.length);
        for (Car car : toyotas) {
            System.out.println(car.getBrand() + " " + car.getModel());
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
}