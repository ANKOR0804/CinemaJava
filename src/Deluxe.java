public class Deluxe extends Cinema {

    public Deluxe(String name) {
        super(name);
        System.out.println(name + " створений");
    }

    @Override
    public void showBenefits() {
        System.out.println("5Д, всі зали люксові");
    }

    @Override
    public void onEndWorking() {
        System.out.println("Дякую за відвідування, заклад закривається");
    }
}