package ru.aston.model;

import ru.aston.validation.CarValidator;

import java.util.Objects;

public final class Car {

    private final int power;
    private final String model;
    private final int productionYear;

    private Car(Builder builder) {
        this.power = builder.power;
        this.model = builder.model.strip();
        this.productionYear = builder.productionYear;
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getPower() {
        return power;
    }

    public String getModel() {
        return model;
    }

    public int getProductionYear() {
        return productionYear;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Car car)) {
            return false;
        }
        return power == car.power
                && productionYear == car.productionYear
                && model.equals(car.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(power, model, productionYear);
    }

    @Override
    public String toString() {
        return "Car{power=" + power
                + ", model='" + model + '\''
                + ", productionYear=" + productionYear + '}';
    }

    public static final class Builder {

        private int power;
        private String model;
        private int productionYear;

        private Builder() {
        }

        public Builder power(int power) {
            this.power = power;
            return this;
        }

        public Builder model(String model) {
            this.model = model;
            return this;
        }

        public Builder productionYear(int productionYear) {
            this.productionYear = productionYear;
            return this;
        }

        public Car build() {
            CarValidator.validate(power, model, productionYear);
            return new Car(this);
        }
    }
}
