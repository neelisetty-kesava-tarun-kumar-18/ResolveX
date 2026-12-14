package main;

public enum RequestStatus {
    UNDER_REVIEW("Under review"),
    NEEDS_VERIFICATION("Needs verification");

    private final String label;

    RequestStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
