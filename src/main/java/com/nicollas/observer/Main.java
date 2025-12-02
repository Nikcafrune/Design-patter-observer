package com.nicollas.observer;

public class Main {
    public static void main(String[] args) {

        com.nicollas.observer.ConcreteSubject subject = new com.nicollas.observer.ConcreteSubject();

        com.nicollas.observer.Observer obs1 = new com.nicollas.observer.ConcreteObserver("A");
        com.nicollas.observer.Observer obs2 = new com.nicollas.observer.ConcreteObserver("B");

        subject.registerObserver(obs1);
        subject.registerObserver(obs2);

        subject.setState(10);
        subject.setState(20);

        subject.removeObserver(obs1);

        subject.setState(30);
    }
}