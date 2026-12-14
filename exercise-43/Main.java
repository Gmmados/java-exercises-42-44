public class Main {
    public static void main(String[] args) {
        Car firstCar = new Car("Toyota", "Corolla", 2021);
        Car secondCar = new Car("Honda", "Civic", 2023);

        firstCar.displayDetails();
        secondCar.displayDetails();
    }
}

class Car {
    String brand;
    String model;
    int year;

    Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    void displayDetails() {
        System.out.println(year + " " + brand + " " + model);
    }
}
