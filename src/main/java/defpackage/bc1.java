package defpackage;

import android.view.MotionEvent;

/* loaded from: classes.dex */
public abstract class bc1 {
    public static boolean a(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }
}
