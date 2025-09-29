package defpackage;

import android.content.Context;
import android.view.View;
import cn.leancloud.LCObject;
import cn.leancloud.LCUser;
import cn.leancloud.im.v2.LCIMConversation;
import cn.leancloud.im.v2.LCIMMessage;
import cn.leancloud.im.v2.messages.LCIMTextMessage;
import com.cofbro.qian.databinding.ItemChatCookieSignCardUserSendBinding;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class qx extends o10 {
    public final ItemChatCookieSignCardUserSendBinding b;
    public final ur c;
    public final String d;
    public int e;

    public static final class a extends u01 implements Function1 {
        public final /* synthetic */ String b;
        public final /* synthetic */ LCIMTextMessage c;
        public final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, LCIMTextMessage lCIMTextMessage, boolean z) {
            super(1);
            this.b = str;
            this.c = lCIMTextMessage;
            this.d = z;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LCObject) obj);
            return pi2.a;
        }

        public final void invoke(LCObject lCObject) {
            String strValueOf = String.valueOf(lCObject != null ? lCObject.get(n72.a("9B3AdRQ=\n", "lXqyEHEuL1w=\n")) : null);
            String objectId = lCObject != null ? lCObject.getObjectId() : null;
            if (objectId == null) {
                objectId = "";
            }
            if (strValueOf.length() != 0 && !rt0.a(strValueOf, n72.a("v5NPMCk=\n", "3vQ9VUziyzM=\n"))) {
                if (rt0.a(strValueOf, n72.a("LBOsFGoV\n", "XnbKYRlw9Ec=\n"))) {
                    af2.g(n72.a("cxCi4k+XyVoYS4mVH56zCSgq5r1+Ww==\n", "l60CB/glLuE=\n"));
                }
            } else {
                qx qxVar = qx.this;
                qxVar.w(qxVar.e(), this.b, qx.this.d, this.c.getTimestamp());
                if (rt0.a(strValueOf, n72.a("5OtBl60=\n", "hYwz8si7WZA=\n"))) {
                    af2.g(n72.a("B8pnpVcb02ZsklfMBi27NVzwI/pm1w==\n", "43fHQOCpNN0=\n"));
                } else {
                    qx.this.v(objectId, this.d);
                }
            }
        }
    }

    public static final class b extends u01 implements Function1 {
        public final /* synthetic */ Function1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1 function1) {
            super(1);
            this.a = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List) obj);
            return pi2.a;
        }

        public final void invoke(List list) {
            rt0.f(list, n72.a("w+g=\n", "qpxd+YN2tRI=\n"));
            this.a.invoke(vt.D(list, 0));
        }
    }

    public static final class c extends u01 implements Function1 {
        public static final c a = new c();

        public c() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("1LQ=\n", "vcC3N34Y4Vo=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class d extends u01 implements Function1 {
        public final /* synthetic */ LCIMTextMessage b;
        public final /* synthetic */ String c;
        public final /* synthetic */ ao2 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(LCIMTextMessage lCIMTextMessage, String str, ao2 ao2Var) {
            super(1);
            this.b = lCIMTextMessage;
            this.c = str;
            this.d = ao2Var;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("d6Q=\n", "HtC88ZRszSg=\n"));
            qx.this.n(this.b, this.c, true);
            this.d.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class e extends u01 implements Function1 {
        public final /* synthetic */ LCIMTextMessage b;
        public final /* synthetic */ String c;
        public final /* synthetic */ ao2 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(LCIMTextMessage lCIMTextMessage, String str, ao2 ao2Var) {
            super(1);
            this.b = lCIMTextMessage;
            this.c = str;
            this.d = ao2Var;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("13I=\n", "vgYg08pM2sc=\n"));
            qx.this.n(this.b, this.c, false);
            this.d.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    public static final class f extends u01 implements Function1 {
        public static final f a = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LCObject) obj);
            return pi2.a;
        }

        public final void invoke(LCObject lCObject) {
            rt0.f(lCObject, n72.a("bt8=\n", "B6sngwMIHFw=\n"));
            af2.g(n72.a("YDbKTHxful0VQ8w1hg==\n", "haZGqvjQXNU=\n"));
        }
    }

    public static final class g extends u01 implements Function1 {
        public static final g a = new g();

        public g() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("GCA=\n", "cVS73tTfJuU=\n"));
            af2.g(n72.a("cHl6rRowx98nAkPs\n", "lur3SaesIns=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class h extends u01 implements Function0 {
        public final /* synthetic */ Context a;
        public final /* synthetic */ qx b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ long e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context, qx qxVar, String str, String str2, long j) {
            super(0);
            this.a = context;
            this.b = qxVar;
            this.c = str;
            this.d = str2;
            this.e = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() throws IOException {
            m235invoke();
            return pi2.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m235invoke() throws IOException {
            t1 t1Var = t1.a;
            su0 su0VarE = t1Var.e(this.a, n72.a("P5nDQya74LY1kcI=\n", "XPasKE/ev8U=\n"));
            if (this.b.r(su0VarE, this.c)) {
                su0 su0VarA = t1Var.a(this.a, su0VarE, t1Var.d(this.c, this.d, this.e), n72.a("3DXxJhzhvk7WPfA=\n", "v1qeTXWE4T0=\n"));
                String strE = su0VarA != null ? su0VarA.e() : null;
                if (strE == null) {
                    strE = "";
                }
                t1Var.g(this.a, strE, n72.a("suX+c/djYYu47f8=\n", "0YqRGJ4GPvg=\n"));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx(ItemChatCookieSignCardUserSendBinding itemChatCookieSignCardUserSendBinding, ur urVar, String str) {
        super(itemChatCookieSignCardUserSendBinding);
        rt0.f(itemChatCookieSignCardUserSendBinding, n72.a("Z1yNuDCbhA==\n", "BTXj3Fn14z4=\n"));
        rt0.f(urVar, n72.a("c4nryS0biw==\n", "Eu2KuVl++fg=\n"));
        rt0.f(str, n72.a("6EGFZrP1\n", "iTfkEtKHu3w=\n"));
        this.b = itemChatCookieSignCardUserSendBinding;
        this.c = urVar;
        this.d = str;
    }

    public static final void p(qx qxVar, LCIMTextMessage lCIMTextMessage, String str, View view) {
        rt0.f(qxVar, n72.a("0sM4+3Qt\n", "pqtRiFAdbBg=\n"));
        rt0.f(str, n72.a("VKeFbWjoKA==\n", "cMTqAgOBTYU=\n"));
        qxVar.t(lCIMTextMessage, str);
    }

    private final boolean q(LCIMTextMessage lCIMTextMessage) {
        return System.currentTimeMillis() - (lCIMTextMessage != null ? lCIMTextMessage.getTimestamp() : 0L) <= 86400000;
    }

    private final void s(String str, Function1 function1) {
        gn0.a.g(u() + str, new b(function1), c.a);
    }

    public final void n(LCIMTextMessage lCIMTextMessage, String str, boolean z) {
        if (lCIMTextMessage == null) {
            return;
        }
        if (q(lCIMTextMessage)) {
            s(str, new a(str, lCIMTextMessage, z));
        } else {
            af2.g(n72.a("Gv8zirQ8UYJfoxnq/DUG50HDdvGG/A==\n", "/kSQbRmCtA8=\n"));
        }
    }

    @Override // defpackage.o10
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void c(int i, LCIMMessage lCIMMessage) {
        Map<String, Object> attrs;
        this.e = i;
        boolean z = lCIMMessage instanceof LCIMTextMessage;
        Object orDefault = null;
        LCIMTextMessage lCIMTextMessage = z ? (LCIMTextMessage) lCIMMessage : null;
        this.b.tvCookieCardContent.setText(lCIMTextMessage != null ? lCIMTextMessage.getText() : null);
        this.b.tvTime.setText(d(lCIMMessage != null ? lCIMMessage.getTimestamp() : 0L));
        g(this.b.avatar, this.d);
        final LCIMTextMessage lCIMTextMessage2 = z ? (LCIMTextMessage) lCIMMessage : null;
        if (lCIMTextMessage2 != null && (attrs = lCIMTextMessage2.getAttrs()) != null) {
            orDefault = attrs.getOrDefault(n72.a("ci5J6IM9\n", "EUEmg+pYn5I=\n"), "");
        }
        final String strValueOf = String.valueOf(orDefault);
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: px
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                qx.p(this.a, lCIMTextMessage2, strValueOf, view);
            }
        });
    }

    public final boolean r(su0 su0Var, String str) {
        ku0 ku0VarA = su0Var.A(n72.a("1nn5pZM=\n", "owqc1+BL5Ug=\n"));
        if (ku0VarA == null) {
            return true;
        }
        for (Object obj : ku0VarA) {
            su0 su0Var2 = obj instanceof su0 ? (su0) obj : null;
            if (rt0.a(su0Var2 != null ? bb0.g(su0Var2, n72.a("ifJY47eb/g==\n", "6p03iN7+jbM=\n"), null, 2, null) : null, str)) {
                return false;
            }
        }
        return true;
    }

    public final void t(LCIMTextMessage lCIMTextMessage, String str) {
        ao2 ao2Var = new ao2(e());
        ao2Var.m(new d(lCIMTextMessage, str, ao2Var));
        ao2Var.l(new e(lCIMTextMessage, str, ao2Var));
        ao2Var.show();
    }

    public final String u() {
        List<String> members;
        LCUser lCUserH = gn0.a.h();
        String objectId = lCUserH != null ? lCUserH.getObjectId() : null;
        LCIMConversation lCIMConversationC = this.c.c();
        String str = "";
        if (lCIMConversationC != null && (members = lCIMConversationC.getMembers()) != null) {
            for (String str2 : members) {
                if (!rt0.a(str2, objectId)) {
                    rt0.c(str2);
                    str = str2;
                }
            }
        }
        return str;
    }

    public final void v(String str, boolean z) {
        gn0.a.x(str, z, f.a, g.a);
    }

    public final void w(Context context, String str, String str2, long j) {
        ae2.b(false, false, null, null, 0, new h(context, this, str, str2, j), 31, null);
    }
}
