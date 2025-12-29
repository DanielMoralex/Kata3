package software.ulpgc.kata3.application;

import software.ulpgc.kata3.model.Movie;
import software.ulpgc.kata3.viewmodel.Histogram;
import software.ulpgc.kata3.viewmodel.HistogramBuilder;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        RemoteMovieLoader loader = new RemoteMovieLoader();
        List<Movie> movies = loader.loadAll();
        Histogram histogram = new HistogramBuilder(m->(m.year() / 10) * 10).buildWith(movies);
        for (int d : histogram) {
            System.out.println(d + ": " + histogram.count(d));
        }
    }
}
