public class IMAX extends Cinema {
    public IMAX(String name) {
        super(name);
        System.out.println(name + " створений");
    }

    @Override
    public void showBenefits() {
        System.out.println("технології, власні формати");
    }

    @Override
    public void onEndWorking() {
        System.out.println("Що робить нас особливими?");
    }
}