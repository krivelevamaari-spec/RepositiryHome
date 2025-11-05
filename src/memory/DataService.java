package memory;

public interface DataService {
    void add(String text) throws LowMemoryExeption;

    String get() throws NoSuchElementExeption;
}
