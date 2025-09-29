package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import cn.leancloud.LCObject;
import cn.leancloud.im.v2.LCIMConversation;
import com.cofbro.qian.databinding.ItemTransmitBinding;
import defpackage.qg2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class qg2 extends RecyclerView.h {
    public Function1 a;
    public ArrayList b = new ArrayList();
    public List c;

    public final class a extends RecyclerView.d0 {
        public final ItemTransmitBinding a;
        public final /* synthetic */ qg2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(qg2 qg2Var, ItemTransmitBinding itemTransmitBinding) {
            super(itemTransmitBinding.getRoot());
            rt0.f(itemTransmitBinding, n72.a("ySd+r3ER9g==\n", "q04Qyxh/kT4=\n"));
            this.b = qg2Var;
            this.a = itemTransmitBinding;
        }

        private final LCIMConversation d(LCObject lCObject) {
            List<String> members;
            String string = lCObject != null ? lCObject.getString(n72.a("EozU\n", "Z+Wwx/Dqo+0=\n")) : null;
            List list = this.b.c;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object obj = ((su0) it.next()).get(n72.a("Ayq1qw==\n", "YEXb3dwD6d4=\n"));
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

        public static final void f(a aVar, LCObject lCObject, qg2 qg2Var, View view) {
            Function1 function1;
            rt0.f(aVar, n72.a("yetJiK21\n", "vYMg+4mFeMc=\n"));
            rt0.f(qg2Var, n72.a("ccUGCFGo\n", "Ba1ve3WZkiU=\n"));
            LCIMConversation lCIMConversationD = aVar.d(lCObject);
            if (lCIMConversationD == null || (function1 = qg2Var.a) == null) {
                return;
            }
            function1.invoke(lCIMConversationD);
        }

        public final void c(int i) {
            e((LCObject) vt.D(this.b.b, i));
        }

        public final void e(final LCObject lCObject) {
            String string = lCObject != null ? lCObject.getString(n72.a("WSrc\n", "LFiwt7thWhA=\n")) : null;
            if (string == null) {
                string = "";
            }
            String string2 = lCObject != null ? lCObject.getString(n72.a("30ELJA==\n", "sSBmQcPA1uw=\n")) : null;
            this.a.tvTransmitItemName.setText(string2 != null ? string2 : "");
            g(string);
            View view = this.itemView;
            final qg2 qg2Var = this.b;
            view.setOnClickListener(new View.OnClickListener() { // from class: pg2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    qg2.a.f(this.a, lCObject, qg2Var, view2);
                }
            });
        }

        public final void g(String str) {
            gx1 gx1Var = new gx1();
            Context context = this.a.getRoot().getContext();
            rt0.e(context, n72.a("0s+Nie4tSHfN3tHkr20V\n", "tar5yoFDPBI=\n"));
            xc xcVarD0 = gx1Var.d0(new oq(), new yy1(e60.a(context, 25)));
            rt0.e(xcVarD0, n72.a("OmDGKmU3Nm8jOolqOHg=\n", "ThKnRBZRWR0=\n"));
            com.bumptech.glide.a.u(this.a.getRoot()).t(str).a((gx1) xcVarD0).q0(this.a.ivTransmitItemAvatar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        rt0.f(aVar, n72.a("K3bjHMV4\n", "QxmPeKAK0us=\n"));
        aVar.c(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        rt0.f(viewGroup, n72.a("Hw7E02jh\n", "b2+2tgaVhrM=\n"));
        ItemTransmitBinding itemTransmitBindingInflate = ItemTransmitBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        rt0.e(itemTransmitBindingInflate, n72.a("mC/Ld313Cnrfb4My\n", "8UGtGxwDb1I=\n"));
        return new a(this, itemTransmitBindingInflate);
    }

    public final void g(List list, List list2) {
        rt0.f(list, n72.a("4WGKLRc=\n", "lBLvX2S5304=\n"));
        rt0.f(list2, n72.a("2PRHiKgMRNLa/0I=\n", "tZE0+8lrIZE=\n"));
        this.b.addAll(list);
        this.c = list2;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.b.size();
    }

    public final void h(Function1 function1) {
        rt0.f(function1, n72.a("KrYIVs4ZaeM=\n", "Rt97Iqt3DJE=\n"));
        this.a = function1;
    }
}
