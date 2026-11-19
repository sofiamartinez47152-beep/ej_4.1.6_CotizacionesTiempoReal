public class TablaResumen implements ObservadorCotizacion{
    @Override
    public void actualizar(String simbolo, double precioActual, double variacionPorcentual) {
        String signo = variacionPorcentual >= 0 ? "+" : "";
        System.out.printf("Tabla Resumen: %s | Precio: $%.2f | Var: %s%.2f%%%n",
                simbolo, precioActual, signo, variacionPorcentual);
    }
}