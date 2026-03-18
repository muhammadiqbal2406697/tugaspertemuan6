public class Main {
    public static void main(String[] args) {
        ObjekSegitiga segitiga1 = new ObjekSegitiga();

        ObjekSegitiga segitiga2 = new ObjekSegitiga(30, 10, 90);

        ObjekSegitiga segitiga3 = new ObjekSegitiga(20, 30, 60);

        System.out.println("Segitiga 1");
        System.out.println("Luas      : " + segitiga1.getLuas());
        System.out.println("Keliling  : " + segitiga1.getKeliling());
        System.out.println();

        System.out.println("Segitiga 2");
        System.out.println("Luas      : " + segitiga2.getLuas());
        System.out.println("Keliling  : " + segitiga2.getKeliling());
        System.out.println();

        System.out.println("Segitiga 3");
        System.out.println("Luas      : " + segitiga3.getLuas());
        System.out.println("Keliling  : " + segitiga3.getKeliling());
    }
}