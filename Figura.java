public class Figura {
    public Integer num1;
    public Integer num2;

    public Figura(Integer num1, Integer num2){
        this.num1 = num1;
        this.num2 = num2;
    }

    public Integer figura(){
        return num1 * num2; 
    }
}
