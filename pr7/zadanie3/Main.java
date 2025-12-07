package ru.mirea.egor.pr7.zadanie3;

import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Main {
    public static void main(String[] args) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

        try {
            // Пример создания студента с датой рождения
            Date birthDate = dateFormat.parse("15-04-2000"); // 15 апреля 2000 года
            Student student = new Student("Иванов Иван", birthDate);

            // Вывод информации о студенте
            System.out.println(student.toString());

            // Вывод даты рождения в различных форматах
            System.out.println("Короткий формат: " + student.getFormattedBirthDate("dd/MM/yyyy"));
            System.out.println("Средний формат: " + student.getFormattedBirthDate("MMMM dd, yyyy"));
            System.out.println("Полный формат: " + student.getFormattedBirthDate("EEEE, dd MMMM yyyy"));

        } catch (ParseException e) {
            System.out.println("Ошибка: некорректный формат даты.");
        }
    }
}
