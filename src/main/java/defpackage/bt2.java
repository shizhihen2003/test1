package defpackage;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.WindowManager;
import com.amap.api.maps2d.model.CameraPosition;

/* loaded from: classes.dex */
public final class bt2 implements SensorEventListener {
    public SensorManager a;
    public Sensor b;
    public float e;
    public Context f;
    public tr2 g;
    public q81 h;
    public long c = 0;
    public final int d = 100;
    public boolean i = true;

    public bt2(Context context, tr2 tr2Var) {
        this.f = context.getApplicationContext();
        this.g = tr2Var;
        try {
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            this.a = sensorManager;
            this.b = sensorManager.getDefaultSensor(3);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static int a(Context context) {
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : -90;
        }
        return 180;
    }

    public final void b(q81 q81Var) {
        this.h = q81Var;
    }

    public final void c() {
        Sensor sensor;
        SensorManager sensorManager = this.a;
        if (sensorManager == null || (sensor = this.b) == null) {
            return;
        }
        sensorManager.unregisterListener(this, sensor);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        try {
            if (System.currentTimeMillis() - this.c >= 100 && sensorEvent.sensor.getType() == 3) {
                float fA = (sensorEvent.values[0] + a(this.f)) % 360.0f;
                if (fA > 180.0f) {
                    fA -= 360.0f;
                } else if (fA < -180.0f) {
                    fA += 360.0f;
                }
                if (Math.abs(this.e - fA) >= 3.0f) {
                    if (Float.isNaN(fA)) {
                        fA = 0.0f;
                    }
                    this.e = fA;
                    q81 q81Var = this.h;
                    if (q81Var != null) {
                        try {
                            if (this.i) {
                                CameraPosition cameraPositionP = this.g.p();
                                this.g.i(un.b(new CameraPosition(cameraPositionP.a, cameraPositionP.b, cameraPositionP.c, this.e)));
                                this.h.l(-this.e);
                            } else {
                                q81Var.l(360.0f - fA);
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                    this.c = System.currentTimeMillis();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
