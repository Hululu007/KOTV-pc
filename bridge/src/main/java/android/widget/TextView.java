package android.widget;

import android.content.Context;
import android.view.View;

public class TextView extends View {
    private CharSequence text = "";
    private int textColor;
    private float textSize;
    private int gravity;
    private int maxLines = Integer.MAX_VALUE;

    public TextView(Context context) {
        super(context);
    }

    public void setText(CharSequence text) {
        this.text = text;
    }

    public void setText(int resId) {
    }

    public CharSequence getText() {
        return text == null ? "" : text;
    }

    public void setTextColor(int color) {
        this.textColor = color;
    }

    public int getCurrentTextColor() {
        return textColor;
    }

    public void setTextSize(float size) {
        this.textSize = size;
    }

    public void setTextSize(int unit, float size) {
        this.textSize = size;
    }

    public float getTextSize() {
        return textSize;
    }

    public void setGravity(int gravity) {
        this.gravity = gravity;
    }

    public int getGravity() {
        return gravity;
    }

    public void setMaxLines(int maxLines) {
        this.maxLines = maxLines;
    }

    public void setSingleLine(boolean singleLine) {
    }

    public void setEllipsize(Object ellipsize) {
    }

    public void setLineSpacing(float add, float mult) {
    }

    public void setPadding(int left, int top, int right, int bottom) {
    }
}