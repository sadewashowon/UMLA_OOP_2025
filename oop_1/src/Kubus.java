public class Kubus {
    private double sisiLuar;

    public Kubus(){}

    public Kubus(double sisiUser) {
        this.sisiLuar = sisiUser;
    }

    public void setSisiLuar(double sisiLuar) {
        this.sisiLuar = sisiLuar;
    }

    public double luasKubus() {
        return 6*this.sisiLuar*this.sisiLuar;
    }

    public double volumeKubus(){
        return this.sisiLuar*this.sisiLuar*this.sisiLuar;
    }
}
