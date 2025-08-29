package ru.netology.advice.exeption;

public class InvalidGredentials extends RuntimeException {
    public InvalidGredentials(String msg) {
        super(msg);
    }
}
