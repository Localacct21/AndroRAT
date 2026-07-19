import java.util.Date;
import java.util.HashMap;
import java.util.Map;

class CursorMock {
    int pos = 0;
    int count = 1000;
    Map<String, Integer> cols = new HashMap<>();

    public CursorMock() {
        cols.put("address", 0);
        cols.put("date", 1);
        cols.put("person", 2);
        cols.put("body", 3);
    }

    public boolean moveToFirst() { pos = 0; return count > 0; }
    public void moveToNext() { pos++; }
    public int getCount() { return count; }
    public int getColumnIndexOrThrow(String name) { return cols.get(name); }
    public String getString(int index) {
        if (index == 0) return "1234567890";
        if (index == 1) return "1626700000";
        if (index == 2) return "John Doe";
        if (index == 3) return "Hello world message body";
        return "";
    }
}

public class Benchmark {

    public static void runOriginal(CursorMock cur) {
        if (cur.moveToFirst()) {
            for (int i = 0; i < cur.getCount(); ++i) {
                String number = cur.getString(cur.getColumnIndexOrThrow("address"));
                String date = cur.getString(cur.getColumnIndexOrThrow("date"));
                String person = cur.getString(cur.getColumnIndexOrThrow("person"));
                String body = cur.getString(cur.getColumnIndexOrThrow("body"));
                cur.moveToNext();
            }
        }
    }

    public static void runOptimized(CursorMock cur) {
        if (cur.moveToFirst()) {
            int addressIdx = cur.getColumnIndexOrThrow("address");
            int dateIdx = cur.getColumnIndexOrThrow("date");
            int personIdx = cur.getColumnIndexOrThrow("person");
            int bodyIdx = cur.getColumnIndexOrThrow("body");
            for (int i = 0; i < cur.getCount(); ++i) {
                String number = cur.getString(addressIdx);
                String date = cur.getString(dateIdx);
                String person = cur.getString(personIdx);
                String body = cur.getString(bodyIdx);
                cur.moveToNext();
            }
        }
    }

    public static void main(String[] args) {
        CursorMock cur = new CursorMock();

        // Warmup
        for (int i = 0; i < 5000; i++) {
            runOriginal(cur);
            runOptimized(cur);
        }

        long start1 = System.nanoTime();
        for (int i = 0; i < 50000; i++) {
            runOriginal(cur);
        }
        long end1 = System.nanoTime();
        System.out.println("Original: " + (end1 - start1) / 1000000 + " ms");

        long start2 = System.nanoTime();
        for (int i = 0; i < 50000; i++) {
            runOptimized(cur);
        }
        long end2 = System.nanoTime();
        System.out.println("Optimized: " + (end2 - start2) / 1000000 + " ms");
    }
}
