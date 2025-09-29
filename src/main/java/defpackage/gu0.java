package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.R$id;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class gu0 implements fu0 {
    public static final fu0 a = new gu0();

    public static float e(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != view) {
                float fW = tl2.w(childAt);
                if (fW > f) {
                    f = fW;
                }
            }
        }
        return f;
    }

    @Override // defpackage.fu0
    public void a(View view) {
        Object tag = view.getTag(R$id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            tl2.z0(view, ((Float) tag).floatValue());
        }
        view.setTag(R$id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // defpackage.fu0
    public void b(View view) {
    }

    @Override // defpackage.fu0
    public void c(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
    }

    @Override // defpackage.fu0
    public void d(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
        if (z && view.getTag(R$id.item_touch_helper_previous_elevation) == null) {
            Float fValueOf = Float.valueOf(tl2.w(view));
            tl2.z0(view, e(recyclerView, view) + 1.0f);
            view.setTag(R$id.item_touch_helper_previous_elevation, fValueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }
}
