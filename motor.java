public class motor {
    String Color;
    String Tipe;

    public void nyala(){
        System.out.println(" motor warna " + this.Color + " dan " + this.Tipe + " nyalakan mesin.");
    }
    public void mati(){
        System.out.println(" motor warna " + this.Color + " dan " + this.Tipe + " matikan mesin.");

    }
    public void klakson(){
        System.out.println(" motor warna " + this.Color + " dan " + this.Tipe + " bunyikan klakson ");
    }
}