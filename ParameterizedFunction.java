public class ParameterizedFunction {

    //Function that takes a name as an input and greets that person

    public static void greetperson(String name){
        System.out.println("Hello" +  " " + name + "!");
        System.out.println("Nice to meet you" + " "  + name + "!");

    }

    public static void main (String[] args){

        //Calling function with different inputs

        greetperson("Thando");
        greetperson("Starr");
        greetperson("Alice");


    }
    
}
