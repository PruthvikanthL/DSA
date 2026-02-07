package concepts;

public class BMW implements Car{
    @Override
    public void car() {
        System.out.println("car runiing in BMW ");
    }

    @Override
    public void breaks() {
        System.out.println("Break running in BMW");
    }

    @Override
    public void horn() {
        System.out.println("Horn is running in BMW");
    }
}
