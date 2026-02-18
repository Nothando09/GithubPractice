public class Person2 {
    String name;
    int age;

    public Person2(String name , int age){
        this.name = name;
        this .age = age;
    }
    
}

class SimpleExample{
    public static void main(String[] args){

        Person2[] people= new Person2[3];//an object of an array

        people[0] = new Person2("Thando", 22);
        people[1] = new Person2("Lily", 6);
        people[2] = new Person2("Pale", 8);


        for( int i = 0 ; i < people.length ;i++) {
            System.out.println(people[i].name + "is " + people[i].age + "years old");
        }



    }

    //another way ..this is actually better

        Person2[] people2 = {
            new Person2("thando" ,23),
            new Person2("Lynn" ,93),
            new Person2("Praise" ,33),

        };

}
