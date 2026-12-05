import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CinemaManager {
    private final ArrayList<Cinema> cinemas = new ArrayList<>();

    public void addCinema(Cinema cinema) {
        if(!cinemas.contains(cinema)) {
            cinemas.add(cinema);
        }
    }

    public void removeCinema(Cinema cinema) {
        cinemas.remove(cinema);
    }

    public void startAll() {
        for(Cinema cinema: cinemas) {
            cinema.startWorking();
        }
    }

    public void showAllBenefits() {
        for(Cinema cinema: cinemas) {
            cinema.showBenefits();
        }
    }

    public void endAll() {
        for(Cinema cinema: cinemas) {
            cinema.endWorking();
        }
    }

    public List<Cinema> getCinemas() {
        return Collections.unmodifiableList(cinemas);
    }
}
