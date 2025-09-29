package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class ux1 extends ty {
    public int j;
    public int m;
    public LayoutInflater n;

    public ux1(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.m = i;
        this.j = i;
        this.n = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // defpackage.ty
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.n.inflate(this.m, viewGroup, false);
    }

    @Override // defpackage.ty
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.n.inflate(this.j, viewGroup, false);
    }
}
