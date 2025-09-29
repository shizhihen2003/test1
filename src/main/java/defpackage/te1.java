package defpackage;

import android.widget.TextView;
import cn.leancloud.im.v2.LCIMMessage;
import com.cofbro.qian.databinding.ItemChatNormalFriendBinding;

/* loaded from: classes.dex */
public final class te1 extends o10 {
    public final ItemChatNormalFriendBinding b;
    public final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te1(ItemChatNormalFriendBinding itemChatNormalFriendBinding, String str) {
        super(itemChatNormalFriendBinding);
        rt0.f(itemChatNormalFriendBinding, n72.a("DXXTLQnehQ==\n", "bxy9SWCw4q8=\n"));
        rt0.f(str, n72.a("fo3UPrPr\n", "H/u1StKZAAc=\n"));
        this.b = itemChatNormalFriendBinding;
        this.c = str;
    }

    @Override // defpackage.o10
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void c(int i, LCIMMessage lCIMMessage) {
        String strG;
        String content;
        su0 su0VarI;
        TextView textView = this.b.tvMessage;
        if (lCIMMessage == null || (content = lCIMMessage.getContent()) == null || (su0VarI = bb0.i(content)) == null || (strG = bb0.g(su0VarI, n72.a("TTE31h+vZg==\n", "El1UonrXEmU=\n"), null, 2, null)) == null) {
            strG = "";
        }
        textView.setText(strG);
        this.b.tvTime.setText(d(lCIMMessage != null ? lCIMMessage.getTimestamp() : 0L));
        g(this.b.avatar, this.c);
    }
}
