package com.petrostsitses;

public enum DoNotCallReason {
    NOT_INTERESTED("Δεν ενδιαφέρεται"),
    OTHER_AGENT("Το έχει δώσει σε άλλο μεσιτικό"),
    RENTED("Ενοικιάστηκε"),
    SOLD("Πωλήθηκε"),
    OTHER("Άλλος Λόγος");

    private final String label;

    DoNotCallReason(String label){
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
