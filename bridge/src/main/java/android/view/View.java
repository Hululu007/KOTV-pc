package android.view;

import android.content.Context;
import android.graphics.drawable.Drawable;

/**
 * Desktop stub of android.view.View。
 * 站点里的 WebView / 弹窗类会 new 或强转，这里只保证类型与常用签名存在，不做真实布局。
 */
public class View implements ViewParent {
    public static final int VISIBLE = 0;
    public static final int INVISIBLE = 4;
    public static final int GONE = 8;

    private final Context context;
    private int visibility = VISIBLE;
    private Object tag;
    private ViewParent parent;

    public View(Context context) {
        this.context = context;
    }

    public View(Context context, Object attrs) {
        this.context = context;
    }

    public Context getContext() {
        return context;
    }

    @Override
    public ViewParent getParent() {
        return parent;
    }

    public void setParent(ViewParent parent) {
        this.parent = parent;
    }

    public void setVisibility(int visibility) {
        this.visibility = visibility;
    }

    public int getVisibility() {
        return visibility;
    }

    public void setLayoutParams(ViewGroup.LayoutParams params) {
    }

    public ViewGroup.LayoutParams getLayoutParams() {
        return new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    public void setOnClickListener(OnClickListener listener) {
    }

    public void setOnLongClickListener(OnLongClickListener listener) {
    }

    public void setBackgroundColor(int color) {
    }

    public void setBackgroundDrawable(Drawable drawable) {
    }

    public void setBackgroundResource(int resId) {
    }

    public void setPadding(int left, int top, int right, int bottom) {
    }

    public void setTag(Object tag) {
        this.tag = tag;
    }

    public Object getTag() {
        return tag;
    }

    public int getWidth() {
        return 0;
    }

    public int getHeight() {
        return 0;
    }

    public void post(Runnable action) {
        if (action != null) action.run();
    }

    public void postDelayed(Runnable action, long delayMillis) {
        if (action != null) action.run();
    }

    public void invalidate() {
    }

    @Override
    public void requestLayout() {
    }

    public boolean isShown() {
        return visibility == VISIBLE;
    }

    public void setEnabled(boolean enabled) {
    }

    public boolean isEnabled() {
        return true;
    }

    public interface OnClickListener {
        void onClick(View v);
    }

    public interface OnLongClickListener {
        boolean onLongClick(View v);
    }
}