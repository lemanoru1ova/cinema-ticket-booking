import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileService {

    public static final String MOVIES_FILE    = "data/movies.txt";
    public static final String SHOWTIMES_FILE = "data/showtimes.txt";
    public static final String SEATS_FILE     = "data/seats.txt";
    public static final String BOOKINGS_FILE  = "data/bookings.txt";

    public FileService() {
        prepareDataFolder();
        initializeFilesIfMissing();
    }

    private void prepareDataFolder() {
        File dataFolder = new File("data");
        if (!dataFolder.exists()) {
            boolean created = dataFolder.mkdirs();
            if (created) {
                System.out.println("[FileService] 'data' created.");
            }
        }
    }

    private void initializeFilesIfMissing() {
        if (!fileExists(MOVIES_FILE)) {
            createMoviesFile();
        }
        if (!fileExists(SHOWTIMES_FILE)) {
            createShowtimesFile();
        }
        if (!fileExists(SEATS_FILE)) {
            createSeatsFile();
        }
        if (!fileExists(BOOKINGS_FILE)) {
            createEmptyBookingsFile();
        }
    }

    private boolean fileExists(String path) {
        File f = new File(path);
        return f.exists() && f.isFile();
    }

    private void createMoviesFile() {
        ArrayList<String> lines = new ArrayList<>();
        lines.add("M1|Inception|Sci-Fi|148|PG-13|A thief who steals corporate secrets through dream-sharing.");
        lines.add("M2|Interstellar|Sci-Fi|169|PG-13|Explorers travel through a wormhole in search of a new home.");
        lines.add("M3|The Dark Knight|Action|152|PG-13|Batman faces the Joker in Gotham City.");
        lines.add("M4|Parasite|Drama|132|R|A poor family schemes to become employed by a wealthy household.");
        lines.add("M5|Spirited Away|Animation|125|PG|A girl wanders into a world of spirits and must save her parents.");

        writeLines(MOVIES_FILE, lines);
        System.out.println("[FileService] " + MOVIES_FILE + " demo data created.");
    }

    private void createShowtimesFile() {
        ArrayList<String> lines = new ArrayList<>();
        lines.add("S1|M1|2025-01-15|18:00|Zal A|12.50");
        lines.add("S2|M1|2025-01-15|21:00|Zal A|12.50");
        lines.add("S3|M2|2025-01-16|19:30|Zal B|14.00");
        lines.add("S4|M2|2025-01-16|22:00|Zal B|14.00");
        lines.add("S5|M3|2025-01-17|17:00|Zal A|13.00");
        lines.add("S6|M3|2025-01-17|20:00|Zal A|13.00");
        lines.add("S7|M4|2025-01-18|18:30|Zal C|11.00");
        lines.add("S8|M5|2025-01-18|15:00|Zal C|10.00");
        lines.add("S9|M5|2025-01-18|19:00|Zal C|10.00");

        writeLines(SHOWTIMES_FILE, lines);
        System.out.println("[FileService] " + SHOWTIMES_FILE + " demo data created.");
    }

    private void createSeatsFile() {
        ArrayList<String> lines = new ArrayList<>();
        lines.add("rows=5");
        lines.add("cols=8");
        writeLines(SEATS_FILE, lines);
        System.out.println("[FileService] " + SEATS_FILE + " created.");
    }

    private void createEmptyBookingsFile() {
        writeLines(BOOKINGS_FILE, new ArrayList<>());
        System.out.println("[FileService] " + BOOKINGS_FILE + " created (empty).");
    }

    public ArrayList<String> readLines(String path) {
        ArrayList<String> lines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("[FileService] Error reading: " + path + " -> " + e.getMessage());
        }

        return lines;
    }

    public void writeLines(String path, ArrayList<String> lines) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("[FileService] Error writing: " + path + " -> " + e.getMessage());
        }
    }

    public void appendLine(String path, String line) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path, true))) {
            writer.write(line);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("[FileService] Error appending: " + path + " -> " + e.getMessage());
        }
    }
}