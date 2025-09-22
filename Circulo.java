public class Circulo extends Figura {
    public Integer radio;

    public Circulo(Integer num1, Integer num2, Integer radio) {
        super(num1, num2);
        this.radio = radio;
    }

    @Override
    public Integer figura() {
        return (int) (Math.PI * radio * radio);
    }
}
