package GenricsAndCollection;

import java.util.*;
import java.util.ArrayList;

public class Client {
    public static void main(String[] args) {
        Pair<Integer, String> p = new Pair<>();
        p.addFirst(46);
        p.addSecond("hello");





        //Pair<String, String> s = new Pair<>();
        Pair<Double, Double> d = new Pair<>();
        // everything is Object(backward compatibility
        Pair p1 = new Pair();
        p1.addFirst(1);
        p1.addSecond(1);

        List<Pair<Integer, String>> l = new ArrayList<>();
        //l.add(s); this cannot add because of s is not integer  , String
        l.add(p);
    }
}
