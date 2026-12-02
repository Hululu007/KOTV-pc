package android.os;

import java.util.HashMap;
import java.util.Map;

public class Bundle {
    private final Map<String, Object> values = new HashMap<>();

    public Bundle() {
    }

    public void putString(String key, String value) {
        values.put(key, value);
    }

    public void putInt(String key, int value) {
        values.put(key, value);
    }

    public void putBoolean(String key, boolean value) {
        values.put(key, value);
    }

    public void putSerializable(String key, java.io.Serializable value) {
        values.put(key, value);
    }

    public String getString(String key) {
        Object value = values.get(key);
        return value instanceof String ? (String) value : null;
    }

    public String getString(String key, String def) {
        String value = getString(key);
        return value == null ? def : value;
    }

    public int getInt(String key, int def) {
        Object value = values.get(key);
        return value instanceof Integer ? (Integer) value : def;
    }

    public boolean getBoolean(String key, boolean def) {
        Object value = values.get(key);
        return value instanceof Boolean ? (Boolean) value : def;
    }

    public boolean containsKey(String key) {
        return values.containsKey(key);
    }

    public java.util.Set<String> keySet() {
        return values.keySet();
    }
}