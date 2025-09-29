package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import cn.leancloud.im.v2.LCIMMessage;
import com.cofbro.qian.databinding.ItemChatNormalMyselfBinding;

/* loaded from: classes.dex */
public final class se1 extends o10 {
    public final ItemChatNormalMyselfBinding b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se1(ItemChatNormalMyselfBinding itemChatNormalMyselfBinding) {
        super(itemChatNormalMyselfBinding);
        rt0.f(itemChatNormalMyselfBinding, n72.a("3yeaPW7RGQ==\n", "vU70WQe/fpg=\n"));
        this.b = itemChatNormalMyselfBinding;
    }

    @Override // defpackage.o10
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void c(int i, LCIMMessage lCIMMessage) {
        String strG;
        String content;
        su0 su0VarI;
        TextView textView = this.b.tvMessage;
        if (lCIMMessage == null || (content = lCIMMessage.getContent()) == null || (su0VarI = bb0.i(content)) == null || (strG = bb0.g(su0VarI, n72.a("QG60In/r/A==\n", "HwLXVhqTiCA=\n"), null, 2, null)) == null) {
            strG = "";
        }
        textView.setText(strG);
        this.b.tvTime.setText(d(lCIMMessage != null ? lCIMMessage.getTimestamp() : 0L));
        ImageView imageView = this.b.avatar;
        di2 di2Var = di2.a;
        String str = (String) hh.a.d().get(n72.a("uLWd\n", "zdz5hptJ7Qc=\n"));
        g(imageView, di2Var.i(str != null ? str : ""));
    }
}
