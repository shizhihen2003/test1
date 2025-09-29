package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class o90 implements zf1 {
    public static final o90 b = new o90();
    public final Member a;

    public o90() {
        this.a = null;
    }

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        Member member = this.a;
        if (member == null) {
            ev0Var.k.n((Enum) obj);
            return;
        }
        try {
            ev0Var.x(member instanceof Field ? ((Field) member).get(obj) : ((Method) member).invoke(obj, new Object[0]));
        } catch (Exception e) {
            throw new ou0("getEnumValue error", e);
        }
    }

    public o90(Member member) {
        this.a = member;
    }
}
