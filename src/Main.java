public class Main {
    public static void main(String[] args) {
        CinemaManager cinemaManager = new CinemaManager();
        cinemaManager.addCinema(new Deluxe("Делюкс"));
        cinemaManager.addCinema(new Kinoman("Кіноман", 5));
        cinemaManager.addCinema(new Leipzig("Лейпціг"));
        cinemaManager.addCinema(new Multiplex("Мультіплекс"));
        cinemaManager.addCinema(new IMAX("АйМакс"));

        cinemaManager.startAll();
        cinemaManager.showAllBenefits();
        cinemaManager.endAll();
    }
}