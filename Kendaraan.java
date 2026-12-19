
public abstract class Kendaraan {
    private String platNomor;
    private String merk;
    private double tarifPerHari;

    public Kendaraan(String platNomor, String merk, double tarifPerHari) {
        this.platNomor = platNomor;
        this.merk = merk;
        this.tarifPerHari = tarifPerHari;
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public String getMerk() {
        return merk;
    }

    public double getTarifPerHari() {
        return tarifPerHari;
    }

    public void tampilkanInfo() {
        System.out.println("Merk       : " + merk);
        System.out.println("Plat       : " + platNomor);
        System.out.println("Tarif/Hari : " + formatRupiah(tarifPerHari));
    }

    public abstract double hitungBiayaSewa(int hari);

    public static String formatRupiah(double angka) {
        String s = String.valueOf(Math.round(angka));
        String hasil = "";
        int hitung = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            hasil = s.charAt(i) + hasil;
            hitung++;
            if (hitung % 3 == 0 && i != 0) {
                hasil = "." + hasil;
            }
        }
        return "Rp" + hasil;
    }
}
    
