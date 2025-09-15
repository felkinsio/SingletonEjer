public class App {
    public static void main(String[] args) throws Exception {

        Boiler boiler;

        boiler = Boiler.getBoiler();

        boiler.llenar();

        boiler.vaciar();

        boiler.mezclar();
    }
}
