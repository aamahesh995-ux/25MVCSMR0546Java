package weekfour;

class KeerthanaDad {
    void laddu(){
        System.out.println("KeerthanaDad won");
    }

}
class Keerthana extends KeerthanaDad {
    void laddu(){
        System.out.println("Keerthana won");
    }

}

public class PolymorphismEx {
    public static void main(String[] args) {
        KeerthanaDad obj = new Keerthana();
        obj.laddu();
    }
}

