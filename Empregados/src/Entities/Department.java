package Entities;

import java.util.List;
import java.util.ArrayList;

public class Department {
    private String name;
    private int payDay;
    private Adress adress = new Adress();
    private List<Employee> employees = new ArrayList<>();

    public Department(){

    }

    public Department(String name, int payDay, Adress adress){
        this.name=name;
        this.payDay=payDay;
        this.adress=adress;
    }

    public List<Employee> getEmployees(){
        return this.employees;
    }

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return this.name;
    }

    public void setPayDay(int payDay){
        this.payDay=payDay;
    }
    public int getPayDay(){
        return this.payDay;
    }

    public void setAdress(Adress adress){
        this.adress=adress;
    }
    public Adress getAdress(){
        return this.adress;
    }

    public void addEmployee(Employee employee){
        this.employees.add(employee);
    }

    public void removeEmployee(Employee employee){
        this.employees.remove(employee);
    }

    public double payroll(){
        double sum = 0;
        for (Employee x : employees){
            sum+= x.getSalary();
        }
        return sum;
    }






}
