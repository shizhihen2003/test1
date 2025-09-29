package defpackage;

import android.content.Intent;
import android.view.View;
import cn.leancloud.LCObject;
import cn.leancloud.im.v2.LCIMConversation;
import com.cofbro.qian.databinding.ItemFriendListBinding;
import com.cofbro.qian.friend.chat.ChatActivity;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class xj2 extends o10 {
    public final ItemFriendListBinding b;
    public final vj2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj2(ItemFriendListBinding itemFriendListBinding, vj2 vj2Var) {
        super(itemFriendListBinding);
        rt0.f(itemFriendListBinding, n72.a("ox4hFpsaTQ==\n", "wXdPcvJ0Kj4=\n"));
        rt0.f(vj2Var, n72.a("r4xUSr5Rvw==\n", "zug1Oso0zQI=\n"));
        this.b = itemFriendListBinding;
        this.c = vj2Var;
    }

    public static final void l(xj2 xj2Var, LCObject lCObject, String str, String str2, int i, View view) {
        rt0.f(xj2Var, n72.a("iaFBs185\n", "/ckowHsJFkc=\n"));
        rt0.f(str, n72.a("A5Y/Ug==\n", "J+NNPpB/bik=\n"));
        rt0.f(str2, n72.a("QzPRFKQ=\n", "Z12wecEGW6c=\n"));
        LCIMConversation lCIMConversationJ = xj2Var.j(lCObject);
        if (lCIMConversationJ != null) {
            xj2Var.m(str, str2, lCIMConversationJ, i);
        }
    }

    private final void m(String str, String str2, LCIMConversation lCIMConversation, int i) {
        Intent intent = new Intent(this.b.getRoot().getContext(), (Class<?>) ChatActivity.class);
        intent.putExtra(n72.a("ovCO8wo7\n", "w4bvh2tJcCU=\n"), str);
        intent.putExtra(n72.a("XTIOcHN/4YU=\n", "KEFrAh0ejOA=\n"), str2);
        intent.putExtra(n72.a("r9JS\n", "370h+i4sMkw=\n"), i);
        hh.a.e().put(n72.a("GJKNDg==\n", "e/3jeCku1JU=\n"), lCIMConversation);
        this.b.getRoot().getContext().startActivity(intent);
    }

    @Override // defpackage.o10
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void c(int i, LCObject lCObject) {
        k(i, lCObject);
    }

    public final LCIMConversation j(LCObject lCObject) {
        List<String> members;
        String string = lCObject != null ? lCObject.getString(n72.a("CZY0\n", "fP9Q/rrUEWM=\n")) : null;
        List listB = this.c.b();
        if (listB != null) {
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                Object obj = ((su0) it.next()).get(n72.a("Li0JTg==\n", "TUJnOJ+G4KA=\n"));
                LCIMConversation lCIMConversation = obj instanceof LCIMConversation ? (LCIMConversation) obj : null;
                if (lCIMConversation != null && (members = lCIMConversation.getMembers()) != null) {
                    rt0.c(members);
                    Iterator<T> it2 = members.iterator();
                    while (it2.hasNext()) {
                        if (rt0.a((String) it2.next(), string)) {
                            return lCIMConversation;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void k(final int i, final LCObject lCObject) {
        String string = lCObject != null ? lCObject.getString(n72.a("13Sd\n", "ogbxx0zIeJQ=\n")) : null;
        final String str = string == null ? "" : string;
        String string2 = lCObject != null ? lCObject.getString(n72.a("DQPOqQ==\n", "Y2KjzL4SY9o=\n")) : null;
        final String str2 = string2 == null ? "" : string2;
        g(this.b.ivAvatar, str);
        this.b.tvUsername.setText(str2);
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: wj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xj2.l(this.a, lCObject, str, str2, i, view);
            }
        });
    }
}
