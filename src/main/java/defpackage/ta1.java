package defpackage;

import android.content.Intent;
import android.view.View;
import cn.leancloud.im.v2.LCIMConversation;
import com.cofbro.qian.databinding.ItemMessageListBinding;
import com.cofbro.qian.friend.chat.ChatActivity;

/* loaded from: classes.dex */
public final class ta1 extends o10 {
    public final ItemMessageListBinding b;
    public final ra1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta1(ItemMessageListBinding itemMessageListBinding, ra1 ra1Var) {
        super(itemMessageListBinding);
        rt0.f(itemMessageListBinding, n72.a("vtO38lsz/g==\n", "3LrZljJdmS4=\n"));
        rt0.f(ra1Var, n72.a("OSySHu9F5w==\n", "WEjzbpsgleE=\n"));
        this.b = itemMessageListBinding;
        this.c = ra1Var;
    }

    public static final void j(ta1 ta1Var, int i, su0 su0Var, String str, String str2, LCIMConversation lCIMConversation, View view) {
        rt0.f(ta1Var, n72.a("ec/4Sp0L\n", "DaeRObk7QnM=\n"));
        rt0.f(str, n72.a("w9IerA==\n", "56dswPSzi94=\n"));
        rt0.f(str2, n72.a("dq6D5gOAGgc3\n", "Utvwg3Hue2o=\n"));
        rt0.f(lCIMConversation, n72.a("/by9V4M=\n", "2d/SOfWv/oo=\n"));
        ta1Var.l(i, su0Var);
        ta1Var.m(str, str2, lCIMConversation, i);
    }

    @Override // defpackage.o10
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void c(final int i, final su0 su0Var) {
        String strG;
        su0 su0VarI;
        String strG2;
        String strG3;
        final String str = (su0Var == null || (strG3 = bb0.g(su0Var, n72.a("FalEusqx\n", "dN8lzqvDph8=\n"), null, 2, null)) == null) ? "" : strG3;
        g(this.b.ivAvatar, str);
        final String str2 = (su0Var == null || (strG2 = bb0.g(su0Var, n72.a("EinvW1NhOq0=\n", "Z1qKKT0AV8g=\n"), null, 2, null)) == null) ? "" : strG2;
        this.b.tvUsername.setText(str2);
        this.b.tvLastMessage.setText((su0Var == null || (strG = bb0.g(su0Var, n72.a("wPjSq+hHvQ==\n", "o5e8340pySY=\n"), null, 2, null)) == null || (su0VarI = bb0.i(strG)) == null) ? null : bb0.g(su0VarI, n72.a("8NAnKmAACA==\n", "r7xEXgV4fDg=\n"), null, 2, null));
        this.b.tvTime.setText(d(su0Var != null ? bb0.e(su0Var, n72.a("Jam3ZQ==\n", "UcDaABmj9QM=\n")) : 0L));
        k(su0Var != null ? bb0.c(su0Var, n72.a("ko4ZLq27xyiSjj8=\n", "5+BLS8zfhEc=\n")) : 0);
        Object obj = su0Var != null ? su0Var.get(n72.a("w3MBvg==\n", "oBxvyAUedzY=\n")) : null;
        rt0.d(obj, n72.a("UOQPh8yG6gFQ/hfLjoCrDF/iF8uYiqsBUf9OhZmJ509K6BOOzIblQVL0AoWPieQaWr8KhsKTuUFy\n0iqmr4rlGVvjEIqYjOQB\n", "PpFj6+zli28=\n"));
        final LCIMConversation lCIMConversation = (LCIMConversation) obj;
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: sa1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ta1.j(this.a, i, su0Var, str, str2, lCIMConversation, view);
            }
        });
    }

    public final void k(int i) {
        if (i <= 0) {
            this.b.tvUnreadMsgCount.setVisibility(8);
        } else {
            this.b.tvUnreadMsgCount.setText(String.valueOf(i));
            this.b.tvUnreadMsgCount.setVisibility(0);
        }
    }

    public final void l(int i, su0 su0Var) {
        if (su0Var != null) {
            su0Var.put(n72.a("vUsml6Cb3la9SwA=\n", "yCV08sH/nTk=\n"), 0);
        }
        this.c.notifyItemChanged(i);
    }

    public final void m(String str, String str2, LCIMConversation lCIMConversation, int i) {
        Intent intent = new Intent(this.b.getRoot().getContext(), (Class<?>) ChatActivity.class);
        intent.putExtra(n72.a("UwPuEWiF\n", "MnWPZQn3WJY=\n"), str);
        intent.putExtra(n72.a("oo7nYHqlaS0=\n", "1/2CEhTEBEg=\n"), str2);
        intent.putExtra(n72.a("E4zv\n", "Y+Oc0qDuYQg=\n"), i);
        hh.a.e().put(n72.a("TlZ1nQ==\n", "LTkb62/XjcQ=\n"), lCIMConversation);
        this.b.getRoot().getContext().startActivity(intent);
    }
}
