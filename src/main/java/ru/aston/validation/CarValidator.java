package ru.aston.validation;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class CarValidator {

    public static final int MIN_POWER = 1;
    public static final int MAX_POWER = 3000;
    public static final int MIN_YEAR = 1886;
    public static final int MAX_MODEL_LENGTH = 50;

    private static final Pattern MODEL_PATTERN =
            Pattern.compile("[\\p{L}\\p{N}][\\p{L}\\p{N} .\\-]*");

    private CarValidator() {
    }

    public static void validate(int power, String model, int productionYear) {
        List<String> errors = new ArrayList<>();

        if (power < MIN_POWER || power > MAX_POWER) {
            errors.add("мощность должна быть от " + MIN_POWER + " до " + MAX_POWER);
        }

        if (model == null || model.isBlank()) {
            errors.add("модель не указана");
        } else if (model.strip().length() > MAX_MODEL_LENGTH) {
            errors.add("модель длиннее " + MAX_MODEL_LENGTH + " символов");
        } else if (!MODEL_PATTERN.matcher(model.strip()).matches()) {
            errors.add("модель содержит недопустимые символы");
        }

        int maxYear = Year.now().getValue();
        if (productionYear < MIN_YEAR || productionYear > maxYear) {
            errors.add("год производства должен быть от " + MIN_YEAR + " до " + maxYear);
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(String.join("; ", errors));
        }
    }

    public static int parseInt(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new ValidationException("поле «" + fieldName + "» не заполнено");
        }
        try {
            return Integer.parseInt(value.strip());
        } catch (NumberFormatException e) {
            throw new ValidationException(
                    "поле «" + fieldName + "» должно быть целым числом: " + value);
        }
    }
}
