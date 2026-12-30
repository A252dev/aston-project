package ru.aston.model;

import ru.aston.validation.CarValidator;
import ru.aston.validation.ValidationException;

import java.time.Year;

public final class CarTest {

    public static void main(String[] args) {
        buildsValidCar();
        acceptsBoundaryValues();
        rejectsInvalidValues();
        comparesByAllFields();
        parsesNumbers();
        System.out.println("CarTest: все тесты пройдены");
    }

    private static void buildsValidCar() {
        Car car = car(150, "  Lada Vesta ", 2020);
        check(car.getPower() == 150, "мощность");
        check(car.getModel().equals("Lada Vesta"), "пробелы по краям убраны");
        check(car.getProductionYear() == 2020, "год");
    }

    private static void acceptsBoundaryValues() {
        car(CarValidator.MIN_POWER, "A", CarValidator.MIN_YEAR);
        car(CarValidator.MAX_POWER, "Ока-1111", Year.now().getValue());
    }

    private static void rejectsInvalidValues() {
        expectError(() -> car(0, "BMW", 2000));
        expectError(() -> car(3001, "BMW", 2000));
        expectError(() -> car(100, null, 2000));
        expectError(() -> car(100, "   ", 2000));
        expectError(() -> car(100, "BMW;X5", 2000));
        expectError(() -> car(100, "A".repeat(51), 2000));
        expectError(() -> car(100, "BMW", 1885));
        expectError(() -> car(100, "BMW", Year.now().getValue() + 1));
        expectError(() -> Car.builder().build());
    }

    private static void comparesByAllFields() {
        Car first = car(100, "BMW", 2000);
        Car same = car(100, "BMW", 2000);
        check(first.equals(same), "одинаковые объекты равны");
        check(first.hashCode() == same.hashCode(), "одинаковый hashCode");
        check(!first.equals(car(101, "BMW", 2000)), "разная мощность");
        check(!first.equals(car(100, "Audi", 2000)), "разная модель");
        check(!first.equals(car(100, "BMW", 2001)), "разный год");
    }

    private static void parsesNumbers() {
        check(CarValidator.parseInt(" 42 ", "мощность") == 42, "разбор числа");
        expectError(() -> CarValidator.parseInt("abc", "мощность"));
        expectError(() -> CarValidator.parseInt("", "мощность"));
        expectError(() -> CarValidator.parseInt(null, "мощность"));
    }

    private static Car car(int power, String model, int year) {
        return Car.builder()
                .power(power)
                .model(model)
                .productionYear(year)
                .build();
    }

    private static void expectError(Runnable action) {
        try {
            action.run();
        } catch (ValidationException e) {
            return;
        }
        throw new AssertionError("Ожидалась ValidationException");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
