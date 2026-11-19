public class AlertaVolatilidad implements ObservadorCotizacion{
    private double umbralPorcentual;
    public AlertaVolatilidad(double umbralPorcentual){
        this.umbralPorcentual = umbralPorcentual;
    }
    @Override
    public void actualizar(String simbolo, double precioActual, double variacionPorcentual){
        //Uso Math.abs para que avise tanto si subió mucho como si bajó mucho
        if(Math.abs(variacionPorcentual) >= umbralPorcentual){
            System.out.printf("ALERTA VOLATILIDAD: %s varió un %.2f%% (Nuevo valor: $%.2f)%n",
                    simbolo, variacionPorcentual, precioActual);
        }
    }
}