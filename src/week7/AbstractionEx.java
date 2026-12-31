package week7;
abstract class Umashankar{
    abstract void helicopterShot();
    void drive(){
        System.out.println("Umashanker knows drive");
    }
}
class Dhoni extends Umashankar{

    @Override
    void helicopterShot() {
        System.out.println("i know helicopterShort");
    }
}

public class AbstractionEx {
    public static void main(String[] args) {
        Umashankar obj=new Dhoni();
        obj.helicopterShot();
        obj.drive();

    }
}
/*
Abstraction - 2 types

abstract class
interface

hiding implementation,showing only essential parts

note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements it
 */