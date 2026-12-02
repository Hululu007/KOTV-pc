package android.widget;

import android.content.Context;

public class EditText extends TextView {
    private CharSequence hint = "";

    public EditText(Context context) {
        super(context);
    }

    public void setHint(CharSequence hint) {
        this.hint = hint;
    }

    public CharSequence getHint() {
        return hint;
    }

    public void setInputType(int type) {
    }

    public void setSelection(int index) {
    }
}