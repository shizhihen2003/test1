package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import cn.leancloud.LCObject;
import cn.leancloud.LCUser;
import cn.leancloud.im.v2.LCIMMessage;
import cn.leancloud.im.v2.messages.LCIMTextMessage;
import com.cofbro.qian.R;
import com.cofbro.qian.databinding.ItemChatCookieSignCardMyselfBinding;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class ox extends o10 {
    public final ItemChatCookieSignCardMyselfBinding b;

    public static final class a extends u01 implements Function1 {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Resources.NotFoundException {
            invoke((LCObject) obj);
            return pi2.a;
        }

        public final void invoke(LCObject lCObject) throws Resources.NotFoundException {
            String strValueOf = String.valueOf(lCObject != null ? lCObject.get(n72.a("MppihPY=\n", "U/0Q4ZPshug=\n")) : null);
            String string = ox.this.e().getResources().getString(R.string.cookie_sign_wait_dialog_self_content);
            rt0.e(string, n72.a("i/zd+uAFGYOLsYeHul4=\n", "7JmpqZR3cO0=\n"));
            String string2 = strValueOf.length() == 0 ? ox.this.e().getResources().getString(R.string.cookie_sign_wait_dialog_self_title_not_response) : rt0.a(strValueOf, n72.a("NKnCU3I=\n", "Vc6wNhez0rY=\n")) ? ox.this.e().getResources().getString(R.string.cookie_sign_wait_dialog_self_title_agree) : ox.this.e().getResources().getString(R.string.cookie_sign_wait_dialog_self_title_refuse);
            rt0.c(string2);
            ox.this.o(string2, string);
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
            rt0.f(list, n72.a("IzA=\n", "SkRmpMZrnRE=\n"));
            this.a.invoke(vt.D(list, 0));
        }
    }

    public static final class c extends u01 implements Function1 {
        public static final c a = new c();

        public c() {
            super(1);
        }

        public final void a(String str) {
            rt0.f(str, n72.a("pQ8=\n", "zHseBIog/V4=\n"));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return pi2.a;
        }
    }

    public static final class d extends u01 implements Function1 {
        public final /* synthetic */ ao2 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ao2 ao2Var) {
            super(1);
            this.a = ao2Var;
        }

        public final void a(View view) {
            rt0.f(view, n72.a("DFs=\n", "ZS+wo5OpARs=\n"));
            this.a.dismiss();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return pi2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox(ItemChatCookieSignCardMyselfBinding itemChatCookieSignCardMyselfBinding) {
        super(itemChatCookieSignCardMyselfBinding);
        rt0.f(itemChatCookieSignCardMyselfBinding, n72.a("xrHWv0UE0g==\n", "pNi42yxqtb8=\n"));
        this.b = itemChatCookieSignCardMyselfBinding;
    }

    public static final void k(ox oxVar, LCIMTextMessage lCIMTextMessage, String str, View view) {
        rt0.f(oxVar, n72.a("Txeqc4gi\n", "O3/DAKwSac8=\n"));
        rt0.f(str, n72.a("8ZgX2TGvAw==\n", "1ft4tlrGZlw=\n"));
        oxVar.l(lCIMTextMessage, str);
    }

    @Override // defpackage.o10
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public void c(int i, LCIMMessage lCIMMessage) {
        Map<String, Object> attrs;
        boolean z = lCIMMessage instanceof LCIMTextMessage;
        Object orDefault = null;
        LCIMTextMessage lCIMTextMessage = z ? (LCIMTextMessage) lCIMMessage : null;
        this.b.tvCookieCardContent.setText(lCIMTextMessage != null ? lCIMTextMessage.getText() : null);
        this.b.tvTime.setText(d(lCIMMessage != null ? lCIMMessage.getTimestamp() : 0L));
        di2 di2Var = di2.a;
        String str = (String) hh.a.d().get(n72.a("H200\n", "agRQ5qCLqxg=\n"));
        if (str == null) {
            str = "";
        }
        g(this.b.avatar, di2Var.i(str));
        final LCIMTextMessage lCIMTextMessage2 = z ? (LCIMTextMessage) lCIMMessage : null;
        if (lCIMTextMessage2 != null && (attrs = lCIMTextMessage2.getAttrs()) != null) {
            orDefault = attrs.getOrDefault(n72.a("0DrDdYy3\n", "s1WsHuXST4M=\n"), "");
        }
        final String strValueOf = String.valueOf(orDefault);
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: nx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ox.k(this.a, lCIMTextMessage2, strValueOf, view);
            }
        });
    }

    public final void l(LCIMTextMessage lCIMTextMessage, String str) {
        if (m(lCIMTextMessage)) {
            n(str, new a());
        } else {
            af2.g(n72.a("Cho9I8R/vi1dfyNDq2TE5A==\n", "75ecxE34W5o=\n"));
        }
    }

    public final boolean m(LCIMTextMessage lCIMTextMessage) {
        return System.currentTimeMillis() - (lCIMTextMessage != null ? lCIMTextMessage.getTimestamp() : 0L) <= 86400000;
    }

    public final void n(String str, Function1 function1) {
        StringBuilder sb = new StringBuilder();
        gn0 gn0Var = gn0.a;
        LCUser lCUserH = gn0Var.h();
        sb.append(lCUserH != null ? lCUserH.getObjectId() : null);
        sb.append(str);
        gn0Var.g(sb.toString(), new b(function1), c.a);
    }

    public final void o(String str, String str2) {
        ao2 ao2Var = new ao2(e());
        ao2Var.show();
        ao2Var.o(str);
        ao2Var.k(str2);
        ConstraintLayout constraintLayoutH = ao2Var.h();
        if (constraintLayoutH != null) {
            constraintLayoutH.setVisibility(8);
        }
        TextView textViewI = ao2Var.i();
        if (textViewI != null) {
            textViewI.setVisibility(0);
        }
        ao2Var.n(new d(ao2Var));
    }
}
