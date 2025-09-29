package defpackage;

import java.lang.reflect.Type;
import springfox.documentation.spring.web.json.Json;

/* loaded from: classes.dex */
public class ga2 implements zf1 {
    public static final ga2 a = new ga2();

    @Override // defpackage.zf1
    public void a(ev0 ev0Var, Object obj, Object obj2, Type type, int i) {
        ev0Var.p().write(((Json) obj).value());
    }
}
