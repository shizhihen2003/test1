package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import defpackage.ln;

/* loaded from: classes2.dex */
public abstract class wl {

    public class a extends lx1 {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, int i, int i2) {
            super(context, i);
            this.b = i2;
        }

        @Override // defpackage.lx1, defpackage.ul
        public ln a(ln.a aVar) {
            int i = this.b;
            if (i >= 0) {
                aVar.d(i);
            }
            return super.a(aVar);
        }
    }

    public class b extends l9 {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, int i) {
            super(context);
            this.b = i;
        }

        @Override // defpackage.l9, defpackage.ul
        public ln a(ln.a aVar) {
            int i = this.b;
            if (i >= 0) {
                aVar.d(i);
            }
            return super.a(aVar);
        }
    }

    public static ul a(Context context, int i) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        if (iMin > 720) {
            return new a(context, iMin > 1080 ? 1080 : 720, i);
        }
        return new b(context, i);
    }
}
