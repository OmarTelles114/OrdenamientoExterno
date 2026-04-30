import java.io.*;
import java.util.*;

public class ExternalMergeSort {

    private static final int CHUNK_SIZE = 256 * 1024 * 1024; // reduccion
    private static final int MAX_OPEN_FILES = 10; // CLAVE

    public static void main(String[] args) throws Exception {
        List<File> chunks = partition("src/entrada.txt");
        File result = multiMerge(chunks);
        result.renameTo(new File("salida.txt"));
    }

    // =========================
    // 🔹 PARTICIÓN (OPTIMIZADA)
    // =========================
    public static List<File> partition(String input) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader(input));
        List<File> files = new ArrayList<>();

        List<Integer> buffer = new ArrayList<>();
        String line;
        int size = 0, index = 0;

        while ((line = br.readLine()) != null) {
            buffer.add(Integer.parseInt(line));
            size += 4;

            if (size >= CHUNK_SIZE) {
                files.add(writeChunk(buffer, index++));
                buffer.clear();
                size = 0;
            }
        }

        if (!buffer.isEmpty())
            files.add(writeChunk(buffer, index++));

        br.close();
        return files;
    }

    private static File writeChunk(List<Integer> buffer, int index) throws Exception {
        int[] arr = buffer.stream().mapToInt(i -> i).toArray();

        Mergesort ms = new Mergesort();
        ms.sort(arr, 0, arr.length - 1);

        File f = new File("temp_" + index + ".dat");
        BufferedWriter bw = new BufferedWriter(new FileWriter(f));

        for (int n : arr) bw.write(n + "\n");

        bw.close();
        return f;
    }

    // =========================
    // 🔹 MERGE MULTI-FASE
    // =========================
    public static File multiMerge(List<File> files) throws Exception {

        while (files.size() > 1) {

            List<File> newFiles = new ArrayList<>();

            for (int i = 0; i < files.size(); i += MAX_OPEN_FILES) {

                List<File> group = files.subList(i, Math.min(i + MAX_OPEN_FILES, files.size()));
                File merged = mergeGroup(group);

                newFiles.add(merged);

                // eliminar temporales
                for (File f : group) f.delete();
            }

            files = newFiles;
        }

        return files.get(0);
    }

    // =========================
    // 🔹 MERGE DE GRUPO
    // =========================
    private static File mergeGroup(List<File> files) throws Exception {

        PriorityQueue<Node> pq = new PriorityQueue<>();
        List<BufferedReader> readers = new ArrayList<>();

        for (int i = 0; i < files.size(); i++) {
            BufferedReader br = new BufferedReader(new FileReader(files.get(i)));
            readers.add(br);

            String line = br.readLine();
            if (line != null)
                pq.add(new Node(Integer.parseInt(line), i));
        }

        File out = File.createTempFile("merge_", ".dat");
        BufferedWriter bw = new BufferedWriter(new FileWriter(out));

        while (!pq.isEmpty()) {
            Node n = pq.poll();
            bw.write(n.value + "\n");

            BufferedReader br = readers.get(n.fileIndex);
            String line = br.readLine();

            if (line != null)
                pq.add(new Node(Integer.parseInt(line), n.fileIndex));
        }

        bw.close();
        for (BufferedReader br : readers) br.close();

        return out;
    }

    static class Node implements Comparable<Node> {
        int value, fileIndex;

        Node(int v, int f) {
            value = v;
            fileIndex = f;
        }

        public int compareTo(Node o) {
            return Integer.compare(value, o.value);
        }
    }
}