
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
//        MyInput input = new MyInput();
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

        MyCar myCar = new MyCar("Honda", "4", "Manual");
        System.out.println("Merk: "+myCar.getMerk());

    }

}
