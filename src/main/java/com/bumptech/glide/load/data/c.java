package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.a;
import defpackage.mv1;
import defpackage.r8;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class c implements com.bumptech.glide.load.data.a {
    public final mv1 a;

    public static final class a implements a.InterfaceC0044a {
        public final r8 a;

        public a(r8 r8Var) {
            this.a = r8Var;
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0044a
        public Class a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0044a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.bumptech.glide.load.data.a b(InputStream inputStream) {
            return new c(inputStream, this.a);
        }
    }

    public c(InputStream inputStream, r8 r8Var) {
        mv1 mv1Var = new mv1(inputStream, r8Var);
        this.a = mv1Var;
        mv1Var.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.a
    public void b() {
        this.a.d();
    }

    public void c() {
        this.a.b();
    }

    @Override // com.bumptech.glide.load.data.a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InputStream a() {
        this.a.reset();
        return this.a;
    }
}
