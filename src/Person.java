import java.time.OffsetDateTime;

public class Person{


    private final String name;

    private int age;

    private int lastYearAgeInc = OffsetDateTime.now().getYear() -1;

    public void incAge(){
        if (this.lastYearAgeInc >= OffsetDateTime.now().getYear()) return;

        this.age+=1;

        this.lastYearAgeInc = OffsetDateTime.now().getYear();
    }

    public String getName() {
        return this.name;

    }

    public int getAge() {
        return age;
    }


    public Person(String name){
        this.name = name;
        this.age = 1;
    }

    //variaveis staticas nao estao acessiveis pelo this, pois o this é a instancia do objeto, e variaveis staticas nao estao ligadas a uma instancia de objeto, mas sim a classe em si.
}