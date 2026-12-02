package android.content;

/** Desktop stub of android.content.DialogInterface，供 AlertDialog.Builder 回调签名使用。 */
public interface DialogInterface {
    void cancel();
    void dismiss();

    interface OnClickListener {
        void onClick(DialogInterface dialog, int which);
    }

    interface OnCancelListener {
        void onCancel(DialogInterface dialog);
    }

    interface OnDismissListener {
        void onDismiss(DialogInterface dialog);
    }
}