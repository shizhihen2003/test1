package defpackage;

import android.view.View;
import cn.leancloud.im.v2.LCIMMessage;
import cn.leancloud.im.v2.messages.LCIMTextMessage;
import com.cofbro.qian.databinding.ItemHomeworkCardUserSendBinding;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class cm0 extends o10 {
    public final ItemHomeworkCardUserSendBinding b;
    public final ur c;
    public final String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm0(ItemHomeworkCardUserSendBinding itemHomeworkCardUserSendBinding, ur urVar, String str) {
        super(itemHomeworkCardUserSendBinding);
        rt0.f(itemHomeworkCardUserSendBinding, n72.a("nosaY13Jaw==\n", "/OJ0BzSnDFk=\n"));
        rt0.f(urVar, n72.a("KRea0H/j8A==\n", "SHP7oAuGghA=\n"));
        rt0.f(str, n72.a("zZFGBxi4\n", "rOcnc3nKOIo=\n"));
        this.b = itemHomeworkCardUserSendBinding;
        this.c = urVar;
        this.d = str;
    }

    public static final void j(cm0 cm0Var, String str, String str2, View view) {
        rt0.f(cm0Var, n72.a("3i298hS0\n", "qkXUgTCEQyk=\n"));
        rt0.f(str, n72.a("Q3DI1kGQJFg=\n", "ZxOnuDX1Siw=\n"));
        rt0.f(str2, n72.a("frQURcYaCho/\n", "WtJ9KaN0a3c=\n"));
        Function2 function2D = cm0Var.c.d();
        if (function2D != null) {
            function2D.invoke(str, str2);
        }
    }

    @Override // defpackage.o10
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void c(int i, LCIMMessage lCIMMessage) {
        final String strG;
        Map<String, Object> attrs;
        String content;
        su0 su0VarI;
        Object obj = null;
        if (lCIMMessage == null || (content = lCIMMessage.getContent()) == null || (su0VarI = bb0.i(content)) == null || (strG = bb0.g(su0VarI, n72.a("1rpU/49nJg==\n", "idY3i+ofUso=\n"), null, 2, null)) == null) {
            strG = "";
        }
        LCIMTextMessage lCIMTextMessage = lCIMMessage instanceof LCIMTextMessage ? (LCIMTextMessage) lCIMMessage : null;
        if (lCIMTextMessage != null && (attrs = lCIMTextMessage.getAttrs()) != null) {
            obj = attrs.get(n72.a("9LvvtyNkPhs=\n", "ktKD0k0FU34=\n"));
        }
        final String strValueOf = String.valueOf(obj);
        g(this.b.avatar, this.d);
        this.b.tvTime.setText(d(lCIMMessage != null ? lCIMMessage.getTimestamp() : 0L));
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: bm0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cm0.j(this.a, strG, strValueOf, view);
            }
        });
    }
}
