import java.awt.*;
import java.util.*;
import java.util.List;

public class StudentMarks {
    private final TreeMap<String, Integer> scores = new TreeMap<>();

    public void addStudent(String name, int score) {
        scores.put(name, score);
    }

    public List<String> listStudents() {
        return new ArrayList<>(scores.keySet());
    }

    public List<String> listTopP(int n) {
        List<String> topStudents = new ArrayList<>();
        if (n >= scores.size()) {
            topStudents = listStudents();
        }
        else {
            List<Map.Entry<String, Integer>> entryList = new ArrayList<>(scores.entrySet());
            entryList.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

            for (int i = 0; i < n; i++) {
                topStudents.add(entryList.get(i).getKey());
            }
        }
        return topStudents;
    }

    public int medianMark() {
        List<Integer> marks = new ArrayList<>(scores.values());
        Collections.sort(marks);
        if (scores.isEmpty()) {
            return 0;
        }
        else if (scores.size() % 2 == 0) {
            return ((marks.get(marks.size() / 2) + marks.get(marks.size() / 2 - 1)) / 2);
        }
        else {
            return (marks.get(marks.size() / 2));
        }
    }
}
