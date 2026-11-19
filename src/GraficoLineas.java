public class GraficoLineas implements ObservadorCotizacion{
    @Override
    public void actualizar(String simbolo, double precioActual, double variacionPorcentual){
        //Solo se usa el precio actual para dibujar el nuevo punto en el gráfico
        System.out.printf("Gráfico de Líneas: Agregando punto para %s en $%.2f%n", simbolo, precioActual);
    }
}