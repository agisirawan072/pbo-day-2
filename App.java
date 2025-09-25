public class App {
    public static void main(String[] args) throws Exception {
        motor motor1 = new motor();

        motor1.Color = "merah";
        motor1.Tipe = "matic";

        motor1.nyala();
        motor1.mati();
        motor1.klakson();



    }
}
