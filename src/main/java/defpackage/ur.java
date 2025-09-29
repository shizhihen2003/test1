package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import cn.leancloud.LCUser;
import cn.leancloud.im.v2.LCIMConversation;
import cn.leancloud.im.v2.LCIMMessage;
import cn.leancloud.im.v2.messages.LCIMTextMessage;
import com.cofbro.qian.databinding.ItemChatCookieSignCardMyselfBinding;
import com.cofbro.qian.databinding.ItemChatCookieSignCardUserSendBinding;
import com.cofbro.qian.databinding.ItemChatNormalFriendBinding;
import com.cofbro.qian.databinding.ItemChatNormalMyselfBinding;
import com.cofbro.qian.databinding.ItemHomeworkCardSelfSendBinding;
import com.cofbro.qian.databinding.ItemHomeworkCardUserSendBinding;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class ur extends RecyclerView.h {
    public final LCIMConversation a;
    public final String b;
    public Function2 c;
    public ArrayList d;

    public ur(LCIMConversation lCIMConversation, String str) {
        rt0.f(str, n72.a("Qugfq8Lx\n", "I55+36ODtgw=\n"));
        this.a = lCIMConversation;
        this.b = str;
        this.d = new ArrayList();
    }

    public final List b() {
        return this.d;
    }

    public final LCIMConversation c() {
        return this.a;
    }

    public final Function2 d() {
        return this.c;
    }

    public final void e(List list, int i) {
        rt0.f(list, n72.a("q5gR4g==\n", "z/llg5aCNW8=\n"));
        this.d.addAll(i, list);
        notifyItemRangeInserted(0, list.size());
    }

    public final void f(List list) {
        rt0.f(list, n72.a("GrvdFg==\n", "ftqpd8ZKIZc=\n"));
        e(list, 0);
    }

    public final void g(LCIMMessage lCIMMessage) {
        if (lCIMMessage != null) {
            this.d.add(lCIMMessage);
            notifyItemInserted(this.d.size() - 1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int i) {
        Map<String, Object> attrs;
        Map<String, Object> attrs2;
        LCUser lCUserH = gn0.a.h();
        Object obj = null;
        String objectId = lCUserH != null ? lCUserH.getObjectId() : null;
        if (objectId == null) {
            objectId = "";
        }
        Object obj2 = this.d.get(i);
        LCIMTextMessage lCIMTextMessage = obj2 instanceof LCIMTextMessage ? (LCIMTextMessage) obj2 : null;
        String from = ((LCIMMessage) this.d.get(i)).getFrom();
        if (lCIMTextMessage != null && (attrs2 = lCIMTextMessage.getAttrs()) != null) {
            obj = attrs2.get(n72.a("3+IpvA==\n", "q5tZ2YXp9gw=\n"));
        }
        if (lCIMTextMessage != null && (attrs = lCIMTextMessage.getAttrs()) != null) {
            attrs.get(n72.a("OiJ1\n", "TUoallgZYgM=\n"));
        }
        return rt0.a(obj, 2) ? rt0.a(objectId, from) ? 104 : 105 : rt0.a(obj, 1) ? rt0.a(objectId, from) ? 102 : 103 : rt0.a(objectId, from) ? 101 : 100;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(o10 o10Var, int i) {
        rt0.f(o10Var, n72.a("EZ6GQZ94\n", "efHqJfoKKqo=\n"));
        o10Var.c(i, vt.D(this.d, i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public o10 onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("cCyavIlT\n", "AE3o2ecnwOw=\n"));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        switch (i) {
            case 100:
                ItemChatNormalFriendBinding itemChatNormalFriendBindingInflate = ItemChatNormalFriendBinding.inflate(layoutInflaterFrom, viewGroup, false);
                rt0.e(itemChatNormalFriendBindingInflate, n72.a("do97Aya1BFMxzzNG\n", "H+Edb0fBYXs=\n"));
                return new te1(itemChatNormalFriendBindingInflate, this.b);
            case 101:
                ItemChatNormalMyselfBinding itemChatNormalMyselfBindingInflate = ItemChatNormalMyselfBinding.inflate(layoutInflaterFrom, viewGroup, false);
                rt0.e(itemChatNormalMyselfBindingInflate, n72.a("3oH2BiC9U5GZwb5D\n", "t++QakHJNrk=\n"));
                return new se1(itemChatNormalMyselfBindingInflate);
            case 102:
                ItemChatCookieSignCardMyselfBinding itemChatCookieSignCardMyselfBindingInflate = ItemChatCookieSignCardMyselfBinding.inflate(layoutInflaterFrom, viewGroup, false);
                rt0.e(itemChatCookieSignCardMyselfBindingInflate, n72.a("A8O+3YbVV45Eg/aY\n", "aq3YseehMqY=\n"));
                return new ox(itemChatCookieSignCardMyselfBindingInflate);
            case 103:
                ItemChatCookieSignCardUserSendBinding itemChatCookieSignCardUserSendBindingInflate = ItemChatCookieSignCardUserSendBinding.inflate(layoutInflaterFrom, viewGroup, false);
                rt0.e(itemChatCookieSignCardUserSendBindingInflate, n72.a("jd+nP4dw303Kn+96\n", "5LHBU+YEumU=\n"));
                return new qx(itemChatCookieSignCardUserSendBindingInflate, this, this.b);
            case 104:
                ItemHomeworkCardSelfSendBinding itemHomeworkCardSelfSendBindingInflate = ItemHomeworkCardSelfSendBinding.inflate(layoutInflaterFrom, viewGroup, false);
                rt0.e(itemHomeworkCardSelfSendBindingInflate, n72.a("RRLowPdztAUCUqCF\n", "LHyOrJYH0S0=\n"));
                return new am0(itemHomeworkCardSelfSendBindingInflate);
            case 105:
                ItemHomeworkCardUserSendBinding itemHomeworkCardUserSendBindingInflate = ItemHomeworkCardUserSendBinding.inflate(layoutInflaterFrom, viewGroup, false);
                rt0.e(itemHomeworkCardUserSendBindingInflate, n72.a("fUEShDIbPUg6AVrB\n", "FC906FNvWGA=\n"));
                return new cm0(itemHomeworkCardUserSendBindingInflate, this, this.b);
            default:
                ItemChatNormalMyselfBinding itemChatNormalMyselfBindingInflate2 = ItemChatNormalMyselfBinding.inflate(layoutInflaterFrom, viewGroup, false);
                rt0.e(itemChatNormalMyselfBindingInflate2, n72.a("fdaGRRHsqCs6ls4A\n", "FLjgKXCYzQM=\n"));
                return new o10(itemChatNormalMyselfBindingInflate2);
        }
    }

    public final void j(List list) {
        rt0.f(list, n72.a("0weTEg==\n", "t2bnc+Pa+BU=\n"));
        this.d.addAll(list);
        notifyDataSetChanged();
    }

    public final void k(Function2 function2) {
        rt0.f(function2, n72.a("PqejW5cj8Ug=\n", "Us7QL/JNlDo=\n"));
        this.c = function2;
    }
}
