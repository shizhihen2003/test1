package defpackage;

import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class vh1 {

    public static final class a extends u01 implements Function1 {
        public final /* synthetic */ Function1 a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ wx c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1 function1, Object obj, wx wxVar) {
            super(1);
            this.a = function1;
            this.b = obj;
            this.c = wxVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return pi2.a;
        }

        public final void invoke(Throwable th) {
            vh1.b(this.a, this.b, this.c);
        }
    }

    public static final Function1 a(Function1 function1, Object obj, wx wxVar) {
        return new a(function1, obj, wxVar);
    }

    public static final void b(Function1 function1, Object obj, wx wxVar) {
        ji2 ji2VarC = c(function1, obj, null);
        if (ji2VarC != null) {
            cy.a(wxVar, ji2VarC);
        }
    }

    public static final ji2 c(Function1 function1, Object obj, ji2 ji2Var) {
        try {
            function1.invoke(obj);
        } catch (Throwable th) {
            if (ji2Var == null || ji2Var.getCause() == th) {
                return new ji2("Exception in undelivered element handler for " + obj, th);
            }
            ea0.a(ji2Var, th);
        }
        return ji2Var;
    }

    public static /* synthetic */ ji2 d(Function1 function1, Object obj, ji2 ji2Var, int i, Object obj2) {
        if ((i & 2) != 0) {
            ji2Var = null;
        }
        return c(function1, obj, ji2Var);
    }
}
