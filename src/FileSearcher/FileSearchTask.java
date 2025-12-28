package FileSearcher;

import java.io.*;
import java.util.*;
import java.util.concurrent.Callable;

public class FileSearchTask implements Callable<List<String>> {

    private final File file;
    private final String keyword;

    public FileSearchTask(File file, String keyword) {
        this.file = file;
        this.keyword = keyword;
    }

    @Override
    public List<String> call() throws Exception {
        List<String> results = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;
        int lineNumber = 1;

        while ((line = reader.readLine()) != null) {
            if (line.contains(keyword)) {
                results.add(
                    file.getAbsolutePath() +
                    " | Line " + lineNumber +
                    " | " + line.trim()
                );
            }
            lineNumber++;
        }

        reader.close();
        return results;
    }
}
