package defpackage;

import android.content.Context;
import org.opencv.android.b;

/* loaded from: classes3.dex */
public abstract class ci1 {

    public class a extends pc {
        public a(Context context) {
            super(context);
        }

        @Override // defpackage.pc, defpackage.x21
        public void a(int i) {
            super.a(i);
            StringBuilder sb = new StringBuilder();
            sb.append("onManagerConnected:");
            sb.append(i);
        }
    }

    public static void a(Context context) {
        a aVar = new a(context);
        if (b.b()) {
            aVar.a(0);
        } else {
            b.a("4.6.0", context, aVar);
        }
    }
}
