package org.workshop_booking.error;

public class FieldRuleException extends RuntimeException {
    private final String field;

    public FieldRuleException(String field, String message) {
        super(message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}