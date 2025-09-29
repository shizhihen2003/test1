package defpackage;

import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class gd2 {
    public final WeakReference a;

    public gd2(TextView textView) {
        this.a = new WeakReference(textView);
    }

    public static void a(Spannable spannable, TextView textView) {
        gd2[] gd2VarArr = (gd2[]) spannable.getSpans(0, spannable.length(), gd2.class);
        if (gd2VarArr != null) {
            for (gd2 gd2Var : gd2VarArr) {
                spannable.removeSpan(gd2Var);
            }
        }
        spannable.setSpan(new gd2(textView), 0, spannable.length(), 18);
    }
}
