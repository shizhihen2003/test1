package defpackage;

import com.alibaba.idst.nui.FileUtil;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class tj1 {
    public Object a;
    public final tj1 b;
    public final Object c;
    public final int d;
    public Type e;
    public transient String f;

    public tj1(tj1 tj1Var, Object obj, Object obj2) {
        this.b = tj1Var;
        this.a = obj;
        this.c = obj2;
        this.d = tj1Var == null ? 0 : tj1Var.d + 1;
    }

    public String toString() {
        if (this.f == null) {
            if (this.b == null) {
                this.f = "$";
            } else if (this.c instanceof Integer) {
                this.f = this.b.toString() + "[" + this.c + "]";
            } else {
                this.f = this.b.toString() + FileUtil.FILE_EXTENSION_SEPARATOR + this.c;
            }
        }
        return this.f;
    }
}
