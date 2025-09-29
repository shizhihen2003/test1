package defpackage;

import android.util.FloatProperty;

/* loaded from: classes.dex */
public abstract class xe0 {
    final String mPropertyName;

    public static class a extends xe0 {
        public final /* synthetic */ FloatProperty a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, FloatProperty floatProperty) {
            super(str);
            this.a = floatProperty;
        }

        @Override // defpackage.xe0
        public float getValue(Object obj) {
            return ((Float) this.a.get(obj)).floatValue();
        }

        @Override // defpackage.xe0
        public void setValue(Object obj, float f) {
            this.a.setValue(obj, f);
        }
    }

    public xe0(String str) {
        this.mPropertyName = str;
    }

    public static <T> xe0 createFloatPropertyCompat(FloatProperty<T> floatProperty) {
        return new a(floatProperty.getName(), floatProperty);
    }

    public abstract float getValue(Object obj);

    public abstract void setValue(Object obj, float f);
}
