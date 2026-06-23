package org.bank.system.repository;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public final class FileRepository {

    public boolean createFile(String path) {
        File file = new File(path);

        try {
            File parent = file.getParentFile();

            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            if (!file.exists()) {
                return file.createNewFile();
            }

            return true;
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public void writeToFile(String path, String content) {
        try (FileWriter writer = new FileWriter(path, true)) {
            writer.write(content + System.lineSeparator());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public String readFile(String path) {
        StringBuilder builder = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = reader.readLine()) != null) {
                builder.append(line);
                builder.append(System.lineSeparator());
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        return builder.toString();
    }

    public long fileLines(String fileName) {
        Path path = Paths.get(fileName);

        try (Stream<String> stream = Files.lines(path)) {
            return stream.count();
        } catch (IOException exception) {
            System.out.println(exception.getMessage());
        }

        return 0;
    }

    public List<String> loadDataToList(String fileName) {
        ArrayList<String> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = br.readLine()) != null) {
                data.add(line);
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        return data;
    }

    public void reWriteFile(String fileName, List<String> data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            for (String clientInfo : data) {
                writer.write(clientInfo);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

}
