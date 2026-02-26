package com.aliexpress.component.webview;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* renamed from: com.aliexpress.component.webview.a */
/* loaded from: classes4.dex */
public class C7922a implements SensorEventListener {

    /* renamed from: a */
    public String f24406a = "ShakeListener";

    /* renamed from: b */
    public SensorManager f24407b;

    /* renamed from: c */
    public Sensor f24408c;

    /* renamed from: d */
    public a f24409d;

    /* renamed from: e */
    public Context f24410e;

    /* renamed from: f */
    public float f24411f;

    /* renamed from: g */
    public float f24412g;

    /* renamed from: h */
    public float f24413h;

    /* renamed from: i */
    public long f24414i;

    /* renamed from: com.aliexpress.component.webview.a$a */
    public interface a {
        void onShake();
    }

    public C7922a(Context context) {
        this.f24410e = context;
        m29815b();
    }

    /* renamed from: a */
    public void m29814a(a aVar) {
        this.f24409d = aVar;
    }

    /* renamed from: b */
    public void m29815b() {
        SensorManager sensorManager = (SensorManager) this.f24410e.getSystemService("sensor");
        this.f24407b = sensorManager;
        if (sensorManager != null) {
            this.f24408c = sensorManager.getDefaultSensor(1);
        }
        Sensor sensor = this.f24408c;
        if (sensor != null) {
            this.f24407b.registerListener(this, sensor, 1);
        }
    }

    /* renamed from: c */
    public void m29816c() {
        this.f24407b.unregisterListener(this);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i11) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = jCurrentTimeMillis - this.f24414i;
        if (j11 < 70) {
            return;
        }
        this.f24414i = jCurrentTimeMillis;
        float[] fArr = sensorEvent.values;
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[2];
        float f14 = f11 - this.f24411f;
        float f15 = f12 - this.f24412g;
        float f16 = f13 - this.f24413h;
        this.f24411f = f11;
        this.f24412g = f12;
        this.f24413h = f13;
        if ((Math.sqrt(((f14 * f14) + (f15 * f15)) + (f16 * f16)) / j11) * 10000.0d >= 3000.0d) {
            this.f24409d.onShake();
        }
    }
}
