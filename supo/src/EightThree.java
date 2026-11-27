import java.util.List;

public class EightThree {
    public static <T extends Comparable<T>> boolean isSorted(List<T> l) {
        if (l == null || l.size() <= 1) {
            return true;
        } else {
            List<T> newl = l.stream().sorted().toList();
            return newl.equals(l);
        }
    }
}
