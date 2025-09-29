package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.c;

/* loaded from: classes.dex */
public class g7 extends c {
    public g7() {
    }

    @Override // androidx.fragment.app.c
    public Dialog onCreateDialog(Bundle bundle) {
        return new f7(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.c
    public void setupDialog(Dialog dialog, int i) {
        if (!(dialog instanceof f7)) {
            super.setupDialog(dialog, i);
            return;
        }
        f7 f7Var = (f7) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        f7Var.supportRequestWindowFeature(1);
    }

    public g7(int i) {
        super(i);
    }
}
