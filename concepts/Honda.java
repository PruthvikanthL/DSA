package concepts;

public class Honda implements Car{
    @Override
    public void car() {
        System.out.println("Car running in honda");
    }

    @Override
    public void breaks() {
        System.out.println("break running in honda");
    }

    @Override
    public void horn() {
        System.out.println("Horn running in Honda");
    }
}
