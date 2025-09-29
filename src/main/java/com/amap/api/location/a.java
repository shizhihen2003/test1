package com.amap.api.location;

import com.amap.api.location.AMapLocationClientOption;
import defpackage.d23;

/* loaded from: classes.dex */
public class a implements Cloneable {
    public boolean a = false;
    public int b = 2;
    public int c = 0;
    public String d = "UNKNOWN";
    public long e = 0;
    public boolean f = false;
    public AMapLocationClientOption.b g = AMapLocationClientOption.b.Hight_Accuracy;

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public a clone() {
        a aVar = new a();
        try {
            super.clone();
        } catch (Throwable unused) {
        }
        try {
            aVar.c(this.b);
            aVar.b(this.c);
            aVar.h(this.a);
            aVar.f(this.e);
            aVar.g(this.d);
            aVar.e(this.g);
            aVar.d(this.f);
        } catch (Throwable th) {
            d23.h(th, "AMapLocationQualityReport", "clone");
        }
        return aVar;
    }

    public void b(int i) {
        this.c = i;
    }

    public void c(int i) {
        this.b = i;
    }

    public void d(boolean z) {
        this.f = z;
    }

    public void e(AMapLocationClientOption.b bVar) {
        this.g = bVar;
    }

    public void f(long j) {
        this.e = j;
    }

    public void g(String str) {
        this.d = str;
    }

    public void h(boolean z) {
        this.a = z;
    }
}
