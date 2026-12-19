package week3.java;

public class stringEx1 {
    public static void main(String[] args) {
        String a = "sai";
        String b = new String ("sai");
        String c = new String ("sai");
        System.out.println(a.equals(b));
System.out.println(a == b);

    }
}

/*
 srting is Immutable, it create new object
2 waes to creat object

1) string Literala
2) new keyword

== checks address reference
.equals checks content value
 */
