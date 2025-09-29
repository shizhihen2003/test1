package defpackage;

import com.hyphenate.util.HanziToPinyin;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class zq1 implements un0 {
    public static final Pattern b = Pattern.compile(HanziToPinyin.Token.SEPARATOR);
    public static final Pattern c = Pattern.compile(",");
    public final String a;

    public zq1(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        this.a = str;
    }

    @Override // defpackage.un0
    public un0 a() {
        return new zq1(b());
    }

    @Override // defpackage.un0
    public String b() {
        return this.a;
    }

    @Override // defpackage.un0
    public boolean c(String str) {
        for (String str2 : c.split(b.matcher(str).replaceAll(""))) {
            if (this.a.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((zq1) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.un0
    public String toString() {
        return b();
    }
}
