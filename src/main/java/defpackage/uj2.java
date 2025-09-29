package defpackage;

import android.widget.ImageView;
import com.cofbro.qian.databinding.ItemAiChatUserBinding;

/* loaded from: classes.dex */
public final class uj2 extends o10 {
    public final ItemAiChatUserBinding b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj2(ItemAiChatUserBinding itemAiChatUserBinding) {
        super(itemAiChatUserBinding);
        rt0.f(itemAiChatUserBinding, n72.a("6+d0ngU2jw==\n", "iY4a+mxY6IE=\n"));
        this.b = itemAiChatUserBinding;
    }

    @Override // defpackage.o10
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void c(int i, l3 l3Var) {
        this.b.tvMessage.setText(l3Var != null ? l3Var.d() : null);
        ImageView imageView = this.b.avatar;
        di2 di2Var = di2.a;
        String str = (String) hh.a.d().get(n72.a("l7wf\n", "4tV7ptgRfKI=\n"));
        if (str == null) {
            str = "";
        }
        g(imageView, di2Var.i(str));
    }
}
