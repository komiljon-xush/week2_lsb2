public class problem8 {
    public static void main(String[] args) {
        double aholi = 100000;
        int yil = 0;
        while (aholi < 200000) {
            aholi = aholi * 1.05;
            yil++;
        }
        System.out.println(yil + " yilda 200000 aholiga yetadi.");

    }
}
