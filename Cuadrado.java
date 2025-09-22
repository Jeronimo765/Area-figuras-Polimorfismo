public class Cuadrado extends Figura {
    public Cuadrado(Integer lado) {
        super(lado, lado); 
    }

    @Override
    public Integer figura() {
        return num1 * num2; 
    }
}
