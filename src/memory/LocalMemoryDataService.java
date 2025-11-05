package memory;

import java.util.ArrayList;
import java.util.List;

public class LocalMemoryDataService implements DataService{

    private List<String> list = new ArrayList<>();

    @Override
    public void add(String text) throws LowMemoryExeption {
        if(list.size() > 4) {
            throw new LowMemoryExeption();
        }else {
            list.add(text);
        }
    }

    @Override
    public String get() throws NoSuchElementExeption {
        if(list.size() < 1) {
            throw new NoSuchElementExeption();
        }else {
            return list.remove(0);
        }
    }
}
