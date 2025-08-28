
public class Lagartija {
    private int estomago;
    private int donas;
    private int moscaVerde;
    private int moscaAzul;

    public Lagartija (int estomago){
        this.estomago = estomago;
    }

    public String estadoEstomago (){

        System.out.println("Estado del estomago de la lagartija");
        System.out.println("Estomago: " + estomago);
        if(estomago >= 10){
            System.out.println("Lagartija llena");
            return "Estado del estomago: "+estomago;
        }else if(estomago <= -10) {
            System.out.println("Lagartija muerta");
            return "Estado del estomago: " + estomago;
        }
        else if(estomago >= 0 && estomago < 10){
            System.out.println("Lagartija comiendo");
            return "Estado del estomago: "+estomago;
        }
        else if(estomago < 0 && estomago > -10){
            System.out.println("Lagartija comiendo");
            return "Estado del estomago: "+estomago;
        }
    }

    public void comerDona(){
        estomago += donas;
    }

    public void comerMoscaVerde(){
        estomago += moscaVerde;
    }

    public void comerMoscaAzul(){
        estomago += moscaAzul;
    }
}
