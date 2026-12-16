import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

class MovieRentingSystem {
    private static class Entry {
        final int shop;
        final int movie;
        final int price;

        Entry(int shop, int movie, int price) {
            this.shop = shop;
            this.movie = movie;
            this.price = price;
        }
    }

    private static final Comparator<Entry> UNRENTED_COMP = (a, b) -> {
        if (a.price != b.price) return Integer.compare(a.price, b.price);
        return Integer.compare(a.shop, b.shop);
    };

    private static final Comparator<Entry> RENTED_COMP = (a, b) -> {
        if (a.price != b.price) return Integer.compare(a.price, b.price);
        if (a.shop != b.shop) return Integer.compare(a.shop, b.shop);
        return Integer.compare(a.movie, b.movie);
    };

    private final Map<Long, Entry> lookup;
    private final Map<Integer, TreeSet<Entry>> unrentedByMovie;
    private final TreeSet<Entry> rentedSet;

    public MovieRentingSystem(int n, int[][] entries) {
        lookup = new HashMap<>(entries.length * 2);
        unrentedByMovie = new HashMap<>();
        rentedSet = new TreeSet<>(RENTED_COMP);

        for (int[] e : entries) {
            int shop = e[0], movie = e[1], price = e[2];
            Entry entry = new Entry(shop, movie, price);
            lookup.put(encode(shop, movie), entry);
            unrentedByMovie
                .computeIfAbsent(movie, k -> new TreeSet<>(UNRENTED_COMP))
                .add(entry);
        }
    }

    public List<Integer> search(int movie) {
        List<Integer> res = new ArrayList<>(5);
        TreeSet<Entry> set = unrentedByMovie.get(movie);
        if (set == null) return res;

        for (Entry e : set) {
            res.add(e.shop);
            if (res.size() == 5) break;
        }
        return res;
    }

    public void rent(int shop, int movie) {
        Entry entry = lookup.get(encode(shop, movie));
        unrentedByMovie.get(movie).remove(entry);
        rentedSet.add(entry);
    }

    public void drop(int shop, int movie) {
        Entry entry = lookup.get(encode(shop, movie));
        rentedSet.remove(entry);
        unrentedByMovie.get(movie).add(entry);
    }

    public List<List<Integer>> report() {
        List<List<Integer>> res = new ArrayList<>(5);
        for (Entry e : rentedSet) {
            res.add(List.of(e.shop, e.movie));
            if (res.size() == 5) break;
        }
        return res;
    }

    private long encode(int shop, int movie) {
        return (((long) shop) << 20) | movie;
    }
}