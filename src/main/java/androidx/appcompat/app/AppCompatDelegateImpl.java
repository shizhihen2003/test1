package androidx.appcompat.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$style;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.imageutils.JfifUtil;
import com.google.android.material.internal.ViewUtils;
import defpackage.a7;
import defpackage.c2;
import defpackage.cx;
import defpackage.dn1;
import defpackage.e42;
import defpackage.ey1;
import defpackage.f00;
import defpackage.f2;
import defpackage.f7;
import defpackage.fd1;
import defpackage.fn2;
import defpackage.h7;
import defpackage.hy1;
import defpackage.i31;
import defpackage.jg1;
import defpackage.l31;
import defpackage.m62;
import defpackage.me2;
import defpackage.p7;
import defpackage.pk2;
import defpackage.r82;
import defpackage.ro2;
import defpackage.s6;
import defpackage.sm2;
import defpackage.t82;
import defpackage.tl2;
import defpackage.uz0;
import defpackage.vg2;
import defpackage.vm2;
import defpackage.vo2;
import defpackage.w7;
import defpackage.x01;
import defpackage.y01;
import defpackage.yw;
import defpackage.z6;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import okio.Segment;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class AppCompatDelegateImpl extends androidx.appcompat.app.c implements e.a, LayoutInflater.Factory2 {
    public static final e42 n0 = new e42();
    public static final boolean o0 = false;
    public static final int[] p0 = {R.attr.windowBackground};
    public static final boolean q0 = !"robolectric".equals(Build.FINGERPRINT);
    public static final boolean r0 = true;
    public PopupWindow A;
    public Runnable B;
    public sm2 C;
    public boolean D;
    public boolean E;
    public ViewGroup F;
    public TextView G;
    public View H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public PanelFeatureState[] Q;
    public PanelFeatureState R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public Configuration W;
    public int X;
    public int Y;
    public int Z;
    public boolean a0;
    public q b0;
    public q c0;
    public boolean d0;
    public int e0;
    public final Runnable f0;
    public boolean g0;
    public Rect h0;
    public Rect i0;
    public w7 j0;
    public x01 k0;
    public OnBackInvokedDispatcher l0;
    public final Object m;
    public OnBackInvokedCallback m0;
    public final Context n;
    public Window p;
    public o q;
    public final s6 r;
    public androidx.appcompat.app.a s;
    public MenuInflater t;
    public CharSequence u;
    public f00 v;
    public h w;
    public u x;
    public f2 y;
    public ActionBarContextView z;

    public static final class PanelFeatureState {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public ViewGroup g;
        public View h;
        public View i;
        public androidx.appcompat.view.menu.e j;
        public androidx.appcompat.view.menu.c k;
        public Context l;
        public boolean m;
        public boolean n;
        public boolean o;
        public boolean p;
        public boolean q = false;
        public boolean r;
        public Bundle s;

        @SuppressLint({"BanParcelableUsage"})
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();
            public int a;
            public boolean b;
            public Bundle c;

            public class a implements Parcelable.ClassLoaderCreator {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.b(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.b(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }
            }

            public static SavedState b(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.a = parcel.readInt();
                boolean z = parcel.readInt() == 1;
                savedState.b = z;
                if (z) {
                    savedState.c = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.a);
                parcel.writeInt(this.b ? 1 : 0);
                if (this.b) {
                    parcel.writeBundle(this.c);
                }
            }
        }

        public PanelFeatureState(int i) {
            this.a = i;
        }

        public androidx.appcompat.view.menu.j a(i.a aVar) {
            if (this.j == null) {
                return null;
            }
            if (this.k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.l, R$layout.abc_list_menu_item_layout);
                this.k = cVar;
                cVar.setCallback(aVar);
                this.j.addMenuPresenter(this.k);
            }
            return this.k.b(this.g);
        }

        public boolean b() {
            if (this.h == null) {
                return false;
            }
            return this.i != null || this.k.a().getCount() > 0;
        }

        public void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.removeMenuPresenter(this.k);
            }
            this.j = eVar;
            if (eVar == null || (cVar = this.k) == null) {
                return;
            }
            eVar.addMenuPresenter(cVar);
        }

        public void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                themeNewTheme.applyStyle(i, true);
            }
            themeNewTheme.resolveAttribute(R$attr.panelMenuListTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                themeNewTheme.applyStyle(i2, true);
            } else {
                themeNewTheme.applyStyle(R$style.Theme_AppCompat_CompactMenu, true);
            }
            cx cxVar = new cx(context, 0);
            cxVar.getTheme().setTo(themeNewTheme);
            this.l = cxVar;
            TypedArray typedArrayObtainStyledAttributes = cxVar.obtainStyledAttributes(R$styleable.AppCompatTheme);
            this.b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_panelBackground, 0);
            this.f = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.e0 & 1) != 0) {
                appCompatDelegateImpl.j0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.e0 & 4096) != 0) {
                appCompatDelegateImpl2.j0(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.d0 = false;
            appCompatDelegateImpl3.e0 = 0;
        }
    }

    public class b implements jg1 {
        public b() {
        }

        @Override // defpackage.jg1
        public vo2 onApplyWindowInsets(View view, vo2 vo2Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            int iM = vo2Var.m();
            int iF1 = AppCompatDelegateImpl.this.f1(vo2Var, null);
            if (iM != iF1) {
                vo2Var = vo2Var.s(vo2Var.k(), iF1, vo2Var.l(), vo2Var.j());
            }
            return tl2.d0(view, vo2Var);
        }
    }

    public class c implements ContentFrameLayout.a {
        public c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.h0();
        }
    }

    public class d implements Runnable {

        public class a extends vm2 {
            public a() {
            }

            @Override // defpackage.um2
            public void b(View view) {
                AppCompatDelegateImpl.this.z.setAlpha(1.0f);
                AppCompatDelegateImpl.this.C.h(null);
                AppCompatDelegateImpl.this.C = null;
            }

            @Override // defpackage.vm2, defpackage.um2
            public void c(View view) {
                AppCompatDelegateImpl.this.z.setVisibility(0);
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.A.showAtLocation(appCompatDelegateImpl.z, 55, 0, 0);
            AppCompatDelegateImpl.this.k0();
            if (!AppCompatDelegateImpl.this.V0()) {
                AppCompatDelegateImpl.this.z.setAlpha(1.0f);
                AppCompatDelegateImpl.this.z.setVisibility(0);
            } else {
                AppCompatDelegateImpl.this.z.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.C = tl2.e(appCompatDelegateImpl2.z).b(1.0f);
                AppCompatDelegateImpl.this.C.h(new a());
            }
        }
    }

    public class e extends vm2 {
        public e() {
        }

        @Override // defpackage.um2
        public void b(View view) {
            AppCompatDelegateImpl.this.z.setAlpha(1.0f);
            AppCompatDelegateImpl.this.C.h(null);
            AppCompatDelegateImpl.this.C = null;
        }

        @Override // defpackage.vm2, defpackage.um2
        public void c(View view) {
            AppCompatDelegateImpl.this.z.setVisibility(0);
            if (AppCompatDelegateImpl.this.z.getParent() instanceof View) {
                tl2.o0((View) AppCompatDelegateImpl.this.z.getParent());
            }
        }
    }

    public class f implements c2 {
        public f() {
        }
    }

    public interface g {
        boolean a(int i);

        View onCreatePanelView(int i);
    }

    public final class h implements i.a {
        public h() {
        }

        @Override // androidx.appcompat.view.menu.i.a
        public boolean a(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackW0 = AppCompatDelegateImpl.this.w0();
            if (callbackW0 == null) {
                return true;
            }
            callbackW0.onMenuOpened(108, eVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.i.a
        public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z) {
            AppCompatDelegateImpl.this.a0(eVar);
        }
    }

    public class i implements f2.a {
        public f2.a a;

        public class a extends vm2 {
            public a() {
            }

            @Override // defpackage.um2
            public void b(View view) {
                AppCompatDelegateImpl.this.z.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.A;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.z.getParent() instanceof View) {
                    tl2.o0((View) AppCompatDelegateImpl.this.z.getParent());
                }
                AppCompatDelegateImpl.this.z.k();
                AppCompatDelegateImpl.this.C.h(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.C = null;
                tl2.o0(appCompatDelegateImpl2.F);
            }
        }

        public i(f2.a aVar) {
            this.a = aVar;
        }

        @Override // f2.a
        public boolean a(f2 f2Var, MenuItem menuItem) {
            return this.a.a(f2Var, menuItem);
        }

        @Override // f2.a
        public void b(f2 f2Var) {
            this.a.b(f2Var);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.A != null) {
                appCompatDelegateImpl.p.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.B);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.z != null) {
                appCompatDelegateImpl2.k0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.C = tl2.e(appCompatDelegateImpl3.z).b(0.0f);
                AppCompatDelegateImpl.this.C.h(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            s6 s6Var = appCompatDelegateImpl4.r;
            if (s6Var != null) {
                s6Var.onSupportActionModeFinished(appCompatDelegateImpl4.y);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.y = null;
            tl2.o0(appCompatDelegateImpl5.F);
            AppCompatDelegateImpl.this.d1();
        }

        @Override // f2.a
        public boolean c(f2 f2Var, Menu menu) {
            return this.a.c(f2Var, menu);
        }

        @Override // f2.a
        public boolean d(f2 f2Var, Menu menu) {
            tl2.o0(AppCompatDelegateImpl.this.F);
            return this.a.d(f2Var, menu);
        }
    }

    public static class j {
        public static Context a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        public static void b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i = configuration.densityDpi;
            int i2 = configuration2.densityDpi;
            if (i != i2) {
                configuration3.densityDpi = i2;
            }
        }

        public static void c(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        public static void d(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    public static class k {
        public static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        public static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    public static class l {
        public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        public static i31 b(Configuration configuration) {
            return i31.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(i31 i31Var) {
            LocaleList.setDefault(LocaleList.forLanguageTags(i31Var.g()));
        }

        public static void d(Configuration configuration, i31 i31Var) {
            configuration.setLocales(LocaleList.forLanguageTags(i31Var.g()));
        }
    }

    public static class m {
        public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    public static class n {
        public static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        public static OnBackInvokedCallback b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: d7
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    appCompatDelegateImpl.E0();
                }
            };
            a7.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        public static void c(Object obj, Object obj2) {
            a7.a(obj).unregisterOnBackInvokedCallback(z6.a(obj2));
        }
    }

    public class o extends ro2 {
        public g b;
        public boolean c;
        public boolean d;
        public boolean e;

        public o(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.d = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.d = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.c = true;
                callback.onContentChanged();
            } finally {
                this.c = false;
            }
        }

        public void d(Window.Callback callback, int i, Menu menu) {
            try {
                this.e = true;
                callback.onPanelClosed(i, menu);
            } finally {
                this.e = false;
            }
        }

        @Override // defpackage.ro2, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.d ? a().dispatchKeyEvent(keyEvent) : AppCompatDelegateImpl.this.i0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // defpackage.ro2, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.H0(keyEvent.getKeyCode(), keyEvent);
        }

        public void e(g gVar) {
            this.b = gVar;
        }

        public final ActionMode f(ActionMode.Callback callback) {
            r82.a aVar = new r82.a(AppCompatDelegateImpl.this.n, callback);
            f2 f2VarR = AppCompatDelegateImpl.this.R(aVar);
            if (f2VarR != null) {
                return aVar.e(f2VarR);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.c) {
                a().onContentChanged();
            }
        }

        @Override // defpackage.ro2, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // defpackage.ro2, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            View viewOnCreatePanelView;
            g gVar = this.b;
            return (gVar == null || (viewOnCreatePanelView = gVar.onCreatePanelView(i)) == null) ? super.onCreatePanelView(i) : viewOnCreatePanelView;
        }

        @Override // defpackage.ro2, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            AppCompatDelegateImpl.this.K0(i);
            return true;
        }

        @Override // defpackage.ro2, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            if (this.e) {
                a().onPanelClosed(i, menu);
            } else {
                super.onPanelClosed(i, menu);
                AppCompatDelegateImpl.this.L0(i);
            }
        }

        @Override // defpackage.ro2, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.setOverrideVisibleItems(true);
            }
            g gVar = this.b;
            boolean zOnPreparePanel = gVar != null && gVar.a(i);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i, view, menu);
            }
            if (eVar != null) {
                eVar.setOverrideVisibleItems(false);
            }
            return zOnPreparePanel;
        }

        @Override // defpackage.ro2, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
            androidx.appcompat.view.menu.e eVar;
            PanelFeatureState panelFeatureStateU0 = AppCompatDelegateImpl.this.u0(0, true);
            if (panelFeatureStateU0 == null || (eVar = panelFeatureStateU0.j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // defpackage.ro2, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            return (AppCompatDelegateImpl.this.C0() && i == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i);
        }
    }

    public class p extends q {
        public final PowerManager c;

        public p(Context context) {
            super();
            this.c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.q
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.q
        public int c() {
            return k.a(this.c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.q
        public void d() {
            AppCompatDelegateImpl.this.d();
        }
    }

    public abstract class q {
        public BroadcastReceiver a;

        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                q.this.d();
            }
        }

        public q() {
        }

        public void a() {
            BroadcastReceiver broadcastReceiver = this.a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.n.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.a == null) {
                this.a = new a();
            }
            AppCompatDelegateImpl.this.n.registerReceiver(this.a, intentFilterB);
        }
    }

    public class r extends q {
        public final vg2 c;

        public r(vg2 vg2Var) {
            super();
            this.c = vg2Var;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.q
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.q
        public int c() {
            return this.c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.q
        public void d() {
            AppCompatDelegateImpl.this.d();
        }
    }

    public static class s {
        public static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    public class t extends ContentFrameLayout {
        public t(Context context) {
            super(context);
        }

        public final boolean b(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.i0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.c0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(p7.b(getContext(), i));
        }
    }

    public final class u implements i.a {
        public u() {
        }

        @Override // androidx.appcompat.view.menu.i.a
        public boolean a(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackW0;
            if (eVar != eVar.getRootMenu()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.K || (callbackW0 = appCompatDelegateImpl.w0()) == null || AppCompatDelegateImpl.this.V) {
                return true;
            }
            callbackW0.onMenuOpened(108, eVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.i.a
        public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z) {
            androidx.appcompat.view.menu.e rootMenu = eVar.getRootMenu();
            boolean z2 = rootMenu != eVar;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z2) {
                eVar = rootMenu;
            }
            PanelFeatureState panelFeatureStateN0 = appCompatDelegateImpl.n0(eVar);
            if (panelFeatureStateN0 != null) {
                if (!z2) {
                    AppCompatDelegateImpl.this.d0(panelFeatureStateN0, z);
                } else {
                    AppCompatDelegateImpl.this.Z(panelFeatureStateN0.a, panelFeatureStateN0, rootMenu);
                    AppCompatDelegateImpl.this.d0(panelFeatureStateN0, true);
                }
            }
        }
    }

    public AppCompatDelegateImpl(Activity activity, s6 s6Var) {
        this(activity, null, s6Var, activity);
    }

    public static Configuration o0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f2 = configuration.fontScale;
            float f3 = configuration2.fontScale;
            if (f2 != f3) {
                configuration3.fontScale = f3;
            }
            int i2 = configuration.mcc;
            int i3 = configuration2.mcc;
            if (i2 != i3) {
                configuration3.mcc = i3;
            }
            int i4 = configuration.mnc;
            int i5 = configuration2.mnc;
            if (i4 != i5) {
                configuration3.mnc = i5;
            }
            int i6 = Build.VERSION.SDK_INT;
            l.a(configuration, configuration2, configuration3);
            int i7 = configuration.touchscreen;
            int i8 = configuration2.touchscreen;
            if (i7 != i8) {
                configuration3.touchscreen = i8;
            }
            int i9 = configuration.keyboard;
            int i10 = configuration2.keyboard;
            if (i9 != i10) {
                configuration3.keyboard = i10;
            }
            int i11 = configuration.keyboardHidden;
            int i12 = configuration2.keyboardHidden;
            if (i11 != i12) {
                configuration3.keyboardHidden = i12;
            }
            int i13 = configuration.navigation;
            int i14 = configuration2.navigation;
            if (i13 != i14) {
                configuration3.navigation = i14;
            }
            int i15 = configuration.navigationHidden;
            int i16 = configuration2.navigationHidden;
            if (i15 != i16) {
                configuration3.navigationHidden = i16;
            }
            int i17 = configuration.orientation;
            int i18 = configuration2.orientation;
            if (i17 != i18) {
                configuration3.orientation = i18;
            }
            int i19 = configuration.screenLayout & 15;
            int i20 = configuration2.screenLayout;
            if (i19 != (i20 & 15)) {
                configuration3.screenLayout |= i20 & 15;
            }
            int i21 = configuration.screenLayout & JfifUtil.MARKER_SOFn;
            int i22 = configuration2.screenLayout;
            if (i21 != (i22 & JfifUtil.MARKER_SOFn)) {
                configuration3.screenLayout |= i22 & JfifUtil.MARKER_SOFn;
            }
            int i23 = configuration.screenLayout & 48;
            int i24 = configuration2.screenLayout;
            if (i23 != (i24 & 48)) {
                configuration3.screenLayout |= i24 & 48;
            }
            int i25 = configuration.screenLayout & ViewUtils.EDGE_TO_EDGE_FLAGS;
            int i26 = configuration2.screenLayout;
            if (i25 != (i26 & ViewUtils.EDGE_TO_EDGE_FLAGS)) {
                configuration3.screenLayout |= i26 & ViewUtils.EDGE_TO_EDGE_FLAGS;
            }
            if (i6 >= 26) {
                m.a(configuration, configuration2, configuration3);
            }
            int i27 = configuration.uiMode & 15;
            int i28 = configuration2.uiMode;
            if (i27 != (i28 & 15)) {
                configuration3.uiMode |= i28 & 15;
            }
            int i29 = configuration.uiMode & 48;
            int i30 = configuration2.uiMode;
            if (i29 != (i30 & 48)) {
                configuration3.uiMode |= i30 & 48;
            }
            int i31 = configuration.screenWidthDp;
            int i32 = configuration2.screenWidthDp;
            if (i31 != i32) {
                configuration3.screenWidthDp = i32;
            }
            int i33 = configuration.screenHeightDp;
            int i34 = configuration2.screenHeightDp;
            if (i33 != i34) {
                configuration3.screenHeightDp = i34;
            }
            int i35 = configuration.smallestScreenWidthDp;
            int i36 = configuration2.smallestScreenWidthDp;
            if (i35 != i36) {
                configuration3.smallestScreenWidthDp = i36;
            }
            j.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    @Override // androidx.appcompat.app.c
    public void A(Bundle bundle) {
        l0();
    }

    public final boolean A0(PanelFeatureState panelFeatureState) {
        Resources.Theme themeNewTheme;
        Context context = this.n;
        int i2 = panelFeatureState.a;
        if ((i2 == 0 || i2 == 108) && this.v != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                cx cxVar = new cx(context, 0);
                cxVar.getTheme().setTo(themeNewTheme);
                context = cxVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.setCallback(this);
        panelFeatureState.c(eVar);
        return true;
    }

    @Override // androidx.appcompat.app.c
    public void B() {
        androidx.appcompat.app.a aVarS = s();
        if (aVarS != null) {
            aVarS.t(true);
        }
    }

    public final void B0(int i2) {
        this.e0 = (1 << i2) | this.e0;
        if (this.d0) {
            return;
        }
        tl2.j0(this.p.getDecorView(), this.f0);
        this.d0 = true;
    }

    @Override // androidx.appcompat.app.c
    public void C(Bundle bundle) {
    }

    public boolean C0() {
        return this.D;
    }

    @Override // androidx.appcompat.app.c
    public void D() throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        U(true, false);
    }

    public int D0(Context context, int i2) {
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return s0(context).c();
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    return r0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i2;
    }

    @Override // androidx.appcompat.app.c
    public void E() {
        androidx.appcompat.app.a aVarS = s();
        if (aVarS != null) {
            aVarS.t(false);
        }
    }

    public boolean E0() {
        boolean z = this.S;
        this.S = false;
        PanelFeatureState panelFeatureStateU0 = u0(0, false);
        if (panelFeatureStateU0 != null && panelFeatureStateU0.o) {
            if (!z) {
                d0(panelFeatureStateU0, true);
            }
            return true;
        }
        f2 f2Var = this.y;
        if (f2Var != null) {
            f2Var.a();
            return true;
        }
        androidx.appcompat.app.a aVarS = s();
        return aVarS != null && aVarS.h();
    }

    public boolean F0(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            this.S = (keyEvent.getFlags() & 128) != 0;
        } else if (i2 == 82) {
            G0(0, keyEvent);
            return true;
        }
        return false;
    }

    public final boolean G0(int i2, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState panelFeatureStateU0 = u0(i2, true);
        if (panelFeatureStateU0.o) {
            return false;
        }
        return Q0(panelFeatureStateU0, keyEvent);
    }

    @Override // androidx.appcompat.app.c
    public boolean H(int i2) {
        int iS0 = S0(i2);
        if (this.O && iS0 == 108) {
            return false;
        }
        if (this.K && iS0 == 1) {
            this.K = false;
        }
        if (iS0 == 1) {
            Z0();
            this.O = true;
            return true;
        }
        if (iS0 == 2) {
            Z0();
            this.I = true;
            return true;
        }
        if (iS0 == 5) {
            Z0();
            this.J = true;
            return true;
        }
        if (iS0 == 10) {
            Z0();
            this.M = true;
            return true;
        }
        if (iS0 == 108) {
            Z0();
            this.K = true;
            return true;
        }
        if (iS0 != 109) {
            return this.p.requestFeature(iS0);
        }
        Z0();
        this.L = true;
        return true;
    }

    public boolean H0(int i2, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarS = s();
        if (aVarS != null && aVarS.o(i2, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.R;
        if (panelFeatureState != null && P0(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.R;
            if (panelFeatureState2 != null) {
                panelFeatureState2.n = true;
            }
            return true;
        }
        if (this.R == null) {
            PanelFeatureState panelFeatureStateU0 = u0(0, true);
            Q0(panelFeatureStateU0, keyEvent);
            boolean zP0 = P0(panelFeatureStateU0, keyEvent.getKeyCode(), keyEvent, 1);
            panelFeatureStateU0.m = false;
            if (zP0) {
                return true;
            }
        }
        return false;
    }

    public boolean I0(int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            if (i2 == 82) {
                J0(0, keyEvent);
                return true;
            }
        } else if (E0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.c
    public void J(int i2) {
        l0();
        ViewGroup viewGroup = (ViewGroup) this.F.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.n).inflate(i2, viewGroup);
        this.q.c(this.p.getCallback());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean J0(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            f2 r0 = r4.y
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            r0 = 1
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState r2 = r4.u0(r5, r0)
            if (r5 != 0) goto L43
            f00 r5 = r4.v
            if (r5 == 0) goto L43
            boolean r5 = r5.d()
            if (r5 == 0) goto L43
            android.content.Context r5 = r4.n
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
            boolean r5 = r5.hasPermanentMenuKey()
            if (r5 != 0) goto L43
            f00 r5 = r4.v
            boolean r5 = r5.b()
            if (r5 != 0) goto L3c
            boolean r5 = r4.V
            if (r5 != 0) goto L60
            boolean r5 = r4.Q0(r2, r6)
            if (r5 == 0) goto L60
            f00 r5 = r4.v
            boolean r0 = r5.g()
            goto L66
        L3c:
            f00 r5 = r4.v
            boolean r0 = r5.f()
            goto L66
        L43:
            boolean r5 = r2.o
            if (r5 != 0) goto L62
            boolean r3 = r2.n
            if (r3 == 0) goto L4c
            goto L62
        L4c:
            boolean r5 = r2.m
            if (r5 == 0) goto L60
            boolean r5 = r2.r
            if (r5 == 0) goto L5c
            r2.m = r1
            boolean r5 = r4.Q0(r2, r6)
            if (r5 == 0) goto L60
        L5c:
            r4.N0(r2, r6)
            goto L66
        L60:
            r0 = r1
            goto L66
        L62:
            r4.d0(r2, r0)
            r0 = r5
        L66:
            if (r0 == 0) goto L7b
            android.content.Context r5 = r4.n
            android.content.Context r5 = r5.getApplicationContext()
            java.lang.String r6 = "audio"
            java.lang.Object r5 = r5.getSystemService(r6)
            android.media.AudioManager r5 = (android.media.AudioManager) r5
            if (r5 == 0) goto L7b
            r5.playSoundEffect(r1)
        L7b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.J0(int, android.view.KeyEvent):boolean");
    }

    @Override // androidx.appcompat.app.c
    public void K(View view) {
        l0();
        ViewGroup viewGroup = (ViewGroup) this.F.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.q.c(this.p.getCallback());
    }

    public void K0(int i2) {
        androidx.appcompat.app.a aVarS;
        if (i2 != 108 || (aVarS = s()) == null) {
            return;
        }
        aVarS.i(true);
    }

    @Override // androidx.appcompat.app.c
    public void L(View view, ViewGroup.LayoutParams layoutParams) {
        l0();
        ViewGroup viewGroup = (ViewGroup) this.F.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.q.c(this.p.getCallback());
    }

    public void L0(int i2) {
        if (i2 == 108) {
            androidx.appcompat.app.a aVarS = s();
            if (aVarS != null) {
                aVarS.i(false);
                return;
            }
            return;
        }
        if (i2 == 0) {
            PanelFeatureState panelFeatureStateU0 = u0(i2, true);
            if (panelFeatureStateU0.o) {
                d0(panelFeatureStateU0, false);
            }
        }
    }

    public void M0(ViewGroup viewGroup) {
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // androidx.appcompat.app.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void N(android.window.OnBackInvokedDispatcher r3) {
        /*
            r2 = this;
            super.N(r3)
            android.window.OnBackInvokedDispatcher r0 = r2.l0
            if (r0 == 0) goto L11
            android.window.OnBackInvokedCallback r1 = r2.m0
            if (r1 == 0) goto L11
            androidx.appcompat.app.AppCompatDelegateImpl.n.c(r0, r1)
            r0 = 0
            r2.m0 = r0
        L11:
            if (r3 != 0) goto L2c
            java.lang.Object r0 = r2.m
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L2c
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L2c
            java.lang.Object r3 = r2.m
            android.app.Activity r3 = (android.app.Activity) r3
            android.window.OnBackInvokedDispatcher r3 = androidx.appcompat.app.AppCompatDelegateImpl.n.a(r3)
            r2.l0 = r3
            goto L2e
        L2c:
            r2.l0 = r3
        L2e:
            r2.d1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.N(android.window.OnBackInvokedDispatcher):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N0(androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState r12, android.view.KeyEvent r13) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.N0(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState, android.view.KeyEvent):void");
    }

    @Override // androidx.appcompat.app.c
    public void O(Toolbar toolbar) {
        if (this.m instanceof Activity) {
            androidx.appcompat.app.a aVarS = s();
            if (aVarS instanceof androidx.appcompat.app.f) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.t = null;
            if (aVarS != null) {
                aVarS.n();
            }
            this.s = null;
            if (toolbar != null) {
                androidx.appcompat.app.e eVar = new androidx.appcompat.app.e(toolbar, v0(), this.q);
                this.s = eVar;
                this.q.e(eVar.c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.q.e(null);
            }
            u();
        }
    }

    public final androidx.appcompat.app.a O0() {
        return this.s;
    }

    @Override // androidx.appcompat.app.c
    public void P(int i2) {
        this.Y = i2;
    }

    public final boolean P0(PanelFeatureState panelFeatureState, int i2, KeyEvent keyEvent, int i3) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.m || Q0(panelFeatureState, keyEvent)) && (eVar = panelFeatureState.j) != null) {
            zPerformShortcut = eVar.performShortcut(i2, keyEvent, i3);
        }
        if (zPerformShortcut && (i3 & 1) == 0 && this.v == null) {
            d0(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    @Override // androidx.appcompat.app.c
    public final void Q(CharSequence charSequence) {
        this.u = charSequence;
        f00 f00Var = this.v;
        if (f00Var != null) {
            f00Var.setWindowTitle(charSequence);
            return;
        }
        if (O0() != null) {
            O0().u(charSequence);
            return;
        }
        TextView textView = this.G;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final boolean Q0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        f00 f00Var;
        f00 f00Var2;
        f00 f00Var3;
        if (this.V) {
            return false;
        }
        if (panelFeatureState.m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.R;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            d0(panelFeatureState2, false);
        }
        Window.Callback callbackW0 = w0();
        if (callbackW0 != null) {
            panelFeatureState.i = callbackW0.onCreatePanelView(panelFeatureState.a);
        }
        int i2 = panelFeatureState.a;
        boolean z = i2 == 0 || i2 == 108;
        if (z && (f00Var3 = this.v) != null) {
            f00Var3.c();
        }
        if (panelFeatureState.i == null && (!z || !(O0() instanceof androidx.appcompat.app.e))) {
            androidx.appcompat.view.menu.e eVar = panelFeatureState.j;
            if (eVar == null || panelFeatureState.r) {
                if (eVar == null && (!A0(panelFeatureState) || panelFeatureState.j == null)) {
                    return false;
                }
                if (z && this.v != null) {
                    if (this.w == null) {
                        this.w = new h();
                    }
                    this.v.a(panelFeatureState.j, this.w);
                }
                panelFeatureState.j.stopDispatchingItemsChanged();
                if (!callbackW0.onCreatePanelMenu(panelFeatureState.a, panelFeatureState.j)) {
                    panelFeatureState.c(null);
                    if (z && (f00Var = this.v) != null) {
                        f00Var.a(null, this.w);
                    }
                    return false;
                }
                panelFeatureState.r = false;
            }
            panelFeatureState.j.stopDispatchingItemsChanged();
            Bundle bundle = panelFeatureState.s;
            if (bundle != null) {
                panelFeatureState.j.restoreActionViewStates(bundle);
                panelFeatureState.s = null;
            }
            if (!callbackW0.onPreparePanel(0, panelFeatureState.i, panelFeatureState.j)) {
                if (z && (f00Var2 = this.v) != null) {
                    f00Var2.a(null, this.w);
                }
                panelFeatureState.j.startDispatchingItemsChanged();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.p = z2;
            panelFeatureState.j.setQwertyMode(z2);
            panelFeatureState.j.startDispatchingItemsChanged();
        }
        panelFeatureState.m = true;
        panelFeatureState.n = false;
        this.R = panelFeatureState;
        return true;
    }

    @Override // androidx.appcompat.app.c
    public f2 R(f2.a aVar) {
        s6 s6Var;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        f2 f2Var = this.y;
        if (f2Var != null) {
            f2Var.a();
        }
        i iVar = new i(aVar);
        androidx.appcompat.app.a aVarS = s();
        if (aVarS != null) {
            f2 f2VarV = aVarS.v(iVar);
            this.y = f2VarV;
            if (f2VarV != null && (s6Var = this.r) != null) {
                s6Var.onSupportActionModeStarted(f2VarV);
            }
        }
        if (this.y == null) {
            this.y = Y0(iVar);
        }
        d1();
        return this.y;
    }

    public final void R0(boolean z) {
        f00 f00Var = this.v;
        if (f00Var == null || !f00Var.d() || (ViewConfiguration.get(this.n).hasPermanentMenuKey() && !this.v.e())) {
            PanelFeatureState panelFeatureStateU0 = u0(0, true);
            panelFeatureStateU0.q = true;
            d0(panelFeatureStateU0, false);
            N0(panelFeatureStateU0, null);
            return;
        }
        Window.Callback callbackW0 = w0();
        if (this.v.b() && z) {
            this.v.f();
            if (this.V) {
                return;
            }
            callbackW0.onPanelClosed(108, u0(0, true).j);
            return;
        }
        if (callbackW0 == null || this.V) {
            return;
        }
        if (this.d0 && (this.e0 & 1) != 0) {
            this.p.getDecorView().removeCallbacks(this.f0);
            this.f0.run();
        }
        PanelFeatureState panelFeatureStateU02 = u0(0, true);
        androidx.appcompat.view.menu.e eVar = panelFeatureStateU02.j;
        if (eVar == null || panelFeatureStateU02.r || !callbackW0.onPreparePanel(0, panelFeatureStateU02.i, eVar)) {
            return;
        }
        callbackW0.onMenuOpened(108, panelFeatureStateU02.j);
        this.v.g();
    }

    public final int S0(int i2) {
        if (i2 == 8) {
            return 108;
        }
        if (i2 == 9) {
            return 109;
        }
        return i2;
    }

    public final boolean T(boolean z) {
        return U(z, true);
    }

    public void T0(Configuration configuration, i31 i31Var) {
        l.d(configuration, i31Var);
    }

    public final boolean U(boolean z, boolean z2) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        if (this.V) {
            return false;
        }
        int iY = Y();
        int iD0 = D0(this.n, iY);
        i31 i31VarX = Build.VERSION.SDK_INT < 33 ? X(this.n) : null;
        if (!z2 && i31VarX != null) {
            i31VarX = t0(this.n.getResources().getConfiguration());
        }
        boolean zC1 = c1(iD0, i31VarX, z);
        if (iY == 0) {
            s0(this.n).e();
        } else {
            q qVar = this.b0;
            if (qVar != null) {
                qVar.a();
            }
        }
        if (iY == 3) {
            r0(this.n).e();
        } else {
            q qVar2 = this.c0;
            if (qVar2 != null) {
                qVar2.a();
            }
        }
        return zC1;
    }

    public void U0(i31 i31Var) {
        l.c(i31Var);
    }

    public final void V() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.F.findViewById(R.id.content);
        View decorView = this.p.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.n.obtainStyledAttributes(R$styleable.AppCompatTheme);
        typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedWidthMajor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedWidthMinor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedHeightMajor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedHeightMinor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    public final boolean V0() {
        ViewGroup viewGroup;
        return this.E && (viewGroup = this.F) != null && tl2.V(viewGroup);
    }

    public final void W(Window window) {
        if (this.p != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof o) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        o oVar = new o(callback);
        this.q = oVar;
        window.setCallback(oVar);
        me2 me2VarU = me2.u(this.n, null, p0);
        Drawable drawableH = me2VarU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        me2VarU.w();
        this.p = window;
        if (Build.VERSION.SDK_INT < 33 || this.l0 != null) {
            return;
        }
        N(null);
    }

    public final boolean W0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.p.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || tl2.U((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    public i31 X(Context context) {
        i31 i31VarR;
        if (Build.VERSION.SDK_INT >= 33 || (i31VarR = androidx.appcompat.app.c.r()) == null) {
            return null;
        }
        i31 i31VarT0 = t0(context.getApplicationContext().getResources().getConfiguration());
        i31 i31VarB = l31.b(i31VarR, i31VarT0);
        return i31VarB.e() ? i31VarT0 : i31VarB;
    }

    public boolean X0() {
        if (this.l0 == null) {
            return false;
        }
        PanelFeatureState panelFeatureStateU0 = u0(0, false);
        return (panelFeatureStateU0 != null && panelFeatureStateU0.o) || this.y != null;
    }

    public final int Y() {
        int i2 = this.X;
        return i2 != -100 ? i2 : androidx.appcompat.app.c.m();
    }

    public f2 Y0(f2.a aVar) {
        f2 f2VarOnWindowStartingSupportActionMode;
        Context cxVar;
        s6 s6Var;
        k0();
        f2 f2Var = this.y;
        if (f2Var != null) {
            f2Var.a();
        }
        if (!(aVar instanceof i)) {
            aVar = new i(aVar);
        }
        s6 s6Var2 = this.r;
        if (s6Var2 == null || this.V) {
            f2VarOnWindowStartingSupportActionMode = null;
        } else {
            try {
                f2VarOnWindowStartingSupportActionMode = s6Var2.onWindowStartingSupportActionMode(aVar);
            } catch (AbstractMethodError unused) {
            }
        }
        if (f2VarOnWindowStartingSupportActionMode != null) {
            this.y = f2VarOnWindowStartingSupportActionMode;
        } else {
            if (this.z == null) {
                if (this.N) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.n.getTheme();
                    theme.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.n.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        cxVar = new cx(this.n, 0);
                        cxVar.getTheme().setTo(themeNewTheme);
                    } else {
                        cxVar = this.n;
                    }
                    this.z = new ActionBarContextView(cxVar);
                    PopupWindow popupWindow = new PopupWindow(cxVar, (AttributeSet) null, R$attr.actionModePopupWindowStyle);
                    this.A = popupWindow;
                    dn1.b(popupWindow, 2);
                    this.A.setContentView(this.z);
                    this.A.setWidth(-1);
                    cxVar.getTheme().resolveAttribute(R$attr.actionBarSize, typedValue, true);
                    this.z.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, cxVar.getResources().getDisplayMetrics()));
                    this.A.setHeight(-2);
                    this.B = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.F.findViewById(R$id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(p0()));
                        this.z = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.z != null) {
                k0();
                this.z.k();
                m62 m62Var = new m62(this.z.getContext(), this.z, aVar, this.A == null);
                if (aVar.c(m62Var, m62Var.c())) {
                    m62Var.i();
                    this.z.h(m62Var);
                    this.y = m62Var;
                    if (V0()) {
                        this.z.setAlpha(0.0f);
                        sm2 sm2VarB = tl2.e(this.z).b(1.0f);
                        this.C = sm2VarB;
                        sm2VarB.h(new e());
                    } else {
                        this.z.setAlpha(1.0f);
                        this.z.setVisibility(0);
                        if (this.z.getParent() instanceof View) {
                            tl2.o0((View) this.z.getParent());
                        }
                    }
                    if (this.A != null) {
                        this.p.getDecorView().post(this.B);
                    }
                } else {
                    this.y = null;
                }
            }
        }
        f2 f2Var2 = this.y;
        if (f2Var2 != null && (s6Var = this.r) != null) {
            s6Var.onSupportActionModeStarted(f2Var2);
        }
        d1();
        return this.y;
    }

    public void Z(int i2, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i2 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.Q;
                if (i2 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i2];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.o) && !this.V) {
            this.q.d(this.p.getCallback(), i2, menu);
        }
    }

    public final void Z0() {
        if (this.E) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public void a0(androidx.appcompat.view.menu.e eVar) {
        if (this.P) {
            return;
        }
        this.P = true;
        this.v.i();
        Window.Callback callbackW0 = w0();
        if (callbackW0 != null && !this.V) {
            callbackW0.onPanelClosed(108, eVar);
        }
        this.P = false;
    }

    public final AppCompatActivity a1() {
        for (Context baseContext = this.n; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    public final void b0() {
        q qVar = this.b0;
        if (qVar != null) {
            qVar.a();
        }
        q qVar2 = this.c0;
        if (qVar2 != null) {
            qVar2.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b1(Configuration configuration) {
        Activity activity = (Activity) this.m;
        if (activity instanceof LifecycleOwner) {
            if (((LifecycleOwner) activity).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.U || this.V) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    @Override // androidx.appcompat.app.c
    public void c(View view, ViewGroup.LayoutParams layoutParams) {
        l0();
        ((ViewGroup) this.F.findViewById(R.id.content)).addView(view, layoutParams);
        this.q.c(this.p.getCallback());
    }

    public void c0(int i2) {
        d0(u0(i2, true), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c1(int r9, defpackage.i31 r10, boolean r11) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, android.content.pm.PackageManager.NameNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            r8 = this;
            android.content.Context r1 = r8.n
            r4 = 0
            r5 = 0
            r0 = r8
            r2 = r9
            r3 = r10
            android.content.res.Configuration r0 = r0.e0(r1, r2, r3, r4, r5)
            android.content.Context r1 = r8.n
            int r1 = r8.q0(r1)
            android.content.res.Configuration r2 = r8.W
            if (r2 != 0) goto L1f
            android.content.Context r2 = r8.n
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
        L1f:
            int r3 = r2.uiMode
            r3 = r3 & 48
            int r4 = r0.uiMode
            r4 = r4 & 48
            i31 r2 = r8.t0(r2)
            r5 = 0
            if (r10 != 0) goto L30
            r0 = r5
            goto L34
        L30:
            i31 r0 = r8.t0(r0)
        L34:
            r6 = 0
            if (r3 == r4) goto L3a
            r3 = 512(0x200, float:7.175E-43)
            goto L3b
        L3a:
            r3 = r6
        L3b:
            if (r0 == 0) goto L45
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L45
            r3 = r3 | 8196(0x2004, float:1.1485E-41)
        L45:
            int r2 = ~r1
            r2 = r2 & r3
            r7 = 1
            if (r2 == 0) goto L6f
            if (r11 == 0) goto L6f
            boolean r11 = r8.T
            if (r11 == 0) goto L6f
            boolean r11 = androidx.appcompat.app.AppCompatDelegateImpl.q0
            if (r11 != 0) goto L58
            boolean r11 = r8.U
            if (r11 == 0) goto L6f
        L58:
            java.lang.Object r11 = r8.m
            boolean r2 = r11 instanceof android.app.Activity
            if (r2 == 0) goto L6f
            android.app.Activity r11 = (android.app.Activity) r11
            boolean r11 = r11.isChild()
            if (r11 != 0) goto L6f
            java.lang.Object r11 = r8.m
            android.app.Activity r11 = (android.app.Activity) r11
            defpackage.l2.p(r11)
            r11 = r7
            goto L70
        L6f:
            r11 = r6
        L70:
            if (r11 != 0) goto L7d
            if (r3 == 0) goto L7d
            r11 = r3 & r1
            if (r11 != r3) goto L79
            r6 = r7
        L79:
            r8.e1(r4, r0, r6, r5)
            goto L7e
        L7d:
            r7 = r11
        L7e:
            if (r7 == 0) goto L9a
            java.lang.Object r11 = r8.m
            boolean r1 = r11 instanceof androidx.appcompat.app.AppCompatActivity
            if (r1 == 0) goto L9a
            r1 = r3 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L8f
            androidx.appcompat.app.AppCompatActivity r11 = (androidx.appcompat.app.AppCompatActivity) r11
            r11.onNightModeChanged(r9)
        L8f:
            r9 = r3 & 4
            if (r9 == 0) goto L9a
            java.lang.Object r9 = r8.m
            androidx.appcompat.app.AppCompatActivity r9 = (androidx.appcompat.app.AppCompatActivity) r9
            r9.onLocalesChanged(r10)
        L9a:
            if (r7 == 0) goto Laf
            if (r0 == 0) goto Laf
            android.content.Context r9 = r8.n
            android.content.res.Resources r9 = r9.getResources()
            android.content.res.Configuration r9 = r9.getConfiguration()
            i31 r9 = r8.t0(r9)
            r8.U0(r9)
        Laf:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.c1(int, i31, boolean):boolean");
    }

    @Override // androidx.appcompat.app.c
    public boolean d() {
        return T(true);
    }

    public void d0(PanelFeatureState panelFeatureState, boolean z) {
        ViewGroup viewGroup;
        f00 f00Var;
        if (z && panelFeatureState.a == 0 && (f00Var = this.v) != null && f00Var.b()) {
            a0(panelFeatureState.j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.n.getSystemService("window");
        if (windowManager != null && panelFeatureState.o && (viewGroup = panelFeatureState.g) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                Z(panelFeatureState.a, panelFeatureState, null);
            }
        }
        panelFeatureState.m = false;
        panelFeatureState.n = false;
        panelFeatureState.o = false;
        panelFeatureState.h = null;
        panelFeatureState.q = true;
        if (this.R == panelFeatureState) {
            this.R = null;
        }
        if (panelFeatureState.a == 0) {
            d1();
        }
    }

    public void d1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zX0 = X0();
            if (zX0 && this.m0 == null) {
                this.m0 = n.b(this.l0, this);
            } else {
                if (zX0 || (onBackInvokedCallback = this.m0) == null) {
                    return;
                }
                n.c(this.l0, onBackInvokedCallback);
            }
        }
    }

    public final Configuration e0(Context context, int i2, i31 i31Var, Configuration configuration, boolean z) {
        int i3 = i2 != 1 ? i2 != 2 ? z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        if (i31Var != null) {
            T0(configuration2, i31Var);
        }
        return configuration2;
    }

    public final void e1(int i2, i31 i31Var, boolean z, Configuration configuration) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Resources resources = this.n.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i2 | (resources.getConfiguration().uiMode & (-49));
        if (i31Var != null) {
            T0(configuration2, i31Var);
        }
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            hy1.a(resources);
        }
        int i3 = this.Y;
        if (i3 != 0) {
            this.n.setTheme(i3);
            this.n.getTheme().applyStyle(this.Y, true);
        }
        if (z && (this.m instanceof Activity)) {
            b1(configuration2);
        }
    }

    public final ViewGroup f0() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.n.obtainStyledAttributes(R$styleable.AppCompatTheme);
        if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowActionBar)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowNoTitle, false)) {
            H(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionBar, false)) {
            H(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            H(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            H(10);
        }
        this.N = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        m0();
        this.p.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.n);
        if (this.O) {
            viewGroup = this.M ? (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.N) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_dialog_title_material, (ViewGroup) null);
            this.L = false;
            this.K = false;
        } else if (this.K) {
            TypedValue typedValue = new TypedValue();
            this.n.getTheme().resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new cx(this.n, typedValue.resourceId) : this.n).inflate(R$layout.abc_screen_toolbar, (ViewGroup) null);
            f00 f00Var = (f00) viewGroup.findViewById(R$id.decor_content_parent);
            this.v = f00Var;
            f00Var.setWindowCallback(w0());
            if (this.L) {
                this.v.h(109);
            }
            if (this.I) {
                this.v.h(2);
            }
            if (this.J) {
                this.v.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.K + ", windowActionBarOverlay: " + this.L + ", android:windowIsFloating: " + this.N + ", windowActionModeOverlay: " + this.M + ", windowNoTitle: " + this.O + " }");
        }
        tl2.G0(viewGroup, new b());
        if (this.v == null) {
            this.G = (TextView) viewGroup.findViewById(R$id.title);
        }
        fn2.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R$id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.p.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.p.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    public final int f1(vo2 vo2Var, Rect rect) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        boolean z2;
        int iM = vo2Var != null ? vo2Var.m() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.z;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.z.getLayoutParams();
            if (this.z.isShown()) {
                if (this.h0 == null) {
                    this.h0 = new Rect();
                    this.i0 = new Rect();
                }
                Rect rect2 = this.h0;
                Rect rect3 = this.i0;
                if (vo2Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(vo2Var.k(), vo2Var.m(), vo2Var.l(), vo2Var.j());
                }
                fn2.a(this.F, rect2, rect3);
                int i2 = rect2.top;
                int i3 = rect2.left;
                int i4 = rect2.right;
                vo2 vo2VarI = tl2.I(this.F);
                int iK = vo2VarI == null ? 0 : vo2VarI.k();
                int iL = vo2VarI == null ? 0 : vo2VarI.l();
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 <= 0 || this.H != null) {
                    View view = this.H;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != iK || marginLayoutParams2.rightMargin != iL) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = iK;
                            marginLayoutParams2.rightMargin = iL;
                            this.H.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.n);
                    this.H = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iK;
                    layoutParams.rightMargin = iL;
                    this.F.addView(this.H, -1, layoutParams);
                }
                View view3 = this.H;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    g1(this.H);
                }
                if (!this.M && z) {
                    iM = 0;
                }
                z = z;
                z = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z = false;
            }
            if (z) {
                this.z.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.H;
        if (view4 != null) {
            view4.setVisibility(z ? 0 : 8);
        }
        return iM;
    }

    @Override // androidx.appcompat.app.c
    public Context g(Context context) {
        this.T = true;
        int iD0 = D0(context, Y());
        if (androidx.appcompat.app.c.v(context)) {
            androidx.appcompat.app.c.S(context);
        }
        i31 i31VarX = X(context);
        if (r0 && (context instanceof ContextThemeWrapper)) {
            try {
                s.a((ContextThemeWrapper) context, e0(context, iD0, i31VarX, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof cx) {
            try {
                ((cx) context).a(e0(context, iD0, i31VarX, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!q0) {
            return super.g(context);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = j.a(context, configuration).getResources().getConfiguration();
        Configuration configuration3 = context.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationE0 = e0(context, iD0, i31VarX, !configuration2.equals(configuration3) ? o0(configuration2, configuration3) : null, true);
        cx cxVar = new cx(context, R$style.Theme_AppCompat_Empty);
        cxVar.a(configurationE0);
        try {
            if (context.getTheme() != null) {
                ey1.f.a(cxVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.g(cxVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View g0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        boolean zW0 = false;
        if (this.j0 == null) {
            String string = this.n.obtainStyledAttributes(R$styleable.AppCompatTheme).getString(R$styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                this.j0 = new w7();
            } else {
                try {
                    this.j0 = (w7) this.n.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable unused) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to instantiate custom view inflater ");
                    sb.append(string);
                    sb.append(". Falling back to default.");
                    this.j0 = new w7();
                }
            }
        }
        boolean z2 = o0;
        if (z2) {
            if (this.k0 == null) {
                this.k0 = new x01();
            }
            if (this.k0.a(attributeSet)) {
                z = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zW0 = W0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zW0 = true;
                }
                z = zW0;
            }
        } else {
            z = zW0;
        }
        return this.j0.createView(view, str, context, attributeSet, z, z2, true, pk2.d());
    }

    public final void g1(View view) {
        view.setBackgroundColor((tl2.N(view) & Segment.SIZE) != 0 ? yw.b(this.n, R$color.abc_decor_view_status_guard_light) : yw.b(this.n, R$color.abc_decor_view_status_guard));
    }

    public void h0() {
        androidx.appcompat.view.menu.e eVar;
        f00 f00Var = this.v;
        if (f00Var != null) {
            f00Var.i();
        }
        if (this.A != null) {
            this.p.getDecorView().removeCallbacks(this.B);
            if (this.A.isShowing()) {
                try {
                    this.A.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.A = null;
        }
        k0();
        PanelFeatureState panelFeatureStateU0 = u0(0, false);
        if (panelFeatureStateU0 == null || (eVar = panelFeatureStateU0.j) == null) {
            return;
        }
        eVar.close();
    }

    public boolean i0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.m;
        if (((obj instanceof uz0.a) || (obj instanceof f7)) && (decorView = this.p.getDecorView()) != null && uz0.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.q.b(this.p.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? F0(keyCode, keyEvent) : I0(keyCode, keyEvent);
    }

    @Override // androidx.appcompat.app.c
    public View j(int i2) {
        l0();
        return this.p.findViewById(i2);
    }

    public void j0(int i2) {
        PanelFeatureState panelFeatureStateU0;
        PanelFeatureState panelFeatureStateU02 = u0(i2, true);
        if (panelFeatureStateU02.j != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateU02.j.saveActionViewStates(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateU02.s = bundle;
            }
            panelFeatureStateU02.j.stopDispatchingItemsChanged();
            panelFeatureStateU02.j.clear();
        }
        panelFeatureStateU02.r = true;
        panelFeatureStateU02.q = true;
        if ((i2 != 108 && i2 != 0) || this.v == null || (panelFeatureStateU0 = u0(0, false)) == null) {
            return;
        }
        panelFeatureStateU0.m = false;
        Q0(panelFeatureStateU0, null);
    }

    public void k0() {
        sm2 sm2Var = this.C;
        if (sm2Var != null) {
            sm2Var.c();
        }
    }

    @Override // androidx.appcompat.app.c
    public Context l() {
        return this.n;
    }

    public final void l0() {
        if (this.E) {
            return;
        }
        this.F = f0();
        CharSequence charSequenceV0 = v0();
        if (!TextUtils.isEmpty(charSequenceV0)) {
            f00 f00Var = this.v;
            if (f00Var != null) {
                f00Var.setWindowTitle(charSequenceV0);
            } else if (O0() != null) {
                O0().u(charSequenceV0);
            } else {
                TextView textView = this.G;
                if (textView != null) {
                    textView.setText(charSequenceV0);
                }
            }
        }
        V();
        M0(this.F);
        this.E = true;
        PanelFeatureState panelFeatureStateU0 = u0(0, false);
        if (this.V) {
            return;
        }
        if (panelFeatureStateU0 == null || panelFeatureStateU0.j == null) {
            B0(108);
        }
    }

    public final void m0() {
        if (this.p == null) {
            Object obj = this.m;
            if (obj instanceof Activity) {
                W(((Activity) obj).getWindow());
            }
        }
        if (this.p == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    @Override // androidx.appcompat.app.c
    public final c2 n() {
        return new f();
    }

    public PanelFeatureState n0(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.Q;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i2];
            if (panelFeatureState != null && panelFeatureState.j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.c
    public int o() {
        return this.X;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return g0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean onMenuItemSelected(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        PanelFeatureState panelFeatureStateN0;
        Window.Callback callbackW0 = w0();
        if (callbackW0 == null || this.V || (panelFeatureStateN0 = n0(eVar.getRootMenu())) == null) {
            return false;
        }
        return callbackW0.onMenuItemSelected(panelFeatureStateN0.a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void onMenuModeChange(androidx.appcompat.view.menu.e eVar) {
        R0(true);
    }

    public final Context p0() {
        androidx.appcompat.app.a aVarS = s();
        Context contextK = aVarS != null ? aVarS.k() : null;
        return contextK == null ? this.n : contextK;
    }

    @Override // androidx.appcompat.app.c
    public MenuInflater q() {
        if (this.t == null) {
            x0();
            androidx.appcompat.app.a aVar = this.s;
            this.t = new t82(aVar != null ? aVar.k() : this.n);
        }
        return this.t;
    }

    public final int q0(Context context) throws PackageManager.NameNotFoundException {
        if (!this.a0 && (this.m instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.m.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.Z = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                this.Z = 0;
            }
        }
        this.a0 = true;
        return this.Z;
    }

    public final q r0(Context context) {
        if (this.c0 == null) {
            this.c0 = new p(context);
        }
        return this.c0;
    }

    @Override // androidx.appcompat.app.c
    public androidx.appcompat.app.a s() {
        x0();
        return this.s;
    }

    public final q s0(Context context) {
        if (this.b0 == null) {
            this.b0 = new r(vg2.a(context));
        }
        return this.b0;
    }

    @Override // androidx.appcompat.app.c
    public void t() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.n);
        if (layoutInflaterFrom.getFactory() == null) {
            y01.a(layoutInflaterFrom, this);
        } else {
            boolean z = layoutInflaterFrom.getFactory2() instanceof AppCompatDelegateImpl;
        }
    }

    public i31 t0(Configuration configuration) {
        return l.b(configuration);
    }

    @Override // androidx.appcompat.app.c
    public void u() {
        if (O0() == null || s().l()) {
            return;
        }
        B0(0);
    }

    public PanelFeatureState u0(int i2, boolean z) {
        PanelFeatureState[] panelFeatureStateArr = this.Q;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i2) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i2 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.Q = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i2];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i2);
        panelFeatureStateArr[i2] = panelFeatureState2;
        return panelFeatureState2;
    }

    public final CharSequence v0() {
        Object obj = this.m;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.u;
    }

    public final Window.Callback w0() {
        return this.p.getCallback();
    }

    @Override // androidx.appcompat.app.c
    public void x(Configuration configuration) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        androidx.appcompat.app.a aVarS;
        if (this.K && this.E && (aVarS = s()) != null) {
            aVarS.m(configuration);
        }
        h7.b().g(this.n);
        this.W = new Configuration(this.n.getResources().getConfiguration());
        U(false, false);
    }

    public final void x0() {
        l0();
        if (this.K && this.s == null) {
            Object obj = this.m;
            if (obj instanceof Activity) {
                this.s = new androidx.appcompat.app.f((Activity) this.m, this.L);
            } else if (obj instanceof Dialog) {
                this.s = new androidx.appcompat.app.f((Dialog) this.m);
            }
            androidx.appcompat.app.a aVar = this.s;
            if (aVar != null) {
                aVar.r(this.g0);
            }
        }
    }

    @Override // androidx.appcompat.app.c
    public void y(Bundle bundle) {
        String strC;
        this.T = true;
        T(false);
        m0();
        Object obj = this.m;
        if (obj instanceof Activity) {
            try {
                strC = fd1.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                androidx.appcompat.app.a aVarO0 = O0();
                if (aVarO0 == null) {
                    this.g0 = true;
                } else {
                    aVarO0.r(true);
                }
            }
            androidx.appcompat.app.c.b(this);
        }
        this.W = new Configuration(this.n.getResources().getConfiguration());
        this.U = true;
    }

    public final boolean y0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.i;
        if (view != null) {
            panelFeatureState.h = view;
            return true;
        }
        if (panelFeatureState.j == null) {
            return false;
        }
        if (this.x == null) {
            this.x = new u();
        }
        View view2 = (View) panelFeatureState.a(this.x);
        panelFeatureState.h = view2;
        return view2 != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    @Override // androidx.appcompat.app.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.m
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.c.F(r3)
        L9:
            boolean r0 = r3.d0
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.p
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f0
            r0.removeCallbacks(r1)
        L18:
            r0 = 1
            r3.V = r0
            int r0 = r3.X
            r1 = -100
            if (r0 == r1) goto L45
            java.lang.Object r0 = r3.m
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L45
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L45
            e42 r0 = androidx.appcompat.app.AppCompatDelegateImpl.n0
            java.lang.Object r1 = r3.m
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.X
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L54
        L45:
            e42 r0 = androidx.appcompat.app.AppCompatDelegateImpl.n0
            java.lang.Object r1 = r3.m
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L54:
            androidx.appcompat.app.a r0 = r3.s
            if (r0 == 0) goto L5b
            r0.n()
        L5b:
            r3.b0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.z():void");
    }

    public final boolean z0(PanelFeatureState panelFeatureState) {
        panelFeatureState.d(p0());
        panelFeatureState.g = new t(panelFeatureState.l);
        panelFeatureState.c = 81;
        return true;
    }

    public AppCompatDelegateImpl(Dialog dialog, s6 s6Var) {
        this(dialog.getContext(), dialog.getWindow(), s6Var, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    public AppCompatDelegateImpl(Context context, Window window, s6 s6Var, Object obj) {
        AppCompatActivity appCompatActivityA1;
        this.C = null;
        this.D = true;
        this.X = -100;
        this.f0 = new a();
        this.n = context;
        this.r = s6Var;
        this.m = obj;
        if (this.X == -100 && (obj instanceof Dialog) && (appCompatActivityA1 = a1()) != null) {
            this.X = appCompatActivityA1.getDelegate().o();
        }
        if (this.X == -100) {
            e42 e42Var = n0;
            Integer num = (Integer) e42Var.get(obj.getClass().getName());
            if (num != null) {
                this.X = num.intValue();
                e42Var.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            W(window);
        }
        h7.h();
    }
}
