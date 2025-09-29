package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class pu {
    public final Object a;
    public final jo b;
    public final Function1 c;
    public final Object d;
    public final Throwable e;

    public pu(Object obj, jo joVar, Function1 function1, Object obj2, Throwable th) {
        this.a = obj;
        this.b = joVar;
        this.c = function1;
        this.d = obj2;
        this.e = th;
    }

    public static /* synthetic */ pu b(pu puVar, Object obj, jo joVar, Function1 function1, Object obj2, Throwable th, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = puVar.a;
        }
        if ((i & 2) != 0) {
            joVar = puVar.b;
        }
        jo joVar2 = joVar;
        if ((i & 4) != 0) {
            function1 = puVar.c;
        }
        Function1 function12 = function1;
        if ((i & 8) != 0) {
            obj2 = puVar.d;
        }
        Object obj4 = obj2;
        if ((i & 16) != 0) {
            th = puVar.e;
        }
        return puVar.a(obj, joVar2, function12, obj4, th);
    }

    public final pu a(Object obj, jo joVar, Function1 function1, Object obj2, Throwable th) {
        return new pu(obj, joVar, function1, obj2, th);
    }

    public final boolean c() {
        return this.e != null;
    }

    public final void d(no noVar, Throwable th) {
        jo joVar = this.b;
        if (joVar != null) {
            noVar.l(joVar, th);
        }
        Function1 function1 = this.c;
        if (function1 != null) {
            noVar.o(function1, th);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pu)) {
            return false;
        }
        pu puVar = (pu) obj;
        return rt0.a(this.a, puVar.a) && rt0.a(this.b, puVar.b) && rt0.a(this.c, puVar.c) && rt0.a(this.d, puVar.d) && rt0.a(this.e, puVar.e);
    }

    public int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        jo joVar = this.b;
        int iHashCode2 = (iHashCode + (joVar == null ? 0 : joVar.hashCode())) * 31;
        Function1 function1 = this.c;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ pu(Object obj, jo joVar, Function1 function1, Object obj2, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i & 2) != 0 ? null : joVar, (i & 4) != 0 ? null : function1, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }
}
