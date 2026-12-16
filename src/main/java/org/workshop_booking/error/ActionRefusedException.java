package org.workshop_booking.error;

public class ActionRefusedException extends RuntimeException {
    private final String action;
    private final Long id;
    private final String reason;
    public ActionRefusedException(String action, Long id, String reason) {
        super(action + "of" + id + "Refused: " + reason);
        this.action = action;
        this.id = id;
        this.reason = reason;
    }

    public String getAction() {
	return action;
    }

    public Long getId() {
	return id;
    }

    public String getReason() {
	return reason;
    }
}