package defpackage;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class s72 extends r72 {

    public static final class a extends u01 implements Function1 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            rt0.f(str, "line");
            return str;
        }
    }

    public static final class b extends u01 implements Function1 {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.a = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            rt0.f(str, "line");
            return this.a + str;
        }
    }

    public static final Function1 b(String str) {
        return str.length() == 0 ? a.a : new b(str);
    }

    public static final String c(String str, String str2, String str3) {
        int i;
        String str4;
        rt0.f(str, "<this>");
        rt0.f(str2, "newIndent");
        rt0.f(str3, "marginPrefix");
        if (!(!z72.q(str3))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List listZ = a82.Z(str);
        int length = str.length() + (str2.length() * listZ.size());
        Function1 function1B = b(str2);
        int iH = nt.h(listZ);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : listZ) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                nt.o();
            }
            String str5 = (String) obj;
            String strSubstring = null;
            if ((i2 == 0 || i2 == iH) && z72.q(str5)) {
                str5 = null;
            } else {
                int length2 = str5.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i = -1;
                        break;
                    }
                    if (!kr.c(str5.charAt(i4))) {
                        i = i4;
                        break;
                    }
                    i4++;
                }
                if (i != -1) {
                    int i5 = i;
                    if (z72.A(str5, str3, i, false, 4, null)) {
                        int length3 = i5 + str3.length();
                        rt0.d(str5, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str5.substring(length3);
                        rt0.e(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (str4 = (String) function1B.invoke(strSubstring)) != null) {
                    str5 = str4;
                }
            }
            if (str5 != null) {
                arrayList.add(str5);
            }
            i2 = i3;
        }
        String string = ((StringBuilder) vt.F(arrayList, new StringBuilder(length), (124 & 2) != 0 ? ", " : ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        rt0.e(string, "toString(...)");
        return string;
    }

    public static final String d(String str, String str2) {
        rt0.f(str, "<this>");
        rt0.f(str2, "marginPrefix");
        return c(str, "", str2);
    }

    public static /* synthetic */ String e(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return d(str, str2);
    }
}
