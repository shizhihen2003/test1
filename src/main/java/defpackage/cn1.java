package defpackage;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.R$attr;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.h;

/* loaded from: classes.dex */
public class cn1 {
    public final Context a;
    public final e b;
    public final View c;
    public final h d;
    public d e;

    public class a implements e.a {
        public a() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean onMenuItemSelected(e eVar, MenuItem menuItem) {
            d dVar = cn1.this.e;
            if (dVar != null) {
                return dVar.onMenuItemClick(menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void onMenuModeChange(e eVar) {
        }
    }

    public class b implements PopupWindow.OnDismissListener {
        public b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            cn1.this.getClass();
        }
    }

    public interface c {
    }

    public interface d {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public cn1(Context context, View view) {
        this(context, view, 0);
    }

    public void a() {
        this.d.b();
    }

    public Menu b() {
        return this.b;
    }

    public MenuInflater c() {
        return new t82(this.a);
    }

    public void d(int i) {
        this.d.h(i);
    }

    public void e() {
        this.d.j();
    }

    public void setOnDismissListener(c cVar) {
    }

    public void setOnMenuItemClickListener(d dVar) {
        this.e = dVar;
    }

    public cn1(Context context, View view, int i) {
        this(context, view, i, R$attr.popupMenuStyle, 0);
    }

    public cn1(Context context, View view, int i, int i2, int i3) {
        this.a = context;
        this.c = view;
        e eVar = new e(context);
        this.b = eVar;
        eVar.setCallback(new a());
        h hVar = new h(context, eVar, view, false, i2, i3);
        this.d = hVar;
        hVar.h(i);
        hVar.setOnDismissListener(new b());
    }
}
