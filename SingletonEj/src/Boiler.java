import java.util.EmptyStackException;

public class Boiler {
    private boolean estaLLeno = false;
    private boolean resistenciaEncendida = false;
    private static Boiler boiler;

    private Boiler(){
  
    }

    public static Boiler getBoiler(){
        if (boiler == null){
            return boiler = new Boiler();
        }
        else{
            return boiler;
        }
    }

    public void mezclar(){
        boiler = getBoiler();
        if (boiler.estaLLeno == true && boiler.resistenciaEncendida == false){
            System.out.println("se esta mezclando");
        }else{
            System.out.println("algo salio mal");
        }
    }

    public void vaciar(){
        boiler = getBoiler();
        if (boiler.estaLLeno == true && boiler.resistenciaEncendida == true){
            boiler.estaLLeno = false;
            boiler.resistenciaEncendida = false;
            System.out.println("se vacio el boiler");
        }else{
            System.out.println("hubo un error");
        }
    }

    public void llenar(){
        boiler = getBoiler();
        if (boiler.estaLLeno == false){
            boiler.estaLLeno = true;
            System.out.println("el boiler se lleno");
        }   
    }
}
