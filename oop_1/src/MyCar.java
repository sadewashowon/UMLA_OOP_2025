public class MyCar {
    private String Roda, Transmisi, Merk;

    public MyCar(String Merk, String Roda, String Transmisi){
        this.Roda = Roda;
        this.Transmisi = Transmisi;
        this.Merk = Merk;
    }

    public String getMerk() {
        return Merk;
    }

    public String getRoda() {
        return Roda;
    }

    public String getTransmisi() {
        return Transmisi;
    }
}
