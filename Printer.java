// Question 5: Multiple Inheritance with Interfaces
//Create multiple interfaces and implement them in a single class, showing method name conflicts resolution.

//1st interface
public interface Printer {
    void print();

    default void showStatus(){
        System.out.println("Printer status: Ready");
    }
}

// Second interface with same method name
 interface Scanner {
     void scanner();

    default void showStatus(){
     System.out.println("Printer status: Ready");
    }
    
}
// Third interface
interface Copier {
    void Copy();
}

// Class implementing multiple interfaces
class AllInOnePrinter implements Printer,Scanner,Copier{
    @Override
    public void print(){
        System.out.println("printing document...");
    }
    @Override
    public void scanner(){
        System.out.println("scanning document...");
    }
    @Override
    public void Copy(){
        System.out.println("copying document....");
        this.scanner(); // Use this class's scan method
        this.print();
    }

    @Override
    public void showStatus(){
        System.out.println("All-in-One Printer Status");
        Printer.super.showStatus(); // Call Printer's showStatus
        Scanner.super.showStatus();
        System.out.println("Copy function: Available");
    }
}

class Main{
    public static void main(String[] args){
        AllInOnePrinter device = new AllInOnePrinter();

        device.print();
        device.scanner();;
        device.showStatus();

        // Interface references
        Printer p = device;
        Scanner s = device;
        Copier c = device;
        
        p.print();
        s.scanner();
        c.Copy();
    }
}
