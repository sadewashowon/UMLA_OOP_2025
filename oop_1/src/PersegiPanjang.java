public class PersegiPanjang {

    int panjang;
    int lebar;

    public PersegiPanjang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public PersegiPanjang() {
        this.panjang = 0;
        this.lebar = 0;
    }

    public void setPanjang(int panjang) {
        this.panjang = panjang;
    }

    public void setLebar(int lebar) {
        this.lebar = lebar;
    }

    public void luas(){
        System.out.println("Luasnya adalah: "+(this.panjang * this.lebar) );
    }

}
