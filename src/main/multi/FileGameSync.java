package main.multi;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileGameSync {

    private final String gameId;
    private final File gameFile;

    public FileGameSync(String gameId) {
        this.gameId = gameId;
        this.gameFile = MultiPaths.gameFile(gameId);
    }

    public File getGameFile() { return gameFile; }

    public void hostInit(String whiteName) throws IOException {
        if (gameFile.exists()) throw new IOException("La partie existe déjà: " + gameFile);
        String line = Event.init(gameId, whiteName).toJsonLine() + "\n";
        safeRewrite(line);
    }

    public void join(String blackName) throws IOException {
        if (!gameFile.exists()) throw new FileNotFoundException("Partie introuvable: " + gameFile);
        appendLine(Event.join(blackName).toJsonLine() + "\n");
    }

    public List<Event> readAll() throws IOException {
        List<String> lines = readAllLines();
        ArrayList<Event> events = new ArrayList<>();
        for (String l : lines) {
            Event e = Event.parseLine(l);
            if (e != null) events.add(e);
        }
        return events;
    }

    public List<Event> readMoves() throws IOException {
        List<Event> all = readAll();
        ArrayList<Event> moves = new ArrayList<>();
        for (Event e : all) if ("move".equals(e.type)) moves.add(e);
        return moves;
    }

    public void appendMove(Event move) throws IOException {
        appendLine(move.toJsonLine() + "\n");
    }

    public int lastSeq() throws IOException {
        int last = 0;
        for (Event e : readMoves()) last = Math.max(last, e.seq);
        return last;
    }

    // ---------- I/O helpers ----------
    private List<String> readAllLines() throws IOException {
        if (!gameFile.exists()) return new ArrayList<>();
        return Files.readAllLines(gameFile.toPath());
    }

    private void appendLine(String line) throws IOException {
        // Read entire file, append, atomic rewrite (petits fichiers -> ok)
        StringBuilder sb = new StringBuilder();
        if (gameFile.exists()) sb.append(Files.readString(gameFile.toPath()));
        sb.append(line);
        safeRewrite(sb.toString());
    }

    private void safeRewrite(String content) throws IOException {
        File tmp = new File(gameFile.getParentFile(), gameFile.getName() + ".tmp");
        Files.writeString(tmp.toPath(), content, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        // rename atomique si possible, sinon move remplace
        Files.move(tmp.toPath(), gameFile.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }
}
