package androidx.camera.camera2;

import android.content.Context;
import androidx.camera.camera2.Camera2Config;
import defpackage.bs0;
import defpackage.fo;
import defpackage.gk;
import defpackage.kk;
import defpackage.nm;
import defpackage.oj2;
import defpackage.rn;
import defpackage.sm;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class Camera2Config {

    public static final class DefaultProvider implements fo.b {
        @Override // fo.b
        public fo getCameraXConfig() {
            return Camera2Config.c();
        }
    }

    public static fo c() {
        sm.a aVar = new sm.a() { // from class: dk
            @Override // sm.a
            public final sm a(Context context, qn qnVar, ln lnVar) {
                return new vi(context, qnVar, lnVar);
            }
        };
        nm.a aVar2 = new nm.a() { // from class: ek
            @Override // nm.a
            public final nm a(Context context, Object obj, Set set) {
                return Camera2Config.d(context, obj, set);
            }
        };
        return new fo.a().c(aVar).d(aVar2).g(new oj2.c() { // from class: fk
            @Override // oj2.c
            public final oj2 a(Context context) {
                return Camera2Config.e(context);
            }
        }).a();
    }

    public static /* synthetic */ nm d(Context context, Object obj, Set set) throws bs0 {
        try {
            return new gk(context, obj, set);
        } catch (rn e) {
            throw new bs0(e);
        }
    }

    public static /* synthetic */ oj2 e(Context context) {
        return new kk(context);
    }
}
