package weekfour;
class Dad{
    void asset(){
        System.out.println("2500000");
    }
}
class Brother extends Dad {
    void asset() {
        System.out.println("5000000");

    }
}
class sister extends Dad {
    void asset() {
        System.out.println("NO asset");
    }
}

public class FamilyAsset {
    public static void main(String[] args) {
        Dad obj1 = new Dad();
        Brother obj2 = new Brother();
        sister obj3 = new sister();

        obj1.asset();
        obj2.asset();
        obj3.asset();

    }

}