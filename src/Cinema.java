public abstract class Cinema {
    private final String name;
    private boolean isWorking;

    public Cinema(String name) {
        this.name = name;
        System.out.println("Батько створений");
    }

    public void startWorking() {
        if(!isWorking) {
            isWorking = true;
            System.out.println(this.name + " почав показ фільмів");
        }
    }

    public void showBenefits() {
        System.out.println("Низька ціна, великі зали");
    }

    public void endWorking() {
        if (!isWorking) {
            return;
        }

        isWorking = false;
        onEndWorking();
    }

    protected void onEndWorking() {

    }
}