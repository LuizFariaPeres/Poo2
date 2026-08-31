package obj.entity;

import java.util.ArrayList;

public class Student {
    private String name;
    private int age;
    private ArrayList<Double> gates;

    public Student(String name, int age){
        this.name = name;
        this.age = age;
        this.gates = new ArrayList<>();
    }



    public void addGate(Double gate) throws Exception {
        if(gate <= 10){

            gates.add(gate);
        }else {
            throw new Exception("Nota invalida!\nO valor não pode exceder o 10");
        }
    }

    private void showGates(){
        for (Double gate : gates){
            IO.println(gate);
        }
    }
    public void sumMedia(){
        double result = 0;
        for (int i = 0 ; i < gates.size(); i++){
            result = result + gates.get(i);
        }

        double finalresult = result / gates.size();
        String formatedResult = String.format("%.1f", finalresult);
        IO.println("A media do aluno é de " + formatedResult);
    }

    public ArrayList<Double> getGates(){
        return gates;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
