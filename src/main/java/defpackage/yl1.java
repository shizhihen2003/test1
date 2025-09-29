package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class yl1 extends fl1 {
    public static final String s = "yl1";
    public u2 n;
    public u2 p;
    public u2 q;
    public u2 r;

    public class a implements q2 {
        public a() {
        }

        @Override // defpackage.q2
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Uri uri) {
            if (uri == null) {
                yl1.this.o0();
                return;
            }
            LocalMedia localMediaQ = yl1.this.q(uri.toString());
            localMediaQ.o0(k02.f() ? localMediaQ.v() : localMediaQ.x());
            if (yl1.this.C(localMediaQ, false) == 0) {
                yl1.this.P();
            } else {
                yl1.this.o0();
            }
        }
    }

    public class b implements pk1 {
        public final /* synthetic */ String[] a;

        public b(String[] strArr) {
            this.a = strArr;
        }

        @Override // defpackage.pk1
        public void a() {
            yl1.this.l1();
        }

        @Override // defpackage.pk1
        public void b() {
            yl1.this.X(this.a);
        }
    }

    public class c extends r2 {
        public c() {
        }

        @Override // defpackage.r2
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, String str) {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType(str);
            return intent;
        }

        @Override // defpackage.r2
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public List c(int i, Intent intent) {
            ArrayList arrayList = new ArrayList();
            if (intent == null) {
                return arrayList;
            }
            if (intent.getClipData() != null) {
                ClipData clipData = intent.getClipData();
                int itemCount = clipData.getItemCount();
                for (int i2 = 0; i2 < itemCount; i2++) {
                    arrayList.add(clipData.getItemAt(i2).getUri());
                }
            } else if (intent.getData() != null) {
                arrayList.add(intent.getData());
            }
            return arrayList;
        }
    }

    public class d implements q2 {
        public d() {
        }

        @Override // defpackage.q2
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            if (list == null || list.size() == 0) {
                yl1.this.o0();
                return;
            }
            for (int i = 0; i < list.size(); i++) {
                LocalMedia localMediaQ = yl1.this.q(((Uri) list.get(i)).toString());
                localMediaQ.o0(k02.f() ? localMediaQ.v() : localMediaQ.x());
                yl1.this.d.c(localMediaQ);
            }
            yl1.this.P();
        }
    }

    public class e extends r2 {
        public e() {
        }

        @Override // defpackage.r2
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, String str) {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType(str);
            return intent;
        }

        @Override // defpackage.r2
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Uri c(int i, Intent intent) {
            if (intent == null) {
                return null;
            }
            return intent.getData();
        }
    }

    public class f implements q2 {
        public f() {
        }

        @Override // defpackage.q2
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Uri uri) {
            if (uri == null) {
                yl1.this.o0();
                return;
            }
            LocalMedia localMediaQ = yl1.this.q(uri.toString());
            localMediaQ.o0(k02.f() ? localMediaQ.v() : localMediaQ.x());
            if (yl1.this.C(localMediaQ, false) == 0) {
                yl1.this.P();
            } else {
                yl1.this.o0();
            }
        }
    }

    public class g extends r2 {
        public g() {
        }

        @Override // defpackage.r2
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, String str) {
            Intent intent = TextUtils.equals("video/*", str) ? new Intent("android.intent.action.PICK", MediaStore.Video.Media.EXTERNAL_CONTENT_URI) : TextUtils.equals("audio/*", str) ? new Intent("android.intent.action.PICK", MediaStore.Audio.Media.EXTERNAL_CONTENT_URI) : new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            return intent;
        }

        @Override // defpackage.r2
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public List c(int i, Intent intent) {
            ArrayList arrayList = new ArrayList();
            if (intent == null) {
                return arrayList;
            }
            if (intent.getClipData() != null) {
                ClipData clipData = intent.getClipData();
                int itemCount = clipData.getItemCount();
                for (int i2 = 0; i2 < itemCount; i2++) {
                    arrayList.add(clipData.getItemAt(i2).getUri());
                }
            } else if (intent.getData() != null) {
                arrayList.add(intent.getData());
            }
            return arrayList;
        }
    }

    public class h implements q2 {
        public h() {
        }

        @Override // defpackage.q2
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            if (list == null || list.size() == 0) {
                yl1.this.o0();
                return;
            }
            for (int i = 0; i < list.size(); i++) {
                LocalMedia localMediaQ = yl1.this.q(((Uri) list.get(i)).toString());
                localMediaQ.o0(k02.f() ? localMediaQ.v() : localMediaQ.x());
                yl1.this.d.c(localMediaQ);
            }
            yl1.this.P();
        }
    }

    public class i extends r2 {
        public i() {
        }

        @Override // defpackage.r2
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, String str) {
            return TextUtils.equals("video/*", str) ? new Intent("android.intent.action.PICK", MediaStore.Video.Media.EXTERNAL_CONTENT_URI) : TextUtils.equals("audio/*", str) ? new Intent("android.intent.action.PICK", MediaStore.Audio.Media.EXTERNAL_CONTENT_URI) : new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        }

        @Override // defpackage.r2
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Uri c(int i, Intent intent) {
            if (intent == null) {
                return null;
            }
            return intent.getData();
        }
    }

    public static yl1 k1() {
        return new yl1();
    }

    @Override // defpackage.fl1
    public int V() {
        return R$layout.ps_empty;
    }

    @Override // defpackage.fl1
    public void Y(String[] strArr) {
        r0(false, null);
        this.d.getClass();
        if (mk1.g(this.d.a, getContext())) {
            l1();
        } else {
            ze2.c(getContext(), getString(R$string.ps_jurisdiction));
            o0();
        }
        ok1.a = new String[0];
    }

    public final void e1() {
        this.r = registerForActivityResult(new i(), new a());
    }

    public final void f1() {
        this.q = registerForActivityResult(new g(), new h());
    }

    public final void g1() {
        this.n = registerForActivityResult(new c(), new d());
    }

    public final void h1() {
        this.p = registerForActivityResult(new e(), new f());
    }

    public final void i1() {
        h12 h12Var = this.d;
        if (h12Var.j == 1) {
            if (h12Var.a == f12.a()) {
                h1();
                return;
            } else {
                e1();
                return;
            }
        }
        if (h12Var.a == f12.a()) {
            g1();
        } else {
            f1();
        }
    }

    public final String j1() {
        return this.d.a == f12.d() ? "video/*" : this.d.a == f12.b() ? "audio/*" : "image/*";
    }

    public final void l1() {
        r0(false, null);
        h12 h12Var = this.d;
        if (h12Var.j == 1) {
            if (h12Var.a == f12.a()) {
                this.p.a("image/*,video/*");
                return;
            } else {
                this.r.a(j1());
                return;
            }
        }
        if (h12Var.a == f12.a()) {
            this.n.a("image/*,video/*");
        } else {
            this.q.a(j1());
        }
    }

    @Override // defpackage.fl1, androidx.fragment.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == 0) {
            o0();
        }
    }

    @Override // defpackage.fl1, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        u2 u2Var = this.n;
        if (u2Var != null) {
            u2Var.c();
        }
        u2 u2Var2 = this.p;
        if (u2Var2 != null) {
            u2Var2.c();
        }
        u2 u2Var3 = this.q;
        if (u2Var3 != null) {
            u2Var3.c();
        }
        u2 u2Var4 = this.r;
        if (u2Var4 != null) {
            u2Var4.c();
        }
    }

    @Override // defpackage.fl1, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        i1();
        if (mk1.g(this.d.a, getContext())) {
            l1();
            return;
        }
        String[] strArrA = ok1.a(S(), this.d.a);
        r0(true, strArrA);
        this.d.getClass();
        mk1.b().m(this, strArrA, new b(strArrA));
    }
}
