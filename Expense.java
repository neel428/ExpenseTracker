import java.io.*;
import java.time.LocalDate;
import java.util.*;

class Expense{
    int id;
    String description;
    double amount;
    LocalDate date;

    public Expense(int id, String description, double amount, LocalDate date){
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    // public Expense(String description, double amount, LocalDate date){
    //     this.description = description;
    //     this.amount = amount;
    //     this.date = date;
    // }

    public String toString(){
        return id + "," + description + "," + amount + "," + date;
    }

    static Expense fromString(String line){
        String[] parts = line.split(",");
        return new Expense(Integer.parseInt(parts[0], 
            parts[1], 
            Double.parseDouble(parts[2]), 
            LocalDate.parse(parts[3]);
    }
}