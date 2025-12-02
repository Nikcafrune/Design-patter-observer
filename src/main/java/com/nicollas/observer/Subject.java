package com.nicollas.observer;

public interface Subject {
    void registerObserver(com.nicollas.observer.Observer observer);

    void registerObserver(com.nicollas.observer.Observer observer);

    void removeObserver(com.nicollas.observer.Observer observer);
    void notifyObservers();
}