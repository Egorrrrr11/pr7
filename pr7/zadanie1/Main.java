package ru.mirea.egor.pr7.zadanie1.;

public class Main {
    public static void main(String[] args) {
        DeveloperInfo developer = new DeveloperInfo("Иванов");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        developer.setDateSubmitted();

        System.out.println("Фамилия разработчика: " + developer.getLastName());
        System.out.println("Дата и время получения задания: " + developer.getFormattedDateReceived());
        System.out.println("Дата и время сдачи задания: " + developer.getFormattedDateSubmitted());
    }
}