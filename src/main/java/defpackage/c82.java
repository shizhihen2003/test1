package defpackage;

/* loaded from: classes2.dex */
public abstract class c82 extends b82 {
    public static Character H0(CharSequence charSequence, int i) {
        rt0.f(charSequence, "<this>");
        if (i < 0 || i > a82.L(charSequence)) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i));
    }

    public static String I0(String str, int i) {
        rt0.f(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(0, xr1.e(i, str.length()));
            rt0.e(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }
}
