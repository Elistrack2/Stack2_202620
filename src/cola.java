import java.util.LinkedList;
import java.util.Queue;
public class cola {
    private Queue<pedido>cola;

    public cola() {
        cola=new LinkedList<pedido>();
    }
    public void encolar(pedido x) {
        cola.add(x);
    }
    public pedido desencolocar() throws Exception {
        if(cola.isEmpty())
            throw new Exception("no hay elementos");
        else
            return cola.poll();

    }
    public pedido frente () throws Exception {
        if(cola.isEmpty())
            throw new Exception("cola sin elementos");
        return cola.peek();
    }
    public String mostrarelementos() {
        StringBuilder sb=new StringBuilder();
        for(pedido p:cola){
            sb.append(p.toString());
        }
        return  sb.toString().length()!=0?sb.toString():"no hay elementos";
    }

}
