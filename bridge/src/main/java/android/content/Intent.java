package android.content;

public class Intent {
    public static final int FLAG_ACTIVITY_NEW_TASK = 0x10000000;

    private String action;
    private final java.util.Map<String, Object> extras = new java.util.HashMap<>();
    private int flags;

    public Intent() {
    }

    public Intent(String action) {
        this.action = action;
    }

    public Intent(Context context, Class<?> cls) {
    }

    public Intent setAction(String action) {
        this.action = action;
        return this;
    }

    public String getAction() {
        return action;
    }

    public Intent putExtra(String key, String value) {
        extras.put(key, value);
        return this;
    }

    public Intent putExtra(String key, int value) {
        extras.put(key, value);
        return this;
    }

    public Intent putExtra(String key, boolean value) {
        extras.put(key, value);
        return this;
    }

    public String getStringExtra(String key) {
        Object value = extras.get(key);
        return value instanceof String ? (String) value : null;
    }

    public int getIntExtra(String key, int def) {
        Object value = extras.get(key);
        return value instanceof Integer ? (Integer) value : def;
    }

    public boolean hasExtra(String key) {
        return extras.containsKey(key);
    }

    public Intent setFlags(int flags) {
        this.flags = flags;
        return this;
    }

    public Intent addFlags(int flags) {
        this.flags |= flags;
        return this;
    }

    public int getFlags() {
        return flags;
    }
}