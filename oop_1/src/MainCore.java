
public class MainCore {

    static void main() {

        // create a new object
        Employee employee1 = new Employee();

        // create persegi panjang
        PersegiPanjang persegiPanjang = new PersegiPanjang(5,10);
        persegiPanjang.luas();


        PersegiPanjang persegiPanjang2 = new PersegiPanjang();
        persegiPanjang2.setPanjang(60);
        persegiPanjang2.setLebar(50);
        persegiPanjang2.luas();

        //

    }

}
