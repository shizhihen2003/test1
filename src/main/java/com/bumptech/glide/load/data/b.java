package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.a;
import defpackage.qn1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class b {
    public static final a.InterfaceC0044a b = new a();
    public final Map a = new HashMap();

    public class a implements a.InterfaceC0044a {
        @Override // com.bumptech.glide.load.data.a.InterfaceC0044a
        public Class a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0044a
        public com.bumptech.glide.load.data.a b(Object obj) {
            return new C0045b(obj);
        }
    }

    /* renamed from: com.bumptech.glide.load.data.b$b, reason: collision with other inner class name */
    public static final class C0045b implements com.bumptech.glide.load.data.a {
        public final Object a;

        public C0045b(Object obj) {
            this.a = obj;
        }

        @Override // com.bumptech.glide.load.data.a
        public Object a() {
            return this.a;
        }

        @Override // com.bumptech.glide.load.data.a
        public void b() {
        }
    }

    public synchronized com.bumptech.glide.load.data.a a(Object obj) {
        a.InterfaceC0044a interfaceC0044a;
        try {
            qn1.d(obj);
            interfaceC0044a = (a.InterfaceC0044a) this.a.get(obj.getClass());
            if (interfaceC0044a == null) {
                Iterator it = this.a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    a.InterfaceC0044a interfaceC0044a2 = (a.InterfaceC0044a) it.next();
                    if (interfaceC0044a2.a().isAssignableFrom(obj.getClass())) {
                        interfaceC0044a = interfaceC0044a2;
                        break;
                    }
                }
            }
            if (interfaceC0044a == null) {
                interfaceC0044a = b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return interfaceC0044a.b(obj);
    }

    public synchronized void b(a.InterfaceC0044a interfaceC0044a) {
        this.a.put(interfaceC0044a.a(), interfaceC0044a);
    }
}
