import java.util.ArrayList;

public class MainCore {

    static void main() {
        // input from the user
//        System.out.println("Masukkan sisi anda?");
//        java.util.Scanner scanner = new java.util.Scanner(System.in);
//        double sisi = scanner.nextDouble();
//        //create a new object
//        Kubus kubus = new Kubus();
//        kubus.setSisiLuar(sisi);
//        double luasKubus = kubus.luasKubus();
//        double volumeKubus = kubus.volumeKubus();
//        System.out.println("Luas Kubusnya: "+ luasKubus);
//        System.out.println("Volume Kubusnya: "+ volumeKubus);


        // create an object input
        MyInput input = new MyInput();
//        double panjangUser = input.input("Masukkan Panjang Anda?").nextDouble();
//        double lebarUser = input.input("Masukkan Lebar Anda?").nextDouble();
//        double tinggiUser = input.input("Masukkan Tinggi Anda?").nextDouble();
//
//        // create a new object
//        Balok balok = new Balok();
//        balok.setLebar(lebarUser);
//        balok.setTinggi(tinggiUser);
//        balok.setPanjang(panjangUser);
//
//        double luasBalok = balok.luasBalok();
//        double volumeBalok =  balok.volumeBalok();
//        System.out.println("Luas Balok: "+luasBalok);
//        System.out.println("Volume Balok: "+volumeBalok);

//        MyCar myCar = new MyCar("Honda", "4", "Manual");
//        System.out.println("Merk: "+myCar.getMerk());

        System.out.println("Toko Makmur Jaya ==> Cuci Mobil");
        ArrayList<MyCar> myCars = new ArrayList<>();
        while(true){
            System.out.println("Opsi Menu: ");
            System.out.println("1. Tambah Mobil");
            System.out.println("2. Hapus Mobil");
            System.out.println("3. Selesai");

            int userInput = input.input("Masukan pilihan anda: ").nextInt();
            if (userInput == 1){
                String namaMobil = input.input("Nama Mobil: ").next();
                String merkMobil = input.input("Merk Mobil: ").next();
                MyCar newCar = new MyCar(
                        merkMobil, namaMobil, ""
                );
                myCars.add(
                        newCar
                );
            }

            if (userInput == 3){
                System.out.println("Terima kasih stok mobil anda adalah "+myCars.size());
                break;
            }
        }
    }

}
