package androidx.lifecycle;

import defpackage.ey;
import defpackage.q40;
import defpackage.q82;
import defpackage.rt0;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ViewModelKt {
    private static final String JOB_KEY = "androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY";

    public static final ey getViewModelScope(ViewModel viewModel) throws IOException {
        rt0.f(viewModel, "<this>");
        ey eyVar = (ey) viewModel.getTag(JOB_KEY);
        if (eyVar != null) {
            return eyVar;
        }
        Object tagIfAbsent = viewModel.setTagIfAbsent(JOB_KEY, new CloseableCoroutineScope(q82.b(null, 1, null).plus(q40.c().g())));
        rt0.e(tagIfAbsent, "setTagIfAbsent(\n        …Main.immediate)\n        )");
        return (ey) tagIfAbsent;
    }
}
