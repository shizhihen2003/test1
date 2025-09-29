package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* loaded from: classes.dex */
public final class k31 implements j31 {
    public final LocaleList a;

    public k31(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // defpackage.j31
    public String a() {
        return this.a.toLanguageTags();
    }

    @Override // defpackage.j31
    public Object b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return this.a.equals(((j31) obj).b());
    }

    @Override // defpackage.j31
    public Locale get(int i) {
        return this.a.get(i);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.j31
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // defpackage.j31
    public int size() {
        return this.a.size();
    }

    public String toString() {
        return this.a.toString();
    }
}
