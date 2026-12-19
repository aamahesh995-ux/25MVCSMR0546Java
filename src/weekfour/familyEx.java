package weekfour;

class SardarDad{
    int height() {
        return 510;
    }
}
class Sardar extends SardarDad{

}

public class familyEx {
    public static void main(String[] args) {
        Sardar obj = new Sardar();
        System.out.println(obj.height());

    }
}
