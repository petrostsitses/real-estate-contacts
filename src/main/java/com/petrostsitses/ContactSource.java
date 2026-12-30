package com.petrostsitses;

public enum ContactSource {
    FACEBOOK("Facebook"),
    SPITOGATOS("Spitogatos"),
    XRYSI_EYKAIRIA("Χρυσή Ευκαιρία"),
    STREET_SIGN("Αφίσα"),
    OTHER("'Άλλο");

    private final String label;

    ContactSource(String label){
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
