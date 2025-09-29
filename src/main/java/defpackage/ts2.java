package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.MotionEvent;
import com.facebook.imageutils.JfifUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class ts2 {
    public static float o = 1.0f;
    public static Method p = null;
    public static Method q = null;
    public static boolean r = false;
    public static boolean s = false;
    public b a;
    public int b = 0;
    public Matrix c = new Matrix();
    public Matrix d = new Matrix();
    public PointF e = new PointF();
    public PointF f = new PointF();
    public PointF g = new PointF();
    public float h = 1.0f;
    public float i = 1.0f;
    public boolean j = false;
    public boolean k = false;
    public boolean l = false;
    public int m = 0;
    public long n = 0;

    public static class a extends ts2 {
        public float t;
        public float u;
        public float v;
        public float w;
        public long x = 0;
        public int y = 0;
        public int z = 0;
        public long A = 0;

        public static float i(MotionEvent motionEvent) {
            float fFloatValue;
            float fFloatValue2 = 0.0f;
            try {
                fFloatValue = ((Float) ts2.p.invoke(motionEvent, 0)).floatValue() - ((Float) ts2.p.invoke(motionEvent, 1)).floatValue();
            } catch (IllegalAccessException e) {
                ut2.j(e, "MutiTouchGestureDetector", "distance");
                fFloatValue = 0.0f;
                fFloatValue2 = ((Float) ts2.q.invoke(motionEvent, 0)).floatValue() - ((Float) ts2.q.invoke(motionEvent, 1)).floatValue();
                return (float) Math.sqrt((fFloatValue * fFloatValue) + (fFloatValue2 * fFloatValue2));
            } catch (IllegalArgumentException e2) {
                ut2.j(e2, "MutiTouchGestureDetector", "distance");
                fFloatValue = 0.0f;
                fFloatValue2 = ((Float) ts2.q.invoke(motionEvent, 0)).floatValue() - ((Float) ts2.q.invoke(motionEvent, 1)).floatValue();
                return (float) Math.sqrt((fFloatValue * fFloatValue) + (fFloatValue2 * fFloatValue2));
            } catch (InvocationTargetException e3) {
                ut2.j(e3, "MutiTouchGestureDetector", "distance");
                fFloatValue = 0.0f;
                fFloatValue2 = ((Float) ts2.q.invoke(motionEvent, 0)).floatValue() - ((Float) ts2.q.invoke(motionEvent, 1)).floatValue();
                return (float) Math.sqrt((fFloatValue * fFloatValue) + (fFloatValue2 * fFloatValue2));
            }
            try {
                fFloatValue2 = ((Float) ts2.q.invoke(motionEvent, 0)).floatValue() - ((Float) ts2.q.invoke(motionEvent, 1)).floatValue();
            } catch (IllegalAccessException e4) {
                ut2.j(e4, "MutiTouchGestureDetector", "distance");
            } catch (IllegalArgumentException e5) {
                ut2.j(e5, "MutiTouchGestureDetector", "distance");
            } catch (InvocationTargetException e6) {
                ut2.j(e6, "MutiTouchGestureDetector", "distance");
            }
            return (float) Math.sqrt((fFloatValue * fFloatValue) + (fFloatValue2 * fFloatValue2));
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void g(android.graphics.PointF r10, android.view.MotionEvent r11) {
            /*
                r9 = this;
                java.lang.String r0 = "MutiTouchGestureDetector"
                java.lang.String r1 = "midPoint"
                r2 = 0
                r3 = 1
                r4 = 0
                java.lang.reflect.Method r5 = defpackage.ts2.d()     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                java.lang.Integer r7 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                r6[r2] = r7     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                java.lang.Object r5 = r5.invoke(r11, r6)     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                java.lang.Float r5 = (java.lang.Float) r5     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                float r5 = r5.floatValue()     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                java.lang.reflect.Method r6 = defpackage.ts2.d()     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                java.lang.Integer r8 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                r7[r2] = r8     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                java.lang.Object r6 = r6.invoke(r11, r7)     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                java.lang.Float r6 = (java.lang.Float) r6     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                float r6 = r6.floatValue()     // Catch: java.lang.reflect.InvocationTargetException -> L35 java.lang.IllegalAccessException -> L37 java.lang.IllegalArgumentException -> L39
                float r5 = r5 + r6
                goto L47
            L35:
                r5 = move-exception
                goto L3b
            L37:
                r5 = move-exception
                goto L3f
            L39:
                r5 = move-exception
                goto L43
            L3b:
                defpackage.ut2.j(r5, r0, r1)
                goto L46
            L3f:
                defpackage.ut2.j(r5, r0, r1)
                goto L46
            L43:
                defpackage.ut2.j(r5, r0, r1)
            L46:
                r5 = r4
            L47:
                java.lang.reflect.Method r6 = defpackage.ts2.f()     // Catch: java.lang.Throwable -> L76
                java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L76
                java.lang.Integer r8 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L76
                r7[r2] = r8     // Catch: java.lang.Throwable -> L76
                java.lang.Object r6 = r6.invoke(r11, r7)     // Catch: java.lang.Throwable -> L76
                java.lang.Float r6 = (java.lang.Float) r6     // Catch: java.lang.Throwable -> L76
                float r6 = r6.floatValue()     // Catch: java.lang.Throwable -> L76
                java.lang.reflect.Method r7 = defpackage.ts2.f()     // Catch: java.lang.Throwable -> L76
                java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L76
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L76
                r8[r2] = r3     // Catch: java.lang.Throwable -> L76
                java.lang.Object r11 = r7.invoke(r11, r8)     // Catch: java.lang.Throwable -> L76
                java.lang.Float r11 = (java.lang.Float) r11     // Catch: java.lang.Throwable -> L76
                float r11 = r11.floatValue()     // Catch: java.lang.Throwable -> L76
                float r4 = r6 + r11
                goto L7a
            L76:
                r11 = move-exception
                defpackage.ut2.j(r11, r0, r1)
            L7a:
                int r11 = r9.y
                if (r11 == 0) goto L84
                int r0 = r9.z
                if (r0 == 0) goto L84
                float r5 = (float) r11
                float r4 = (float) r0
            L84:
                r11 = 1073741824(0x40000000, float:2.0)
                float r5 = r5 / r11
                float r4 = r4 / r11
                r10.set(r5, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ts2.a.g(android.graphics.PointF, android.view.MotionEvent):void");
        }

        public final boolean h(MotionEvent motionEvent, int i, int i2) throws NoSuchMethodException, SecurityException {
            this.y = i;
            this.z = i2;
            ts2.e(motionEvent);
            if (!ts2.r) {
                return false;
            }
            int action = motionEvent.getAction() & JfifUtil.MARKER_FIRST_BYTE;
            if (action == 0) {
                this.x = motionEvent.getEventTime();
                this.t = motionEvent.getX();
                this.u = motionEvent.getY();
                this.d.set(this.c);
                this.e.set(this.t, this.u);
                this.b = 1;
                return false;
            }
            if (action == 1) {
                this.n = motionEvent.getEventTime();
                this.j = false;
                this.b = 0;
                return false;
            }
            if (action == 2) {
                int i3 = this.b;
                if (i3 == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    this.c.set(this.d);
                    this.c.postTranslate(motionEvent.getX() - this.e.x, motionEvent.getY() - this.e.y);
                    boolean zQ = this.a.q(x - this.t, y - this.u);
                    this.t = x;
                    this.u = y;
                    if (motionEvent.getEventTime() - this.x < 30) {
                        return true;
                    }
                    return zQ;
                }
                if (i3 != 2) {
                    return false;
                }
                float fI = i(motionEvent);
                this.i = 1.0f;
                long eventTime = motionEvent.getEventTime();
                if (fI <= 10.0f || Math.abs(fI - this.h) <= 5.0f || eventTime - this.A <= 10) {
                    return false;
                }
                this.A = eventTime;
                this.i = fI / this.h;
                ts2.o = 1.0f;
                this.h = fI;
                g(this.g, motionEvent);
                b bVar = this.a;
                PointF pointF = this.g;
                boolean zQ2 = bVar.q(pointF.x - this.v, pointF.y - this.w);
                PointF pointF2 = this.g;
                this.v = pointF2.x;
                this.w = pointF2.y;
                boolean zX = zQ2 | this.a.x(this.i);
                this.k = true;
                return zX;
            }
            if (action != 3) {
                if (action == 5) {
                    int i4 = this.m + 1;
                    this.m = i4;
                    if (i4 != 1) {
                        return false;
                    }
                    this.l = true;
                    ts2.o = 1.0f;
                    float fI2 = i(motionEvent);
                    this.h = fI2;
                    if (fI2 <= 10.0f) {
                        return false;
                    }
                    this.c.reset();
                    this.d.reset();
                    this.d.set(this.c);
                    g(this.f, motionEvent);
                    this.b = 2;
                    this.j = true;
                    boolean zL = this.a.l();
                    PointF pointF3 = this.f;
                    this.v = pointF3.x;
                    this.w = pointF3.y;
                    return zL;
                }
                if (action != 6) {
                    return false;
                }
            }
            int i5 = this.m - 1;
            this.m = i5;
            if (i5 < 0) {
                this.m = 0;
            }
            int i6 = this.m;
            if (i6 == 1) {
                this.l = true;
                this.b = 2;
            }
            if (i6 != 0) {
                return false;
            }
            g(this.f, motionEvent);
            this.k = false;
            this.l = false;
            if (!this.j) {
                return false;
            }
            boolean zN = this.a.n();
            this.b = 0;
            return zN;
        }
    }

    public interface b {
        boolean l();

        boolean n();

        boolean q(float f, float f2);

        boolean x(float f);
    }

    public static a a(b bVar) {
        a aVar = new a();
        aVar.a = bVar;
        return aVar;
    }

    public static void e(MotionEvent motionEvent) throws NoSuchMethodException, SecurityException {
        if (s) {
            return;
        }
        s = true;
        try {
            Class<?> cls = motionEvent.getClass();
            Class<?> cls2 = Integer.TYPE;
            p = cls.getMethod("getX", cls2);
            Method method = motionEvent.getClass().getMethod("getY", cls2);
            q = method;
            if (p == null || method == null) {
                return;
            }
            r = true;
        } catch (Exception e) {
            ut2.j(e, "MutiTouchGestureDetector", "checkSDKForMuti");
        }
    }
}
