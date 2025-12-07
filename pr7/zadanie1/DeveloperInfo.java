package ru.mirea.egor.pr7.zadanie1;

import java.util.Date;
import java.text.SimpleDateFormat;

public class DeveloperInfo {
    private String lastName;
    private Date dateReceived;
    private Date dateSubmitted;

    public DeveloperInfo(String lastName) {
        this.lastName = lastName;
        this.dateReceived = new Date(); // Устанавливаем дату получения задания
    }

    public void setDateSubmitted() {
        this.dateSubmitted = new Date(); // Устанавливаем дату сдачи задания
    }

    public String getLastName() {
        return lastName;
    }

    public String getFormattedDateReceived() {
        return formatDate(dateReceived);
    }

    public String getFormattedDateSubmitted() {
        return formatDate(dateSubmitted);
    }

    private String formatDate(Date date) {
        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        return formatter.format(date);
    }
}