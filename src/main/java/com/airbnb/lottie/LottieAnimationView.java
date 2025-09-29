package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieAnimationView;
import defpackage.b61;
import defpackage.df2;
import defpackage.f61;
import defpackage.g51;
import defpackage.g61;
import defpackage.gk2;
import defpackage.i42;
import defpackage.i61;
import defpackage.kk1;
import defpackage.m61;
import defpackage.mw1;
import defpackage.oc2;
import defpackage.p01;
import defpackage.p7;
import defpackage.qo0;
import defpackage.v41;
import defpackage.vf0;
import defpackage.w41;
import defpackage.w9;
import defpackage.wz0;
import defpackage.x51;
import defpackage.z31;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final b61 s = new b61() { // from class: t41
        @Override // defpackage.b61
        public final void a(Object obj) {
            LottieAnimationView.s((Throwable) obj);
        }
    };
    public final b61 a;
    public final b61 b;
    public b61 c;
    public int d;
    public final x51 e;
    public String f;
    public int g;
    public boolean i;
    public boolean j;
    public boolean m;
    public final Set n;
    public final Set p;
    public i61 q;
    public w41 r;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public String a;
        public int b;
        public float c;
        public boolean d;
        public String e;
        public int f;
        public int g;

        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, v41 v41Var) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
            parcel.writeFloat(this.c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readString();
            this.c = parcel.readFloat();
            this.d = parcel.readInt() == 1;
            this.e = parcel.readString();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
        }
    }

    public enum a {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public static class b implements b61 {
        public final WeakReference a;

        public b(LottieAnimationView lottieAnimationView) {
            this.a = new WeakReference(lottieAnimationView);
        }

        @Override // defpackage.b61
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Throwable th) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.a.get();
            if (lottieAnimationView == null) {
                return;
            }
            if (lottieAnimationView.d != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.d);
            }
            (lottieAnimationView.c == null ? LottieAnimationView.s : lottieAnimationView.c).a(th);
        }
    }

    public static class c implements b61 {
        public final WeakReference a;

        public c(LottieAnimationView lottieAnimationView) {
            this.a = new WeakReference(lottieAnimationView);
        }

        @Override // defpackage.b61
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(w41 w41Var) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.a.get();
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setComposition(w41Var);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.a = new c(this);
        this.b = new b(this);
        this.d = 0;
        this.e = new x51();
        this.i = false;
        this.j = false;
        this.m = true;
        this.n = new HashSet();
        this.p = new HashSet();
        o(null, R$attr.lottieAnimationViewStyle);
    }

    public static /* synthetic */ void s(Throwable th) {
        if (!gk2.k(th)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        z31.d("Unable to load composition.", th);
    }

    private void setCompositionTask(i61 i61Var) {
        this.n.add(a.SET_ANIMATION);
        k();
        j();
        this.q = i61Var.d(this.a).c(this.b);
    }

    public w9 getAsyncUpdates() {
        return this.e.C();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.e.D();
    }

    public boolean getClipToCompositionBounds() {
        return this.e.F();
    }

    public w41 getComposition() {
        return this.r;
    }

    public long getDuration() {
        w41 w41Var = this.r;
        if (w41Var != null) {
            return (long) w41Var.d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.e.J();
    }

    public String getImageAssetsFolder() {
        return this.e.L();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.e.N();
    }

    public float getMaxFrame() {
        return this.e.O();
    }

    public float getMinFrame() {
        return this.e.P();
    }

    public kk1 getPerformanceTracker() {
        return this.e.Q();
    }

    public float getProgress() {
        return this.e.R();
    }

    public mw1 getRenderMode() {
        return this.e.S();
    }

    public int getRepeatCount() {
        return this.e.T();
    }

    public int getRepeatMode() {
        return this.e.U();
    }

    public float getSpeed() {
        return this.e.V();
    }

    public void i(wz0 wz0Var, Object obj, m61 m61Var) {
        this.e.p(wz0Var, obj, m61Var);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof x51) && ((x51) drawable).S() == mw1.SOFTWARE) {
            this.e.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        x51 x51Var = this.e;
        if (drawable2 == x51Var) {
            super.invalidateDrawable(x51Var);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void j() {
        i61 i61Var = this.q;
        if (i61Var != null) {
            i61Var.j(this.a);
            this.q.i(this.b);
        }
    }

    public final void k() {
        this.r = null;
        this.e.s();
    }

    public void l(boolean z) {
        this.e.x(z);
    }

    public final i61 m(final String str) {
        return isInEditMode() ? new i61(new Callable() { // from class: u41
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.q(str);
            }
        }, true) : this.m ? g51.k(getContext(), str) : g51.l(getContext(), str, null);
    }

    public final i61 n(final int i) {
        return isInEditMode() ? new i61(new Callable() { // from class: s41
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.r(i);
            }
        }, true) : this.m ? g51.t(getContext(), i) : g51.u(getContext(), i, null);
    }

    public final void o(AttributeSet attributeSet, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i, 0);
        this.m = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_rawRes);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_fileName);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_url);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_rawRes, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_fileName);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_url)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.j = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false)) {
            this.e.V0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatCount, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_speed)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_speed, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_clipToCompositionBounds)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_clipToCompositionBounds, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_defaultFontFileExtension)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_defaultFontFileExtension));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_imageAssetsFolder));
        y(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_progress, 0.0f), typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_progress));
        l(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_colorFilter)) {
            i(new wz0("**"), f61.K, new m61(new i42(p7.a(getContext(), typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_colorFilter, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_renderMode)) {
            int i2 = R$styleable.LottieAnimationView_lottie_renderMode;
            mw1 mw1Var = mw1.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i2, mw1Var.ordinal());
            if (iOrdinal >= mw1.values().length) {
                iOrdinal = mw1Var.ordinal();
            }
            setRenderMode(mw1.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_asyncUpdates)) {
            int i3 = R$styleable.LottieAnimationView_lottie_asyncUpdates;
            w9 w9Var = w9.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i3, w9Var.ordinal());
            if (iOrdinal2 >= mw1.values().length) {
                iOrdinal2 = w9Var.ordinal();
            }
            setAsyncUpdates(w9.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_useCompositionFrameRate)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_useCompositionFrameRate, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.e.Z0(Boolean.valueOf(gk2.f(getContext()) != 0.0f));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.j) {
            return;
        }
        this.e.s0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f = savedState.a;
        Set set = this.n;
        a aVar = a.SET_ANIMATION;
        if (!set.contains(aVar) && !TextUtils.isEmpty(this.f)) {
            setAnimation(this.f);
        }
        this.g = savedState.b;
        if (!this.n.contains(aVar) && (i = this.g) != 0) {
            setAnimation(i);
        }
        if (!this.n.contains(a.SET_PROGRESS)) {
            y(savedState.c, false);
        }
        if (!this.n.contains(a.PLAY_OPTION) && savedState.d) {
            u();
        }
        if (!this.n.contains(a.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.e);
        }
        if (!this.n.contains(a.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f);
        }
        if (this.n.contains(a.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.g);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.f;
        savedState.b = this.g;
        savedState.c = this.e.R();
        savedState.d = this.e.a0();
        savedState.e = this.e.L();
        savedState.f = this.e.U();
        savedState.g = this.e.T();
        return savedState;
    }

    public boolean p() {
        return this.e.Z();
    }

    public final /* synthetic */ g61 q(String str) {
        return this.m ? g51.m(getContext(), str) : g51.n(getContext(), str, null);
    }

    public final /* synthetic */ g61 r(int i) {
        return this.m ? g51.v(getContext(), i) : g51.w(getContext(), i, null);
    }

    public void setAnimation(int i) {
        this.g = i;
        this.f = null;
        setCompositionTask(n(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        w(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.m ? g51.x(getContext(), str) : g51.y(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.e.x0(z);
    }

    public void setAsyncUpdates(w9 w9Var) {
        this.e.y0(w9Var);
    }

    public void setCacheComposition(boolean z) {
        this.m = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        this.e.z0(z);
    }

    public void setComposition(w41 w41Var) {
        if (p01.a) {
            StringBuilder sb = new StringBuilder();
            sb.append("Set Composition \n");
            sb.append(w41Var);
        }
        this.e.setCallback(this);
        this.r = w41Var;
        this.i = true;
        boolean zA0 = this.e.A0(w41Var);
        this.i = false;
        if (getDrawable() != this.e || zA0) {
            if (!zA0) {
                x();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it = this.p.iterator();
            if (it.hasNext()) {
                df2.a(it.next());
                throw null;
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.e.B0(str);
    }

    public void setFailureListener(b61 b61Var) {
        this.c = b61Var;
    }

    public void setFallbackResource(int i) {
        this.d = i;
    }

    public void setFontAssetDelegate(vf0 vf0Var) {
        this.e.C0(vf0Var);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.e.D0(map);
    }

    public void setFrame(int i) {
        this.e.E0(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.e.F0(z);
    }

    public void setImageAssetDelegate(qo0 qo0Var) {
        this.e.G0(qo0Var);
    }

    public void setImageAssetsFolder(String str) {
        this.e.H0(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        j();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        j();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        j();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.e.I0(z);
    }

    public void setMaxFrame(int i) {
        this.e.J0(i);
    }

    public void setMaxProgress(float f) {
        this.e.L0(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.e.N0(str);
    }

    public void setMinFrame(int i) {
        this.e.O0(i);
    }

    public void setMinProgress(float f) {
        this.e.Q0(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.e.R0(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.e.S0(z);
    }

    public void setProgress(float f) {
        y(f, true);
    }

    public void setRenderMode(mw1 mw1Var) {
        this.e.U0(mw1Var);
    }

    public void setRepeatCount(int i) {
        this.n.add(a.SET_REPEAT_COUNT);
        this.e.V0(i);
    }

    public void setRepeatMode(int i) {
        this.n.add(a.SET_REPEAT_MODE);
        this.e.W0(i);
    }

    public void setSafeMode(boolean z) {
        this.e.X0(z);
    }

    public void setSpeed(float f) {
        this.e.Y0(f);
    }

    public void setTextDelegate(oc2 oc2Var) {
        this.e.a1(oc2Var);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.e.b1(z);
    }

    public void t() {
        this.j = false;
        this.e.r0();
    }

    public void u() {
        this.n.add(a.PLAY_OPTION);
        this.e.s0();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        x51 x51Var;
        if (!this.i && drawable == (x51Var = this.e) && x51Var.Z()) {
            t();
        } else if (!this.i && (drawable instanceof x51)) {
            x51 x51Var2 = (x51) drawable;
            if (x51Var2.Z()) {
                x51Var2.r0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void v(InputStream inputStream, String str) {
        setCompositionTask(g51.o(inputStream, str));
    }

    public void w(String str, String str2) {
        v(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public final void x() {
        boolean zP = p();
        setImageDrawable(null);
        setImageDrawable(this.e);
        if (zP) {
            this.e.v0();
        }
    }

    public final void y(float f, boolean z) {
        if (z) {
            this.n.add(a.SET_PROGRESS);
        }
        this.e.T0(f);
    }

    public void setAnimation(String str) {
        this.f = str;
        this.g = 0;
        setCompositionTask(m(str));
    }

    public void setMaxFrame(String str) {
        this.e.K0(str);
    }

    public void setMinFrame(String str) {
        this.e.P0(str);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new c(this);
        this.b = new b(this);
        this.d = 0;
        this.e = new x51();
        this.i = false;
        this.j = false;
        this.m = true;
        this.n = new HashSet();
        this.p = new HashSet();
        o(attributeSet, R$attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new c(this);
        this.b = new b(this);
        this.d = 0;
        this.e = new x51();
        this.i = false;
        this.j = false;
        this.m = true;
        this.n = new HashSet();
        this.p = new HashSet();
        o(attributeSet, i);
    }
}
