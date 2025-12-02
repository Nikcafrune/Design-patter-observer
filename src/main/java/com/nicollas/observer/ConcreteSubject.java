package com.nicollas.observer;

import java.util.ArrayList;
import java.util.List;

public class ConcreteSubject implements com.nicollas.observer.Subject {

    private final List<com.nicollas.observer.Observer> observers = new ArrayList<>();
    private int state;

    @Override
    public void registerObserver(com.nicollas.observer.Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(com.nicollas.observer.Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (com.nicollas.observer.Observer o : observers) {
            o.update(state);
        }
    }

    public void setState(int newState) {
        System.out.println("Subject alterou estado para: " + newState);
        this.state = newState;
        notifyObservers();
    }
}
