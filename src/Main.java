import java.util.Scanner;

public class Main { // static indica que é o methodo não vai usar sua instância, ou seja, não vai usar o this. O método main é estático porque ele é chamado pela JVM sem criar uma instância da classe Main.
    public static void main(String[] args) throws Exception {
        var scanner = new Scanner(System.in);

        var male = new Person("João");
        male.incAge();
         // chamando o método estático da classe Person, sem precisar criar uma instância do objeto Person, pois o método é estático e pertence a classe Person e não a uma instância do objeto Person.
        var female = new Person("Maria");
        female.incAge();
   

        System.out.println("Male Name: " + male.getName() + " age: " + male.getAge());
        System.out.println("Female Name: " + female.getName() + " age: " + female.getAge()); 
    

    }
}
