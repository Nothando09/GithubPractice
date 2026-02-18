public interface Shapes {

    //Normal interface with multiple abstact methods

    void draw();
    double getArea();
    void setColor(String color);

}


class Circle implements Shapes{
    private double radius;
    private String color;

    public Circle(double radius ,String color){
        this.radius = radius;
        this.color =  color;
       
    }

    @Override
    public void draw(){
        System.out.println("Drawing a " + color + "circle");
    }

    @Override
    public double getArea(){

        return Math.PI* radius *radius;
    }

    @Override
    public void setColor(String color){
        this.color = color;
    }

    public String getcolor(){
        return color;

    }
}

class Main{
    public static void main(String[] args){

        Shapes shape1 = new Circle(3.0 ,"red");
        shape1.draw();
        shape1.getArea();
        shape1.setColor("blue");
      

    }
}