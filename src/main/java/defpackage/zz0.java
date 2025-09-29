package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R$styleable;
import java.util.HashMap;

/* loaded from: classes.dex */
public class zz0 extends a01 {
    public String h = null;
    public int i = pz0.f;
    public int j = 0;
    public float k = Float.NaN;
    public float l = Float.NaN;
    public float m = Float.NaN;
    public float n = Float.NaN;
    public float o = Float.NaN;
    public float p = Float.NaN;
    public int q = 0;
    public float r = Float.NaN;
    public float s = Float.NaN;

    public static class a {
        public static SparseIntArray a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            a = sparseIntArray;
            sparseIntArray.append(R$styleable.KeyPosition_motionTarget, 1);
            a.append(R$styleable.KeyPosition_framePosition, 2);
            a.append(R$styleable.KeyPosition_transitionEasing, 3);
            a.append(R$styleable.KeyPosition_curveFit, 4);
            a.append(R$styleable.KeyPosition_drawPath, 5);
            a.append(R$styleable.KeyPosition_percentX, 6);
            a.append(R$styleable.KeyPosition_percentY, 7);
            a.append(R$styleable.KeyPosition_keyPositionType, 9);
            a.append(R$styleable.KeyPosition_sizePercent, 8);
            a.append(R$styleable.KeyPosition_percentWidth, 11);
            a.append(R$styleable.KeyPosition_percentHeight, 12);
            a.append(R$styleable.KeyPosition_pathMotionArc, 10);
        }

        public static void b(zz0 zz0Var, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (a.get(index)) {
                    case 1:
                        if (MotionLayout.I0) {
                            int resourceId = typedArray.getResourceId(index, zz0Var.b);
                            zz0Var.b = resourceId;
                            if (resourceId == -1) {
                                zz0Var.c = typedArray.getString(index);
                                break;
                            } else {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            zz0Var.c = typedArray.getString(index);
                            break;
                        } else {
                            zz0Var.b = typedArray.getResourceId(index, zz0Var.b);
                            break;
                        }
                    case 2:
                        zz0Var.a = typedArray.getInt(index, zz0Var.a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            zz0Var.h = typedArray.getString(index);
                            break;
                        } else {
                            zz0Var.h = h70.c[typedArray.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        zz0Var.g = typedArray.getInteger(index, zz0Var.g);
                        break;
                    case 5:
                        zz0Var.j = typedArray.getInt(index, zz0Var.j);
                        break;
                    case 6:
                        zz0Var.m = typedArray.getFloat(index, zz0Var.m);
                        break;
                    case 7:
                        zz0Var.n = typedArray.getFloat(index, zz0Var.n);
                        break;
                    case 8:
                        float f = typedArray.getFloat(index, zz0Var.l);
                        zz0Var.k = f;
                        zz0Var.l = f;
                        break;
                    case 9:
                        zz0Var.q = typedArray.getInt(index, zz0Var.q);
                        break;
                    case 10:
                        zz0Var.i = typedArray.getInt(index, zz0Var.i);
                        break;
                    case 11:
                        zz0Var.k = typedArray.getFloat(index, zz0Var.k);
                        break;
                    case 12:
                        zz0Var.l = typedArray.getFloat(index, zz0Var.l);
                        break;
                    default:
                        StringBuilder sb = new StringBuilder();
                        sb.append("unused attribute 0x");
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(a.get(index));
                        break;
                }
            }
            int i2 = zz0Var.a;
        }
    }

    public zz0() {
        this.d = 2;
    }

    @Override // defpackage.pz0
    public void a(HashMap map) {
    }

    @Override // defpackage.pz0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pz0 clone() {
        return new zz0().c(this);
    }

    @Override // defpackage.pz0
    public pz0 c(pz0 pz0Var) {
        super.c(pz0Var);
        zz0 zz0Var = (zz0) pz0Var;
        this.h = zz0Var.h;
        this.i = zz0Var.i;
        this.j = zz0Var.j;
        this.k = zz0Var.k;
        this.l = Float.NaN;
        this.m = zz0Var.m;
        this.n = zz0Var.n;
        this.o = zz0Var.o;
        this.p = zz0Var.p;
        this.r = zz0Var.r;
        this.s = zz0Var.s;
        return this;
    }

    @Override // defpackage.pz0
    public void e(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, R$styleable.KeyPosition));
    }

    public void m(int i) {
        this.q = i;
    }

    public void n(String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "transitionEasing":
                this.h = obj.toString();
                break;
            case "percentWidth":
                this.k = k(obj);
                break;
            case "percentHeight":
                this.l = k(obj);
                break;
            case "drawPath":
                this.j = l(obj);
                break;
            case "sizePercent":
                float fK = k(obj);
                this.k = fK;
                this.l = fK;
                break;
            case "percentX":
                this.m = k(obj);
                break;
            case "percentY":
                this.n = k(obj);
                break;
        }
    }
}
