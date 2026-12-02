package android.app;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;

/**
 * Desktop stub：桌面没有真实窗口，show() 只返回自身，不阻塞。
 * 扫码登录类源在桌面端拿不到弹窗，但不会因此类加载失败。
 */
public class AlertDialog implements DialogInterface {
    private boolean showing;

    public void show() {
        showing = true;
    }

    public void dismiss() {
        showing = false;
    }

    public void cancel() {
        showing = false;
    }

    public void setCancelable(boolean cancelable) {
    }

    public boolean isShowing() {
        return showing;
    }

    public View findViewById(int id) {
        return null;
    }

    public static class Builder {
        private final Context context;

        public Builder(Context context) {
            this.context = context;
        }

        public Builder setTitle(CharSequence title) {
            return this;
        }

        public Builder setTitle(int titleId) {
            return this;
        }

        public Builder setMessage(CharSequence message) {
            return this;
        }

        public Builder setMessage(int messageId) {
            return this;
        }

        public Builder setView(View view) {
            return this;
        }

        public Builder setCancelable(boolean cancelable) {
            return this;
        }

        public Builder setIcon(int iconId) {
            return this;
        }

        public Builder setNegativeButton(CharSequence text, OnClickListener listener) {
            return this;
        }

        public Builder setPositiveButton(CharSequence text, OnClickListener listener) {
            return this;
        }

        public Builder setNeutralButton(CharSequence text, OnClickListener listener) {
            return this;
        }

        public Builder setOnCancelListener(OnCancelListener listener) {
            return this;
        }

        public Builder setOnDismissListener(OnDismissListener listener) {
            return this;
        }

        public Builder setItems(CharSequence[] items, OnClickListener listener) {
            return this;
        }

        public AlertDialog create() {
            return new AlertDialog();
        }

        public AlertDialog show() {
            AlertDialog dialog = create();
            dialog.show();
            return dialog;
        }
    }
}