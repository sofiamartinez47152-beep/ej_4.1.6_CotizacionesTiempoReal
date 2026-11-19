public class Main {
    public static void main(String[] args) {
        AccionBursatil accion = new AccionBursatil("AAPL", 180.00);
        //Instancio los paneles
        ObservadorCotizacion grafico = new GraficoLineas();
        ObservadorCotizacion tabla = new TablaResumen();
        ObservadorCotizacion alerta = new AlertaVolatilidad(5.0); //Avisa si cambia un 5% o más
        //Los suscribo a la acción
        accion.suscribir(grafico);
        accion.suscribir(tabla);
        accion.suscribir(alerta);
        //Cambio chico, acá no debería saltar la alerta
        accion.actualizarPrecio(183.60);
        //Bajada fuerte, acá sí salta la alerta de volatilidad
        accion.actualizarPrecio(170.00);
        //Saco el gráfico de la lista
        accion.desuscribir(grafico);
        //Subida fuerte, ahora solo les avisa a la tabla y a la alerta
        accion.actualizarPrecio(185.00);
    }
}