
import java.util.ArrayList;

public class MainClass {
    public static void main(String[] args) {
        ArrayList<Kendaraan> daftar = new ArrayList<>();
        daftar.add(new Mobil("AG 1234 AB", "Avanza", 350000, true));
        daftar.add(new Motor("AG 5678 CD", "Vario", 80000));

        int[] lama = {2, 3};
        double total = 0;

        for (int i = 0; i < daftar.size(); i++) {
            Kendaraan k = daftar.get(i);
            double biaya = k.hitungBiayaSewa(lama[i]);
            total = total + biaya;

            k.tampilkanInfo();
            String label = jenisDari(k) + " " + k.getMerk() + " (" + k.getPlatNomor() + ") - " + lama[i] + " hari";
            System.out.println(String.format("%-33s : %s", label, Kendaraan.formatRupiah(biaya)));
            System.out.println();
        }

        System.out.println(String.format("%-33s : %s", "Total biaya sewa", Kendaraan.formatRupiah(total)));
    }

    private static String jenisDari(Kendaraan k) {
        if (k instanceof Mobil) {
            return "Mobil";
        }
        return "Motor";
    }
}
    

