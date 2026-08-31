import obj.entity.Student;

import java.util.ArrayList;
import java.util.Scanner;

public class GateControl {
    static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        IO.println("Olá, seja bem-vindo\nQuantos alunos você quer cadastrar: ");
        int studentCount = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < studentCount; i++){

            IO.print("Qual nome do aluno?: ");
            String nameInput = sc.nextLine();

            IO.print("Quantos anos este aluno tem?: ");
            int ageInput = sc.nextInt();

            IO.print("Quantas notas esse aluno tem?: ");
            int gateCount = sc.nextInt();


            Student student = new Student(nameInput, ageInput);

            for (int j = 0; j < gateCount; j++){
                IO.print("ADicione a nota " +(j+1)+": ");
                double gate = sc.nextDouble();
                student.addGate(gate);
            }

            sc.nextLine();
            students.add(student);
            IO.println();

        }

        IO.println("===========Estudantes===========");
        for (Student std : students){
            IO.println("Aluno: " + std.getName());
            IO.println("Idade: " + std.getAge());
            IO.println("Notas:" + std.getGates());
            std.sumMedia();
            IO.println();
        }

    }

}
