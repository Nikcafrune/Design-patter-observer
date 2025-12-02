package com.nicollas.observer;

public class ConcreteObserver implements com.nicollas.observer.Observer {

    private final String name;

    public ConcreteObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(int newState) {
        System.out.println("Observer " + name + " recebeu atualização: " + newState);
    }
}