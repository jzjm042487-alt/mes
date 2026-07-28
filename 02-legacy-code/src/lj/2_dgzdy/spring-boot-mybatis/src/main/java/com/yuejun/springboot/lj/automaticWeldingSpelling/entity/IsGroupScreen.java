package com.yuejun.springboot.lj.automaticWeldingSpelling.entity;

public enum IsGroupScreen {
    Zero("0"),
    One("1");
    private String number;

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    IsGroupScreen() {
    }
    IsGroupScreen(String number) {
        this.number=number;
    }
}
