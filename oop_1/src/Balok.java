public class Balok {

    private double panjang, lebar, tinggi;

    public void setPanjang(double panjang) {
        this.panjang = panjang;
    }

    public void setLebar(double lebar) {
        this.lebar = lebar;
    }

    public void setTinggi(double tinggi) {
        this.tinggi = tinggi;
    }

    public double getPanjang() {
        return panjang;
    }

    public double getLebar() {
        return lebar;
    }

    public double getTinggi() {
        return tinggi;
    }

    public double luasBalok(){
        return 2 * (this.panjang*this.lebar) + (this.panjang*this.tinggi) + (this.lebar*this.tinggi);
    }

    public double volumeBalok(){
        return this.panjang * this.lebar * this.tinggi;
    }
}
