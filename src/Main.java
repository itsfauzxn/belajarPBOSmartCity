import java.util.Scanner;

public class Main {
    static void main() {
        // 1. mencetak objek bangunan baru
        Building balaikota = new Building();

        // 2. Mengisi daya menggunakan method addBuilding
        balaikota.addBuilding("Balai Kota Smart City", "Jl. Merdeka No. 1", 5);

        // 3. menampilkan informasi bangunan
        balaikota.displayBuildingInfo();

        System.out.println("\n--------------------");

        // contoh menambah bangunan lain
        Building rumahsakit = new Building();
        rumahsakit.addBuilding("RSUD Harapan Sehat", "Jl. Kesehatan No.99", 10);
        rumahsakit.displayBuildingInfo();
    }
}