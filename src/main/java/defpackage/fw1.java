package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class fw1 implements Serializable {
    public static final a b = new a(null);
    public final Pattern a;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b implements Serializable {
        public static final a c = new a(null);
        private static final long serialVersionUID = 0;
        public final String a;
        public final int b;

        public static final class a {
            public a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public b(String str, int i) {
            rt0.f(str, "pattern");
            this.a = str;
            this.b = i;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.a, this.b);
            rt0.e(patternCompile, "compile(...)");
            return new fw1(patternCompile);
        }
    }

    public fw1(Pattern pattern) {
        rt0.f(pattern, "nativePattern");
        this.a = pattern;
    }

    private final Object writeReplace() {
        String strPattern = this.a.pattern();
        rt0.e(strPattern, "pattern(...)");
        return new b(strPattern, this.a.flags());
    }

    public final boolean a(CharSequence charSequence) {
        rt0.f(charSequence, "input");
        return this.a.matcher(charSequence).matches();
    }

    public final String b(CharSequence charSequence, String str) {
        rt0.f(charSequence, "input");
        rt0.f(str, "replacement");
        String strReplaceAll = this.a.matcher(charSequence).replaceAll(str);
        rt0.e(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final List c(CharSequence charSequence, int i) {
        rt0.f(charSequence, "input");
        a82.j0(i);
        Matcher matcher = this.a.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return mt.b(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i > 0 ? xr1.e(i, 10) : 10);
        int i2 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i2 >= 0 && arrayList.size() == i2) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.a.toString();
        rt0.e(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public fw1(String str) {
        rt0.f(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        rt0.e(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
