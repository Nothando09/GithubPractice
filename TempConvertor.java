public class TempConvertor {

    public static double Temp(double C){
        double F =(C*9/5) + 32;
        return F;

    }

    public static void main(String[] args){
        System.out.println("Temp in from degrees in Fahrenheit is :" + Temp(9.));
    }
    
}
