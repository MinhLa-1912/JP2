package main;

import java.util.ArrayList;
import java.util.List;

public class StringListManager {
    private List<String> stringList;

    public StringListManager() {
        stringList = new ArrayList<>();
    }

    public boolean addValue (String value) {
        if (stringList.contains(value)) {
            return false;
        }
        stringList.add(value);
        return true;
    }

    public void displayList() {
        if (stringList.isEmpty()) {
            System.out.println("Nothing in list");
            return;
        }

        for (String list : stringList) {
            System.out.println(list);
        }
    }
    public boolean searchValue (String value) {
        return stringList.contains(value);
    }

    public List<String> getStringList () {
        return stringList;
    }
}
