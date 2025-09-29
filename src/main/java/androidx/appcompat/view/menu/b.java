package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.MenuPopupWindow;
import defpackage.ja1;
import defpackage.kk0;
import defpackage.la1;
import defpackage.tl2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class b extends la1 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public static final int F = R$layout.abc_cascading_menu_item_layout;
    public boolean A;
    public i.a B;
    public ViewTreeObserver C;
    public PopupWindow.OnDismissListener D;
    public boolean E;
    public final Context b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final Handler g;
    public View s;
    public View t;
    public boolean v;
    public boolean w;
    public int x;
    public int y;
    public final List i = new ArrayList();
    public final List j = new ArrayList();
    public final ViewTreeObserver.OnGlobalLayoutListener m = new a();
    public final View.OnAttachStateChangeListener n = new ViewOnAttachStateChangeListenerC0007b();
    public final ja1 p = new c();
    public int q = 0;
    public int r = 0;
    public boolean z = false;
    public int u = s();

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b.this.isShowing() || b.this.j.size() <= 0 || ((d) b.this.j.get(0)).a.y()) {
                return;
            }
            View view = b.this.t;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator it = b.this.j.iterator();
            while (it.hasNext()) {
                ((d) it.next()).a.show();
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    public class ViewOnAttachStateChangeListenerC0007b implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0007b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.C;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.C = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.C.removeGlobalOnLayoutListener(bVar.m);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public class c implements ja1 {

        public class a implements Runnable {
            public final /* synthetic */ d a;
            public final /* synthetic */ MenuItem b;
            public final /* synthetic */ e c;

            public a(d dVar, MenuItem menuItem, e eVar) {
                this.a = dVar;
                this.b = menuItem;
                this.c = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.a;
                if (dVar != null) {
                    b.this.E = true;
                    dVar.b.close(false);
                    b.this.E = false;
                }
                if (this.b.isEnabled() && this.b.hasSubMenu()) {
                    this.c.performItemAction(this.b, 4);
                }
            }
        }

        public c() {
        }

        @Override // defpackage.ja1
        public void b(e eVar, MenuItem menuItem) {
            b.this.g.removeCallbacksAndMessages(null);
            int size = b.this.j.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (eVar == ((d) b.this.j.get(i)).b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            b.this.g.postAtTime(new a(i2 < b.this.j.size() ? (d) b.this.j.get(i2) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // defpackage.ja1
        public void e(e eVar, MenuItem menuItem) {
            b.this.g.removeCallbacksAndMessages(eVar);
        }
    }

    public static class d {
        public final MenuPopupWindow a;
        public final e b;
        public final int c;

        public d(MenuPopupWindow menuPopupWindow, e eVar, int i) {
            this.a = menuPopupWindow;
            this.b = eVar;
            this.c = i;
        }

        public ListView a() {
            return this.a.g();
        }
    }

    public b(Context context, View view, int i, int i2, boolean z) {
        this.b = context;
        this.s = view;
        this.d = i;
        this.e = i2;
        this.f = z;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.g = new Handler();
    }

    @Override // defpackage.la1
    public void a(e eVar) {
        eVar.addMenuPresenter(this, this.b);
        if (isShowing()) {
            u(eVar);
        } else {
            this.i.add(eVar);
        }
    }

    @Override // defpackage.la1
    public boolean b() {
        return false;
    }

    @Override // defpackage.u32
    public void dismiss() {
        int size = this.j.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.j.toArray(new d[size]);
            for (int i = size - 1; i >= 0; i--) {
                d dVar = dVarArr[i];
                if (dVar.a.isShowing()) {
                    dVar.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.la1
    public void e(View view) {
        if (this.s != view) {
            this.s = view;
            this.r = kk0.b(this.q, tl2.B(view));
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean flagActionItems() {
        return false;
    }

    @Override // defpackage.u32
    public ListView g() {
        if (this.j.isEmpty()) {
            return null;
        }
        return ((d) this.j.get(r0.size() - 1)).a();
    }

    @Override // defpackage.la1
    public void h(boolean z) {
        this.z = z;
    }

    @Override // defpackage.la1
    public void i(int i) {
        if (this.q != i) {
            this.q = i;
            this.r = kk0.b(i, tl2.B(this.s));
        }
    }

    @Override // defpackage.u32
    public boolean isShowing() {
        return this.j.size() > 0 && ((d) this.j.get(0)).a.isShowing();
    }

    @Override // defpackage.la1
    public void j(int i) {
        this.v = true;
        this.x = i;
    }

    @Override // defpackage.la1
    public void k(boolean z) {
        this.A = z;
    }

    @Override // defpackage.la1
    public void l(int i) {
        this.w = true;
        this.y = i;
    }

    public final MenuPopupWindow o() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.b, null, this.d, this.e);
        menuPopupWindow.O(this.p);
        menuPopupWindow.setOnItemClickListener(this);
        menuPopupWindow.setOnDismissListener(this);
        menuPopupWindow.A(this.s);
        menuPopupWindow.D(this.r);
        menuPopupWindow.G(true);
        menuPopupWindow.F(2);
        return menuPopupWindow;
    }

    @Override // androidx.appcompat.view.menu.i
    public void onCloseMenu(e eVar, boolean z) {
        int iP = p(eVar);
        if (iP < 0) {
            return;
        }
        int i = iP + 1;
        if (i < this.j.size()) {
            ((d) this.j.get(i)).b.close(false);
        }
        d dVar = (d) this.j.remove(iP);
        dVar.b.removeMenuPresenter(this);
        if (this.E) {
            dVar.a.N(null);
            dVar.a.B(0);
        }
        dVar.a.dismiss();
        int size = this.j.size();
        if (size > 0) {
            this.u = ((d) this.j.get(size - 1)).c;
        } else {
            this.u = s();
        }
        if (size != 0) {
            if (z) {
                ((d) this.j.get(0)).b.close(false);
                return;
            }
            return;
        }
        dismiss();
        i.a aVar = this.B;
        if (aVar != null) {
            aVar.onCloseMenu(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.C;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.C.removeGlobalOnLayoutListener(this.m);
            }
            this.C = null;
        }
        this.t.removeOnAttachStateChangeListener(this.n);
        this.D.onDismiss();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.j.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                dVar = null;
                break;
            }
            dVar = (d) this.j.get(i);
            if (!dVar.a.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (dVar != null) {
            dVar.b.close(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.i
    public Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean onSubMenuSelected(l lVar) {
        for (d dVar : this.j) {
            if (lVar == dVar.b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!lVar.hasVisibleItems()) {
            return false;
        }
        a(lVar);
        i.a aVar = this.B;
        if (aVar != null) {
            aVar.a(lVar);
        }
        return true;
    }

    public final int p(e eVar) {
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            if (eVar == ((d) this.j.get(i)).b) {
                return i;
            }
        }
        return -1;
    }

    public final MenuItem q(e eVar, e eVar2) {
        int size = eVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = eVar.getItem(i);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    public final View r(d dVar, e eVar) {
        androidx.appcompat.view.menu.d dVar2;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemQ = q(dVar.b, eVar);
        if (menuItemQ == null) {
            return null;
        }
        ListView listViewA = dVar.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar2 = (androidx.appcompat.view.menu.d) adapter;
            headersCount = 0;
        }
        int count = dVar2.getCount();
        while (true) {
            if (i >= count) {
                i = -1;
                break;
            }
            if (menuItemQ == dVar2.getItem(i)) {
                break;
            }
            i++;
        }
        if (i != -1 && (firstVisiblePosition = (i + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    public final int s() {
        return tl2.B(this.s) == 1 ? 0 : 1;
    }

    @Override // androidx.appcompat.view.menu.i
    public void setCallback(i.a aVar) {
        this.B = aVar;
    }

    @Override // defpackage.la1
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.D = onDismissListener;
    }

    @Override // defpackage.u32
    public void show() {
        if (isShowing()) {
            return;
        }
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            u((e) it.next());
        }
        this.i.clear();
        View view = this.s;
        this.t = view;
        if (view != null) {
            boolean z = this.C == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.C = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.m);
            }
            this.t.addOnAttachStateChangeListener(this.n);
        }
    }

    public final int t(int i) {
        List list = this.j;
        ListView listViewA = ((d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.t.getWindowVisibleDisplayFrame(rect);
        return this.u == 1 ? (iArr[0] + listViewA.getWidth()) + i > rect.right ? 0 : 1 : iArr[0] - i < 0 ? 1 : 0;
    }

    public final void u(e eVar) {
        d dVar;
        View viewR;
        int i;
        int i2;
        int i3;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.b);
        androidx.appcompat.view.menu.d dVar2 = new androidx.appcompat.view.menu.d(eVar, layoutInflaterFrom, this.f, F);
        if (!isShowing() && this.z) {
            dVar2.d(true);
        } else if (isShowing()) {
            dVar2.d(la1.m(eVar));
        }
        int iD = la1.d(dVar2, null, this.b, this.c);
        MenuPopupWindow menuPopupWindowO = o();
        menuPopupWindowO.m(dVar2);
        menuPopupWindowO.C(iD);
        menuPopupWindowO.D(this.r);
        if (this.j.size() > 0) {
            List list = this.j;
            dVar = (d) list.get(list.size() - 1);
            viewR = r(dVar, eVar);
        } else {
            dVar = null;
            viewR = null;
        }
        if (viewR != null) {
            menuPopupWindowO.P(false);
            menuPopupWindowO.M(null);
            int iT = t(iD);
            boolean z = iT == 1;
            this.u = iT;
            if (Build.VERSION.SDK_INT >= 26) {
                menuPopupWindowO.A(viewR);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.s.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewR.getLocationOnScreen(iArr2);
                if ((this.r & 7) == 5) {
                    iArr[0] = iArr[0] + this.s.getWidth();
                    iArr2[0] = iArr2[0] + viewR.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.r & 5) == 5) {
                if (!z) {
                    iD = viewR.getWidth();
                    i3 = i - iD;
                }
                i3 = i + iD;
            } else {
                if (z) {
                    iD = viewR.getWidth();
                    i3 = i + iD;
                }
                i3 = i - iD;
            }
            menuPopupWindowO.c(i3);
            menuPopupWindowO.H(true);
            menuPopupWindowO.i(i2);
        } else {
            if (this.v) {
                menuPopupWindowO.c(this.x);
            }
            if (this.w) {
                menuPopupWindowO.i(this.y);
            }
            menuPopupWindowO.E(c());
        }
        this.j.add(new d(menuPopupWindowO, eVar, this.u));
        menuPopupWindowO.show();
        ListView listViewG = menuPopupWindowO.g();
        listViewG.setOnKeyListener(this);
        if (dVar == null && this.A && eVar.getHeaderTitle() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewG, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.getHeaderTitle());
            listViewG.addHeaderView(frameLayout, null, false);
            menuPopupWindowO.show();
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void updateMenuView(boolean z) {
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            la1.n(((d) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }
}
