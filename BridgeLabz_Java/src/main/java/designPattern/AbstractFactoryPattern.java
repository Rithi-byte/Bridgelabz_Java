package designPattern;

/*
 * 3. Abstract Factory Pattern
 *
 * Provide a factory of factories that creates related objects without the
 * client knowing their concrete classes.
 *  1. Create interfaces Car and Bike.
 *  2. Create concrete classes (Sedan, SUV, SportsBike, NormalBike).
 *  3. Create abstract factory VehicleFactory.
 *  4. Create CarFactory and BikeFactory implementations.
 *  5. Client uses factory without knowing concrete classes.
 */
public class AbstractFactoryPattern {

    // Product family 1
    interface Car {
        void drive();
    }

    // Product family 2
    interface Bike {
        void ride();
    }

    static class Sedan implements Car {
        @Override
        public void drive() {
            System.out.println("Driving a comfortable Sedan");
        }
    }

    static class SUV implements Car {
        @Override
        public void drive() {
            System.out.println("Driving a powerful SUV off-road");
        }
    }

    static class SportsBike implements Bike {
        @Override
        public void ride() {
            System.out.println("Riding a fast Sports Bike");
        }
    }

    static class NormalBike implements Bike {
        @Override
        public void ride() {
            System.out.println("Riding a fuel-efficient Normal Bike");
        }
    }

    // Abstract factory: one creation method per product family
    static abstract class VehicleFactory {
        public abstract Car getCar(String carType);
        public abstract Bike getBike(String bikeType);
    }

    // Factory that only builds cars
    static class CarFactory extends VehicleFactory {
        @Override
        public Car getCar(String carType) {
            if ("SEDAN".equalsIgnoreCase(carType)) {
                return new Sedan();
            }
            if ("SUV".equalsIgnoreCase(carType)) {
                return new SUV();
            }
            throw new IllegalArgumentException("Unknown car type: " + carType);
        }

        @Override
        public Bike getBike(String bikeType) {
            throw new UnsupportedOperationException("CarFactory cannot create bikes");
        }
    }

    // Factory that only builds bikes
    static class BikeFactory extends VehicleFactory {
        @Override
        public Car getCar(String carType) {
            throw new UnsupportedOperationException("BikeFactory cannot create cars");
        }

        @Override
        public Bike getBike(String bikeType) {
            if ("SPORTS".equalsIgnoreCase(bikeType)) {
                return new SportsBike();
            }
            if ("NORMAL".equalsIgnoreCase(bikeType)) {
                return new NormalBike();
            }
            throw new IllegalArgumentException("Unknown bike type: " + bikeType);
        }
    }

    // Hands out the right factory so the client never names a concrete factory
    static class FactoryProducer {
        public static VehicleFactory getFactory(String vehicleCategory) {
            if ("CAR".equalsIgnoreCase(vehicleCategory)) {
                return new CarFactory();
            }
            if ("BIKE".equalsIgnoreCase(vehicleCategory)) {
                return new BikeFactory();
            }
            throw new IllegalArgumentException("Unknown vehicle category: " + vehicleCategory);
        }
    }

    public static void main(String[] args) {
        // The client only works with VehicleFactory, Car and Bike
        VehicleFactory carFactory = FactoryProducer.getFactory("CAR");
        VehicleFactory bikeFactory = FactoryProducer.getFactory("BIKE");

        carFactory.getCar("SEDAN").drive();
        carFactory.getCar("SUV").drive();
        bikeFactory.getBike("SPORTS").ride();
        bikeFactory.getBike("NORMAL").ride();

        // Asking the wrong factory is reported clearly
        try {
            carFactory.getBike("SPORTS");
        } catch (UnsupportedOperationException wrongFactory) {
            System.out.println("Error: " + wrongFactory.getMessage());
        }
    }
}