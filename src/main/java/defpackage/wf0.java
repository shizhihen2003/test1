package defpackage;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class wf0 {
    public final AssetManager d;
    public final oc1 a = new oc1();
    public final Map b = new HashMap();
    public final Map c = new HashMap();
    public String e = ".ttf";

    public wf0(Drawable.Callback callback, vf0 vf0Var) {
        if (callback instanceof View) {
            this.d = ((View) callback).getContext().getAssets();
        } else {
            z31.c("LottieDrawable must be inside of a view for images to work.");
            this.d = null;
        }
    }

    public final Typeface a(uf0 uf0Var) {
        String strA = uf0Var.a();
        Typeface typeface = (Typeface) this.c.get(strA);
        if (typeface != null) {
            return typeface;
        }
        uf0Var.c();
        uf0Var.b();
        if (uf0Var.d() != null) {
            return uf0Var.d();
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.d, "fonts/" + strA + this.e);
        this.c.put(strA, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    public Typeface b(uf0 uf0Var) {
        this.a.b(uf0Var.a(), uf0Var.c());
        Typeface typeface = (Typeface) this.b.get(this.a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceE = e(a(uf0Var), uf0Var.c());
        this.b.put(this.a, typefaceE);
        return typefaceE;
    }

    public void c(String str) {
        this.e = str;
    }

    public void d(vf0 vf0Var) {
    }

    public final Typeface e(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
