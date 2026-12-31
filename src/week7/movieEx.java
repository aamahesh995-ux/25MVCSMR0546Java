package week7;
abstract class ranbir{
    abstract void outfit();
    void  act(){
        System.out.println("ranbir acts");
    }
}

class nc extends ranbir{

    @Override
    void outfit() {
        System.out.println("nc know outfit");
    }
}

public class movieEx {
    public static void main(String[] args) {
        ranbir obj = new nc();
        obj.outfit();
        obj.act();

    }
}
