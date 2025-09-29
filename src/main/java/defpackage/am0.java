package defpackage;

import android.view.View;
import android.widget.ImageView;
import cn.leancloud.im.v2.LCIMMessage;
import com.cofbro.qian.databinding.ItemHomeworkCardSelfSendBinding;

/* loaded from: classes.dex */
public final class am0 extends o10 {
    public final ItemHomeworkCardSelfSendBinding b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am0(ItemHomeworkCardSelfSendBinding itemHomeworkCardSelfSendBinding) {
        super(itemHomeworkCardSelfSendBinding);
        rt0.f(itemHomeworkCardSelfSendBinding, n72.a("SzwNIEC1qA==\n", "KVVjRCnbz+s=\n"));
        this.b = itemHomeworkCardSelfSendBinding;
    }

    public static final void j(View view) {
    }

    @Override // defpackage.o10
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void c(int i, LCIMMessage lCIMMessage) {
        String content;
        su0 su0VarI;
        if (lCIMMessage != null && (content = lCIMMessage.getContent()) != null && (su0VarI = bb0.i(content)) != null) {
            bb0.g(su0VarI, n72.a("9tGHH40vIg==\n", "qb3ka+hXVlo=\n"), null, 2, null);
        }
        ImageView imageView = this.b.avatar;
        di2 di2Var = di2.a;
        String str = (String) hh.a.d().get(n72.a("iXGa\n", "/Bj+/TWv780=\n"));
        if (str == null) {
            str = "";
        }
        g(imageView, di2Var.i(str));
        this.b.tvTime.setText(d(lCIMMessage != null ? lCIMMessage.getTimestamp() : 0L));
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: zl0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                am0.j(view);
            }
        });
    }
}
