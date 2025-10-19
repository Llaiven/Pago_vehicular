import java.util.LinkedList;
import java.util.Queue;

public class ColaAutos {
    private Queue<Auto> listaAutos;

    //crea la lista
    public ColaAutos() {
        listaAutos= new LinkedList<Auto>();
    }

    public void encolar(Auto auto){
        listaAutos.add(auto);
    }

    public Auto desencolar() throws Exception{
        if(listaAutos.isEmpty()){
            throw new Exception("No hay mas autos");
        }
        return listaAutos.poll();
    }

    @Override
    public String toString() {
        StringBuilder acum=new StringBuilder();

        for(Auto dato:listaAutos){
            acum.append(dato.toString());
        }
        return "Lista de Autos: "+acum.toString();
    }
}
