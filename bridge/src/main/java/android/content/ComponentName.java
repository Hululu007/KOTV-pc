package android.content;

public class ComponentName {
    private final String pkg;
    private final String cls;

    public ComponentName(String pkg, String cls) {
        this.pkg = pkg;
        this.cls = cls;
    }

    public ComponentName(Context context, String cls) {
        this(context == null ? "" : context.getPackageName(), cls);
    }

    public String getPackageName() {
        return pkg == null ? "" : pkg;
    }

    public String getClassName() {
        return cls == null ? "" : cls;
    }
}