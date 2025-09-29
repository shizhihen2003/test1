package defpackage;

import defpackage.wx;
import java.io.Closeable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public abstract class ia0 extends yx implements Closeable {
    public static final a a = new a(null);

    public static final class a extends s {

        /* renamed from: ia0$a$a, reason: collision with other inner class name */
        public static final class C0103a extends u01 implements Function1 {
            public static final C0103a a = new C0103a();

            public C0103a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ia0 invoke(wx.b bVar) {
                if (bVar instanceof ia0) {
                    return (ia0) bVar;
                }
                return null;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
            super(yx.Key, C0103a.a);
        }
    }
}
