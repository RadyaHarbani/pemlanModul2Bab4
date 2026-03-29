public class Swalayan {
    private String nomorPelanggan;
    private String nama;
    private double saldo;
    private String pin;
    private int salahPin = 0;
    private boolean isBlocked = false;

    public Swalayan(String nomorPelanggan, String nama, double saldo, String pin) {
        this.nomorPelanggan = nomorPelanggan;
        this.nama = nama;
        this.saldo = saldo;
        this.pin = pin;
    }

    public String getNomorPelanggan() {
        return nomorPelanggan;
    }

    public String getNama() {
        return nama;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    private boolean autentikasi(String inputPin) {
        if (isBlocked) {
            System.out.println("Akun diblokir!");
            return false;
        }

        if (this.pin.equals(inputPin)) {
            salahPin = 0;
            return true;
        } else {
            salahPin++;
            System.out.println("PIN salah!");

            if (salahPin >= 3) {
                isBlocked = true;
                System.out.println("Akun diblokir karena 3x salah PIN!");
            }
            return false;
        }
    }

    public void topUp(double jumlah, String inputPin) {
        if (!autentikasi(inputPin)) return;

        saldo += jumlah;
        System.out.println("Top up berhasil. Saldo sekarang: " + saldo);
    }

    public void pembelian(double jumlah, String inputPin) {
        if (!autentikasi(inputPin)) return;

        double cashback = hitungCashback(jumlah);

        if (saldo - jumlah < 10000) {
            System.out.println("Transaksi gagal! Saldo minimal Rp10.000");
            return;
        }

        saldo -= jumlah;
        saldo += cashback;

        System.out.println("Pembelian berhasil!");
        System.out.println("Cashback: " + cashback);
        System.out.println("Saldo sekarang: " + saldo);
    }

    private double hitungCashback(double jumlah) {
        String kode = nomorPelanggan.substring(0, 2);
        double cashback = 0;

        switch (kode) {
            case "38":
                if (jumlah > 1_000_000) cashback = jumlah * 0.05;
                break;

            case "56":
                if (jumlah > 1_000_000) cashback = jumlah * 0.07;
                else cashback = jumlah * 0.02;
                break;

            case "74":
                if (jumlah > 1_000_000) cashback = jumlah * 0.10;
                else cashback = jumlah * 0.05;
                break;
        }

        return cashback;
    }
}