package FileSearcher;

import java.io.File;
import java.util.*;
import java.util.concurrent.*;

public class FileSearcher {

    public static void main(String[] args) throws Exception {

        // CHANGE THIS PATH
    	String folderPath = args.length > 0 ? args[0] : "C:/Users/<your-username>/Documents";
    	String keyword = args.length > 1 ? args[1] : "focus";

        File folder = new File(folderPath);

        ExecutorService executor = Executors.newFixedThreadPool(5);
        List<Future<List<String>>> futures = new ArrayList<>();

        for (File file : folder.listFiles()) {
            if (file.isFile()) {
                FileSearchTask task = new FileSearchTask(file, keyword);
                futures.add(executor.submit(task));
            }
        }

        List<String> results = new ArrayList<>();

        for (Future<List<String>> future : futures) {
            results.addAll(future.get());
        }

        executor.shutdown();

        if (results.isEmpty()) {
            System.out.println("No matches found.");
        } else {
            System.out.println("Matches found:");
            results.forEach(System.out::println);
        }
    }
}
