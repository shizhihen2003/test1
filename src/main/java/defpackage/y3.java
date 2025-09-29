package defpackage;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* loaded from: classes2.dex */
public class y3 implements SensorEventListener {
    public float a = 45.0f;
    public float b = 100.0f;
    public SensorManager c;
    public Sensor d;
    public long e;
    public boolean f;
    public a g;

    public interface a {
        default void a(float f) {
        }

        void b(boolean z, float f);
    }

    public y3(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.c = sensorManager;
        this.d = sensorManager.getDefaultSensor(5);
        this.f = true;
    }

    public void a() {
        Sensor sensor;
        SensorManager sensorManager = this.c;
        if (sensorManager == null || (sensor = this.d) == null) {
            return;
        }
        sensorManager.registerListener(this, sensor, 3);
    }

    public void b(boolean z) {
        this.f = z;
    }

    public void c() {
        SensorManager sensorManager = this.c;
        if (sensorManager == null || this.d == null) {
            return;
        }
        sensorManager.unregisterListener(this);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.e < 200) {
                return;
            }
            this.e = jCurrentTimeMillis;
            a aVar = this.g;
            if (aVar != null) {
                float f = sensorEvent.values[0];
                aVar.a(f);
                if (f <= this.a) {
                    this.g.b(true, f);
                } else if (f >= this.b) {
                    this.g.b(false, f);
                }
            }
        }
    }

    public void setOnLightSensorEventListener(a aVar) {
        this.g = aVar;
    }
}
