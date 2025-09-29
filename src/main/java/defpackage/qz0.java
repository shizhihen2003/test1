package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R$styleable;
import com.facebook.react.uimanager.ViewProps;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class qz0 extends pz0 {
    public String g;
    public int h = -1;
    public boolean i = false;
    public float j = Float.NaN;
    public float k = Float.NaN;
    public float l = Float.NaN;
    public float m = Float.NaN;
    public float n = Float.NaN;
    public float o = Float.NaN;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public float r = Float.NaN;
    public float s = Float.NaN;
    public float t = Float.NaN;
    public float u = Float.NaN;
    public float v = Float.NaN;
    public float w = Float.NaN;

    public static class a {
        public static SparseIntArray a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyAttribute_android_alpha, 1);
            a.append(R$styleable.KeyAttribute_android_elevation, 2);
            a.append(R$styleable.KeyAttribute_android_rotation, 4);
            a.append(R$styleable.KeyAttribute_android_rotationX, 5);
            a.append(R$styleable.KeyAttribute_android_rotationY, 6);
            a.append(R$styleable.KeyAttribute_android_transformPivotX, 19);
            a.append(R$styleable.KeyAttribute_android_transformPivotY, 20);
            a.append(R$styleable.KeyAttribute_android_scaleX, 7);
            a.append(R$styleable.KeyAttribute_transitionPathRotate, 8);
            a.append(R$styleable.KeyAttribute_transitionEasing, 9);
            a.append(R$styleable.KeyAttribute_motionTarget, 10);
            a.append(R$styleable.KeyAttribute_framePosition, 12);
            a.append(R$styleable.KeyAttribute_curveFit, 13);
            a.append(R$styleable.KeyAttribute_android_scaleY, 14);
            a.append(R$styleable.KeyAttribute_android_translationX, 15);
            a.append(R$styleable.KeyAttribute_android_translationY, 16);
            a.append(R$styleable.KeyAttribute_android_translationZ, 17);
            a.append(R$styleable.KeyAttribute_motionProgress, 18);
        }

        public static void a(qz0 qz0Var, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (a.get(index)) {
                    case 1:
                        qz0Var.j = typedArray.getFloat(index, qz0Var.j);
                        break;
                    case 2:
                        qz0Var.k = typedArray.getDimension(index, qz0Var.k);
                        break;
                    case 3:
                    case 11:
                    default:
                        StringBuilder sb = new StringBuilder();
                        sb.append("unused attribute 0x");
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(a.get(index));
                        break;
                    case 4:
                        qz0Var.l = typedArray.getFloat(index, qz0Var.l);
                        break;
                    case 5:
                        qz0Var.m = typedArray.getFloat(index, qz0Var.m);
                        break;
                    case 6:
                        qz0Var.n = typedArray.getFloat(index, qz0Var.n);
                        break;
                    case 7:
                        qz0Var.r = typedArray.getFloat(index, qz0Var.r);
                        break;
                    case 8:
                        qz0Var.q = typedArray.getFloat(index, qz0Var.q);
                        break;
                    case 9:
                        qz0Var.g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.I0) {
                            int resourceId = typedArray.getResourceId(index, qz0Var.b);
                            qz0Var.b = resourceId;
                            if (resourceId == -1) {
                                qz0Var.c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            qz0Var.c = typedArray.getString(index);
                            break;
                        } else {
                            qz0Var.b = typedArray.getResourceId(index, qz0Var.b);
                            break;
                        }
                    case 12:
                        qz0Var.a = typedArray.getInt(index, qz0Var.a);
                        break;
                    case 13:
                        qz0Var.h = typedArray.getInteger(index, qz0Var.h);
                        break;
                    case 14:
                        qz0Var.s = typedArray.getFloat(index, qz0Var.s);
                        break;
                    case 15:
                        qz0Var.t = typedArray.getDimension(index, qz0Var.t);
                        break;
                    case 16:
                        qz0Var.u = typedArray.getDimension(index, qz0Var.u);
                        break;
                    case 17:
                        qz0Var.v = typedArray.getDimension(index, qz0Var.v);
                        break;
                    case 18:
                        qz0Var.w = typedArray.getFloat(index, qz0Var.w);
                        break;
                    case 19:
                        qz0Var.o = typedArray.getDimension(index, qz0Var.o);
                        break;
                    case 20:
                        qz0Var.p = typedArray.getDimension(index, qz0Var.p);
                        break;
                }
            }
        }
    }

    public qz0() {
        this.d = 1;
        this.e = new HashMap();
    }

    public void R(String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "motionProgress":
                this.w = k(obj);
                break;
            case "transitionEasing":
                this.g = obj.toString();
                break;
            case "rotationX":
                this.m = k(obj);
                break;
            case "rotationY":
                this.n = k(obj);
                break;
            case "translationX":
                this.t = k(obj);
                break;
            case "translationY":
                this.u = k(obj);
                break;
            case "translationZ":
                this.v = k(obj);
                break;
            case "scaleX":
                this.r = k(obj);
                break;
            case "scaleY":
                this.s = k(obj);
                break;
            case "transformPivotX":
                this.o = k(obj);
                break;
            case "transformPivotY":
                this.p = k(obj);
                break;
            case "rotation":
                this.l = k(obj);
                break;
            case "elevation":
                this.k = k(obj);
                break;
            case "transitionPathRotate":
                this.q = k(obj);
                break;
            case "alpha":
                this.j = k(obj);
                break;
            case "curveFit":
                this.h = l(obj);
                break;
            case "visibility":
                this.i = j(obj);
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    @Override // defpackage.pz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.util.HashMap r7) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz0.a(java.util.HashMap):void");
    }

    @Override // defpackage.pz0
    /* renamed from: b */
    public pz0 clone() {
        return new qz0().c(this);
    }

    @Override // defpackage.pz0
    public pz0 c(pz0 pz0Var) {
        super.c(pz0Var);
        qz0 qz0Var = (qz0) pz0Var;
        this.h = qz0Var.h;
        this.i = qz0Var.i;
        this.j = qz0Var.j;
        this.k = qz0Var.k;
        this.l = qz0Var.l;
        this.m = qz0Var.m;
        this.n = qz0Var.n;
        this.o = qz0Var.o;
        this.p = qz0Var.p;
        this.q = qz0Var.q;
        this.r = qz0Var.r;
        this.s = qz0Var.s;
        this.t = qz0Var.t;
        this.u = qz0Var.u;
        this.v = qz0Var.v;
        this.w = qz0Var.w;
        return this;
    }

    @Override // defpackage.pz0
    public void d(HashSet hashSet) {
        if (!Float.isNaN(this.j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.k)) {
            hashSet.add(ViewProps.ELEVATION);
        }
        if (!Float.isNaN(this.l)) {
            hashSet.add(ViewProps.ROTATION);
        }
        if (!Float.isNaN(this.m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.r)) {
            hashSet.add(ViewProps.SCALE_X);
        }
        if (!Float.isNaN(this.s)) {
            hashSet.add(ViewProps.SCALE_Y);
        }
        if (!Float.isNaN(this.w)) {
            hashSet.add("progress");
        }
        if (this.e.size() > 0) {
            Iterator it = this.e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // defpackage.pz0
    public void e(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyAttribute));
    }

    @Override // defpackage.pz0
    public void h(HashMap map) {
        if (this.h == -1) {
            return;
        }
        if (!Float.isNaN(this.j)) {
            map.put("alpha", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.k)) {
            map.put(ViewProps.ELEVATION, Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.l)) {
            map.put(ViewProps.ROTATION, Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.m)) {
            map.put("rotationX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.n)) {
            map.put("rotationY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.o)) {
            map.put("transformPivotX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.p)) {
            map.put("transformPivotY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.t)) {
            map.put("translationX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.u)) {
            map.put("translationY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.v)) {
            map.put("translationZ", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.q)) {
            map.put("transitionPathRotate", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.r)) {
            map.put(ViewProps.SCALE_X, Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.s)) {
            map.put(ViewProps.SCALE_Y, Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.w)) {
            map.put("progress", Integer.valueOf(this.h));
        }
        if (this.e.size() > 0) {
            Iterator it = this.e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.h));
            }
        }
    }
}
