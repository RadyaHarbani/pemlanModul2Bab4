public class MainSwalayan {
    public static void main(String[] args) {
        System.out.println("\n-------------------------------------");
        System.out.println("Nama  : Radya Hukma Shabiyyaa Harbani");
        System.out.println("NIM   : 255150707111004");
        System.out.println("Kelas : Teknologi Informasi - A");
        System.out.println("-------------------------------------");

        Swalayan p1 = new Swalayan("5612345678", "Rod", 2000000, "1234");

        p1.pembelian(1200000, "1234");
        p1.topUp(500000, "1234");

        p1.pembelian(500000, "1111");
        p1.pembelian(500000, "1111");
        p1.pembelian(500000, "1111");

        p1.topUp(100000, "1234");
    }
}