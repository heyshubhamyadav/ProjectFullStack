public class Typecasting2 {
    public static void main(String[] args) {
        /*
         * double a = 98765.456;
         * int b;
         * b = (int) a;
         * short c = 55;
         * byte d;
         * d = (byte) c;
         * // System.out.println(a);
         * // System.out.println(b);
         * System.out.println(c);
         * System.out.println(d);
         */
        int a = 10;
        int b;
        b = ++a + a++ + ++a + a++ + ++a + a++ + ++a;
        System.out.println(a);
        System.out.println(b);

    }
}
