import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class AccionBursatil{
    private String simbolo;
    private double precioActual;
    //Uso CopyOnWriteArrayList para que no tire error si alguien se suscribe o sale mientras estoy notificando
    private List<ObservadorCotizacion> suscriptores;

    public AccionBursatil(String simbolo, double precioInicial){
        this.simbolo = simbolo;
        this.precioActual = precioInicial;
        this.suscriptores = new CopyOnWriteArrayList<>();
    }
    public void suscribir(ObservadorCotizacion suscriptor){
        //Condición para evitar agregar nulos o repetir el mismo panel
        if(suscriptor != null && !suscriptores.contains(suscriptor)){
            suscriptores.add(suscriptor);
        }
    }
    public void desuscribir(ObservadorCotizacion suscriptor){
        suscriptores.remove(suscriptor);
    }
    //Recorro la lista y le paso los datos nuevos a cada panel
    private void notificar(double variacionPorcentual){
        for(ObservadorCotizacion suscriptor : suscriptores){
            suscriptor.actualizar(simbolo, precioActual, variacionPorcentual);
        }
    }
    public void actualizarPrecio(double nuevoPrecio){
        if(nuevoPrecio <= 0){
            return;
        }
        //Guardo el precio anterior para poder calcular el porcentaje de cambio
        double precioAnterior = this.precioActual;
        double variacionPorcentual = ((nuevoPrecio - precioAnterior) / precioAnterior) * 100;
        this.precioActual = nuevoPrecio;
        System.out.printf("\n[Mercado] %s pasó de $%.2f a $%.2f (%.2f%%)%n",
                simbolo, precioAnterior, nuevoPrecio, variacionPorcentual);
        //Aviso a todos los paneles suscriptos
        notificar(variacionPorcentual);
    }
}