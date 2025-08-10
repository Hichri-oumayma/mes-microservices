package com.alimentation.service.entity;

public enum UniteConsommation {
    KILOGRAMME("كغ"),
    SAK("شكارة");

    private final String label;

    UniteConsommation(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
