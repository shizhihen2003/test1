package defpackage;

import cn.leancloud.command.BlacklistCommandPacket;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public abstract class r12 {

    public static final class a implements n12 {
        public final /* synthetic */ Function2 a;

        public a(Function2 function2) {
            this.a = function2;
        }

        @Override // defpackage.n12
        public Iterator iterator() {
            return r12.a(this.a);
        }
    }

    public static final Iterator a(Function2 function2) {
        rt0.f(function2, BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
        o12 o12Var = new o12();
        o12Var.e(tt0.a(function2, o12Var, o12Var));
        return o12Var;
    }

    public static n12 b(Function2 function2) {
        rt0.f(function2, BlacklistCommandPacket.BlacklistCommandOp.BLOCK);
        return new a(function2);
    }
}
