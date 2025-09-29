package defpackage;

import android.view.View;
import android.widget.TextView;
import com.cofbro.qian.databinding.ItemSearchfrendsListBinding;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class fi0 extends o10 {
    public final ItemSearchfrendsListBinding b;
    public Function0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi0(ItemSearchfrendsListBinding itemSearchfrendsListBinding) {
        super(itemSearchfrendsListBinding);
        rt0.f(itemSearchfrendsListBinding, n72.a("DW+vSegmGg==\n", "bwbBLYFIffg=\n"));
        this.b = itemSearchfrendsListBinding;
    }

    public static final void k(fi0 fi0Var, View view) {
        rt0.f(fi0Var, n72.a("6U8DbOcU\n", "nSdqH8MkeLg=\n"));
        Function0 function0 = fi0Var.c;
        if (function0 != null) {
        }
    }

    @Override // defpackage.o10
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void c(int i, ci0 ci0Var) {
        String str;
        String str2;
        g(this.b.ivFriendIcon, ci0Var != null ? ci0Var.d() : null);
        this.b.tvFriendName.setText(ci0Var != null ? ci0Var.b() : null);
        TextView textView = this.b.tvFriendTip;
        if (ci0Var == null || !ci0Var.a()) {
            str = "Mrdtocyi/wVfXw==\n";
            str2 = "1CHdR1ApGoo=\n";
        } else {
            str = "zMSyINx7EZWvOg==\n";
            str2 = "JEQzxkDw9Bo=\n";
        }
        textView.setText(n72.a(str, str2));
        TextView textView2 = this.b.tvAddFriend;
        if (ci0Var == null || !ci0Var.a()) {
            j();
        } else {
            textView2.setVisibility(8);
        }
    }

    public final void j() {
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: ei0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                fi0.k(this.a, view);
            }
        });
    }

    public final void l(Function0 function0) {
        rt0.f(function0, n72.a("tj+iNyEzGKq0B64pFjofrK0=\n", "30vHWmJfcck=\n"));
        this.c = function0;
    }
}
