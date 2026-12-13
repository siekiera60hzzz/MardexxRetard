package ua.mardexx.retard.friends;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import org.slf4j.LoggerFactory;

final class FriendList {
    private record Friend(String name, @SerializedName("creation_date") String created) {}
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
    private static final Gson JSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path file;
    private final LinkedHashMap<String, Friend> entries = new LinkedHashMap<>();
    private boolean readable = true;

    private FriendList(Path file) { this.file = file; }

    static FriendList load(Path file) {
        var list = new FriendList(file);
        if (Files.notExists(file)) return list;
        try (var reader = Files.newBufferedReader(file)) {
            var records = JSON.fromJson(reader, Friend[].class);
            if (records == null) throw new JsonParseException("Missing friend array");
            for (var record : records) {
                if (record == null || record.name == null || record.created == null) {
                    throw new JsonParseException("Incomplete friend record");
                }
                list.entries.put(record.name, record);
            }
        } catch (IOException | JsonParseException ex) {
            list.entries.clear();
            list.readable = false;
            LoggerFactory.getLogger(ua.mardexx.retard.ClientBrand.NAME).warn("Could not read the local friend list");
        }
        return list;
    }

    boolean contains(String name) { return entries.containsKey(name); }
    java.util.Set<String> names() { return java.util.Set.copyOf(entries.keySet()); }
    String created(String name) { Friend f = entries.get(name); return f != null ? f.created : ""; }

    boolean clear() {
        if (!readable) return false;
        try {
            Files.createDirectories(file.getParent());
            var tmp = Files.createTempFile(file.getParent(), "mardexx-friends-", ".tmp");
            try {
                Files.writeString(tmp, JSON.toJson(java.util.List.of()));
                try { Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE); }
                catch (AtomicMoveNotSupportedException ex) { Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING); }
            } finally {
                Files.deleteIfExists(tmp);
            }
        } catch (IOException ex) {
            LoggerFactory.getLogger(ua.mardexx.retard.ClientBrand.NAME).warn("Could not save the local friend list");
            return false;
        }
        entries.clear();
        return true;
    }

    boolean change(String name, boolean add) {
        if (!readable) return false;
        var next = new LinkedHashMap<>(entries);
        if (add) next.put(name, new Friend(name, DATE.format(LocalDateTime.now())));
        else next.remove(name);
        try {
            Files.createDirectories(file.getParent());
            var tmp = Files.createTempFile(file.getParent(), "mardexx-friends-", ".tmp");
            try {
                Files.writeString(tmp, JSON.toJson(next.values()));
                try { Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE); }
                catch (AtomicMoveNotSupportedException ex) { Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING); }
            } finally {
                Files.deleteIfExists(tmp);
            }
        } catch (IOException ex) {
            LoggerFactory.getLogger(ua.mardexx.retard.ClientBrand.NAME).warn("Could not save the local friend list");
            return false;
        }
        entries.clear();
        entries.putAll(next);
        return true;
    }
}
