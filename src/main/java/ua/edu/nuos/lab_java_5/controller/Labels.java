package ua.edu.nuos.lab_java_5.controller;

import org.springframework.stereotype.Component;

@Component("labels")
public class Labels {

    public String species(String species) {
        return "dog".equals(species) ? "Собака" : "Кіт";
    }

    public String sex(String sex) {
        return "male".equals(sex) ? "Хлопчик" : "Дівчинка";
    }

    public String status(String status) {
        if (status == null) return "";
        switch (status) {
            case "available": return "Шукає дім";
            case "reserved":  return "Зарезервовано";
            case "adopted":   return "Усиновлено";
            case "archived":  return "Архів";
            default:          return status;
        }
    }
}
