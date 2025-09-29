package defpackage;

import cn.leancloud.LCObject;
import com.facebook.react.util.JSStackTrace;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class j62 implements vf1 {
    public static final j62 a = new j62();

    @Override // defpackage.vf1
    public Object b(r00 r00Var, Type type, Object obj) {
        qu0 qu0Var = r00Var.f;
        if (qu0Var.A() == 8) {
            qu0Var.i();
            return null;
        }
        if (qu0Var.A() != 12 && qu0Var.A() != 16) {
            throw new ou0("syntax error: " + gv0.a(qu0Var.A()));
        }
        int iL = 0;
        String strT = null;
        String strT2 = null;
        String strT3 = null;
        while (true) {
            String strI = qu0Var.I(r00Var.r());
            if (strI == null) {
                if (qu0Var.A() == 13) {
                    qu0Var.o(16);
                    break;
                }
                if (qu0Var.A() != 16 || !qu0Var.B(cc0.AllowArbitraryCommas)) {
                }
            }
            qu0Var.s(4);
            if (LCObject.KEY_CLASSNAME.equals(strI)) {
                if (qu0Var.A() == 8) {
                    strT = null;
                } else {
                    if (qu0Var.A() != 4) {
                        throw new ou0("syntax error");
                    }
                    strT = qu0Var.t();
                }
            } else if (JSStackTrace.METHOD_NAME_KEY.equals(strI)) {
                if (qu0Var.A() == 8) {
                    strT2 = null;
                } else {
                    if (qu0Var.A() != 4) {
                        throw new ou0("syntax error");
                    }
                    strT2 = qu0Var.t();
                }
            } else if ("fileName".equals(strI)) {
                if (qu0Var.A() == 8) {
                    strT3 = null;
                } else {
                    if (qu0Var.A() != 4) {
                        throw new ou0("syntax error");
                    }
                    strT3 = qu0Var.t();
                }
            } else if ("lineNumber".equals(strI)) {
                if (qu0Var.A() == 8) {
                    iL = 0;
                } else {
                    if (qu0Var.A() != 2) {
                        throw new ou0("syntax error");
                    }
                    iL = qu0Var.l();
                }
            } else if ("nativeMethod".equals(strI)) {
                if (qu0Var.A() != 8 && qu0Var.A() != 6 && qu0Var.A() != 7) {
                    throw new ou0("syntax error");
                }
                qu0Var.o(16);
            } else if (strI == ju0.c) {
                if (qu0Var.A() == 4) {
                    String strT4 = qu0Var.t();
                    if (!strT4.equals("java.lang.StackTraceElement")) {
                        throw new ou0("syntax error : " + strT4);
                    }
                } else if (qu0Var.A() != 8) {
                    throw new ou0("syntax error");
                }
            } else if ("moduleName".equals(strI)) {
                if (qu0Var.A() != 8) {
                    if (qu0Var.A() != 4) {
                        throw new ou0("syntax error");
                    }
                    qu0Var.t();
                }
            } else if ("moduleVersion".equals(strI)) {
                if (qu0Var.A() != 8) {
                    if (qu0Var.A() != 4) {
                        throw new ou0("syntax error");
                    }
                    qu0Var.t();
                }
            } else {
                if (!"classLoaderName".equals(strI)) {
                    throw new ou0("syntax error : " + strI);
                }
                if (qu0Var.A() != 8) {
                    if (qu0Var.A() != 4) {
                        throw new ou0("syntax error");
                    }
                    qu0Var.t();
                }
            }
            if (qu0Var.A() == 13) {
                qu0Var.o(16);
                break;
            }
        }
        return new StackTraceElement(strT, strT2, strT3, iL);
    }

    @Override // defpackage.vf1
    public int c() {
        return 12;
    }
}
