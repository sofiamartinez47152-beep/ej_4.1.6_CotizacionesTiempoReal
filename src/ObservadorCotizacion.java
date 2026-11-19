//Interfaz que implementan todos los paneles que quieren recibir los cambios de precio
public interface ObservadorCotizacion{
    void actualizar(String simbolo, double precioActual, double variacionPorcentual);
}
