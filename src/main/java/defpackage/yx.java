package defpackage;

import defpackage.ix;
import defpackage.wx;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public abstract class yx extends r implements ix {
    public static final a Key = new a(null);

    public static final class a extends s {

        /* renamed from: yx$a$a, reason: collision with other inner class name */
        public static final class C0120a extends u01 implements Function1 {
            public static final C0120a a = new C0120a();

            public C0120a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final yx invoke(wx.b bVar) {
                if (bVar instanceof yx) {
                    return (yx) bVar;
                }
                return null;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
            super(ix.k, C0120a.a);
        }
    }

    public yx() {
        super(ix.k);
    }

    public abstract void dispatch(wx wxVar, Runnable runnable);

    public void dispatchYield(wx wxVar, Runnable runnable) {
        dispatch(wxVar, runnable);
    }

    @Override // defpackage.r, wx.b, defpackage.wx
    public <E extends wx.b> E get(wx.c cVar) {
        return (E) ix.a.a(this, cVar);
    }

    @Override // defpackage.ix
    public final <T> fx interceptContinuation(fx fxVar) {
        return new l40(this, fxVar);
    }

    public boolean isDispatchNeeded(wx wxVar) {
        return true;
    }

    public yx limitedParallelism(int i) {
        v11.a(i);
        return new u11(this, i);
    }

    @Override // defpackage.r, defpackage.wx
    public wx minusKey(wx.c cVar) {
        return ix.a.b(this, cVar);
    }

    public final yx plus(yx yxVar) {
        return yxVar;
    }

    @Override // defpackage.ix
    public final void releaseInterceptedContinuation(fx fxVar) {
        ((l40) fxVar).q();
    }

    public String toString() {
        return yz.a(this) + '@' + yz.b(this);
    }
}
