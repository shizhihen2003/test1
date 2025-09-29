package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import androidx.constraintlayout.widget.VirtualLayout;
import java.util.Arrays;

/* loaded from: classes.dex */
public class CircularFlow extends VirtualLayout {
    public static float A;
    public static int z;
    public ConstraintLayout p;
    public int q;
    public float[] r;
    public int[] s;
    public int t;
    public int u;
    public String v;
    public String w;
    public Float x;
    public Integer y;

    public CircularFlow(Context context) {
        super(context);
    }

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        this.u = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                x(str.substring(i).trim());
                return;
            } else {
                x(str.substring(i, iIndexOf).trim());
                i = iIndexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        this.t = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                y(str.substring(i).trim());
                return;
            } else {
                y(str.substring(i, iIndexOf).trim());
                i = iIndexOf + 1;
            }
        }
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.r, this.u);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.s, this.t);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public void n(AttributeSet attributeSet) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        super.n(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R$styleable.ConstraintLayout_Layout_circularflow_viewCenter) {
                    this.q = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_circularflow_angles) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.v = string;
                    setAngles(string);
                } else if (index == R$styleable.ConstraintLayout_Layout_circularflow_radiusInDP) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.w = string2;
                    setRadius(string2);
                } else if (index == R$styleable.ConstraintLayout_Layout_circularflow_defaultAngle) {
                    Float fValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, A));
                    this.x = fValueOf;
                    setDefaultAngle(fValueOf.floatValue());
                } else if (index == R$styleable.ConstraintLayout_Layout_circularflow_defaultRadius) {
                    Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, z));
                    this.y = numValueOf;
                    setDefaultRadius(numValueOf.intValue());
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        super.onAttachedToWindow();
        String str = this.v;
        if (str != null) {
            this.r = new float[1];
            setAngles(str);
        }
        String str2 = this.w;
        if (str2 != null) {
            this.s = new int[1];
            setRadius(str2);
        }
        Float f = this.x;
        if (f != null) {
            setDefaultAngle(f.floatValue());
        }
        Integer num = this.y;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        z();
    }

    public void setDefaultAngle(float f) {
        A = f;
    }

    public void setDefaultRadius(int i) {
        z = i;
    }

    public final void x(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.c == null || (fArr = this.r) == null) {
            return;
        }
        if (this.u + 1 > fArr.length) {
            this.r = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.r[this.u] = Integer.parseInt(str);
        this.u++;
    }

    public final void y(String str) {
        int[] iArr;
        if (str == null || str.length() == 0 || this.c == null || (iArr = this.s) == null) {
            return;
        }
        if (this.t + 1 > iArr.length) {
            this.s = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.s[this.t] = (int) (Integer.parseInt(str) * this.c.getResources().getDisplayMetrics().density);
        this.t++;
    }

    public final void z() {
        this.p = (ConstraintLayout) getParent();
        for (int i = 0; i < this.b; i++) {
            View viewById = this.p.getViewById(this.a[i]);
            if (viewById != null) {
                int i2 = z;
                float f = A;
                int[] iArr = this.s;
                if (iArr == null || i >= iArr.length) {
                    Integer num = this.y;
                    if (num == null || num.intValue() == -1) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Added radius to view with id: ");
                        sb.append((String) this.j.get(Integer.valueOf(viewById.getId())));
                    } else {
                        this.t++;
                        if (this.s == null) {
                            this.s = new int[1];
                        }
                        int[] radius = getRadius();
                        this.s = radius;
                        radius[this.t - 1] = i2;
                    }
                } else {
                    i2 = iArr[i];
                }
                float[] fArr = this.r;
                if (fArr == null || i >= fArr.length) {
                    Float f2 = this.x;
                    if (f2 == null || f2.floatValue() == -1.0f) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Added angle to view with id: ");
                        sb2.append((String) this.j.get(Integer.valueOf(viewById.getId())));
                    } else {
                        this.u++;
                        if (this.r == null) {
                            this.r = new float[1];
                        }
                        float[] angles = getAngles();
                        this.r = angles;
                        angles[this.u - 1] = f;
                    }
                } else {
                    f = fArr[i];
                }
                ConstraintLayout.b bVar = (ConstraintLayout.b) viewById.getLayoutParams();
                bVar.r = f;
                bVar.p = this.q;
                bVar.q = i2;
                viewById.setLayoutParams(bVar);
            }
        }
        g();
    }

    public CircularFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CircularFlow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
