package App;

import java.util.Locale;
import java.util.Scanner;
import Entities.*;


public class Program {
    public static void main (String[] args){
        Locale.setDefault(Locale.US);
        Scanner input = new Scanner(System.in);

        System.out.print("Nome do departamento: ");
        String departmentName = input.nextLine();
        System.out.print("Dia do pagamento: ");
        int payDay = input.nextInt();
        input.nextLine();
        System.out.print("Email: ");
        String email = input.nextLine();
        System.out.print("Telefone: ");
        String phone = input.nextLine();
        Adress adress = new Adress(email, phone);
        Department department = new Department(departmentName, payDay, adress);

        System.out.print("Quantos funcionarios tem o departamento? ");
        int x = input.nextInt();
        input.nextLine();
        for (int i = 0;i<x;i++){
            System.out.printf("Dados do funcionário %d#: %n", i+1);
            System.out.print("Nome: ");
            String name = input.nextLine();
            System.out.print("Salário: ");
            double salary = input.nextDouble();
            input.nextLine();
            Employee employees = new Employee(name, salary);
            department.addEmployee(employees);
        }
        showReport(department);

    }
    private static void showReport(Department dept){
        System.out.println("FOLHA DE PAGAMENTO: ");
        System.out.printf("Departamento %s = %.2f%n", dept.getName(), dept.payroll());
        System.out.printf("Pagamento realizado no dia %d%n", dept.getPayDay());
        System.out.println("Funcionários: ");


        /*
        for (int i = 0; i<dept.getEmployees().size();i++){
            System.out.println(dept.getEmployees().get(i).getName());
        }
        //Faz a mesma coisa que o for abaixo, mas utilizando exclusivamente o objeto dept**

        */
        for (Employee x : dept.getEmployees()){
            System.out.println(x.getName());
        }


        System.out.printf("Para tirar dúvidas, por favor entrar em contato com: %s%n", dept.getAdress().getEmail());
    }
}
