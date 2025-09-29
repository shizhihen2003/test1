package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import java.lang.ref.SoftReference;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class tl1 {
    public final SoftReference a;
    public final SoftReference b;

    public tl1(Activity activity) {
        this(activity, null);
    }

    public static tl1 a(Context context) {
        return new tl1((Activity) context);
    }

    public static tl1 b(AppCompatActivity appCompatActivity) {
        return new tl1(appCompatActivity);
    }

    public static Intent g(ArrayList arrayList) {
        return new Intent().putParcelableArrayListExtra("extra_result_media", arrayList);
    }

    public Activity c() {
        return (Activity) this.a.get();
    }

    public Fragment d() {
        SoftReference softReference = this.b;
        if (softReference != null) {
            return (Fragment) softReference.get();
        }
        return null;
    }

    public rl1 e(int i) {
        return new rl1(this, i);
    }

    public sl1 f() {
        return new sl1(this);
    }

    public tl1(Activity activity, Fragment fragment) {
        this.a = new SoftReference(activity);
        this.b = new SoftReference(fragment);
    }
}
