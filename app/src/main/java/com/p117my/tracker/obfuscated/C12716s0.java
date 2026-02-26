package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.p117my.tracker.config.AntiFraudConfig;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.time.DurationKt;

/* renamed from: com.my.tracker.obfuscated.s0 */
/* loaded from: classes.dex */
public final class C12716s0 {

    /* renamed from: b */
    final C12691m f38337b;

    /* renamed from: c */
    final AntiFraudConfig f38338c;

    /* renamed from: d */
    final Context f38339d;

    /* renamed from: e */
    a f38340e;

    /* renamed from: f */
    Runnable f38341f;

    /* renamed from: g */
    Runnable f38342g;

    /* renamed from: a */
    final AtomicInteger f38336a = new AtomicInteger();

    /* renamed from: h */
    long f38343h = -1;

    /* renamed from: com.my.tracker.obfuscated.s0$a */
    public static final class a implements SensorEventListener {

        /* renamed from: a */
        private final C12691m f38344a;

        /* renamed from: b */
        private final SensorManager f38345b;

        /* renamed from: c */
        private final AntiFraudConfig f38346c;

        /* renamed from: d */
        private final ArrayList<Sensor> f38347d = new ArrayList<>();

        public a(C12691m c12691m, SensorManager sensorManager, AntiFraudConfig antiFraudConfig) {
            this.f38344a = c12691m;
            this.f38345b = sensorManager;
            this.f38346c = antiFraudConfig;
        }

        /* renamed from: a */
        public static a m46416a(C12691m c12691m, Context context, AntiFraudConfig antiFraudConfig) {
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            if (sensorManager == null) {
                return null;
            }
            return new a(c12691m, sensorManager, antiFraudConfig);
        }

        /* renamed from: b */
        public void m46418b() {
            C12728v0.m46439a("SensorEventListenerImpl: stop()");
            Iterator<Sensor> it = this.f38347d.iterator();
            while (it.hasNext()) {
                try {
                    this.f38345b.unregisterListener(this, it.next());
                } catch (Throwable th2) {
                    C12728v0.m46439a("SensorEventListenerImpl: exception at unregister listener: " + th2);
                }
            }
            this.f38347d.clear();
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i11) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            StringBuilder sb2;
            float f11;
            int type = sensorEvent.sensor.getType();
            if (type == 2) {
                C12691m c12691m = this.f38344a;
                float[] fArr = sensorEvent.values;
                c12691m.m46219b(fArr[0], fArr[1], fArr[2]);
                sb2 = new StringBuilder();
                sb2.append("SensorHandler: magnetometer - ");
                sb2.append(sensorEvent.values[0]);
                sb2.append(AVFSCacheConstants.COMMA_SEP);
                sb2.append(sensorEvent.values[1]);
                sb2.append(AVFSCacheConstants.COMMA_SEP);
                f11 = sensorEvent.values[2];
            } else if (type == 8) {
                this.f38344a.m46225c(sensorEvent.values[0]);
                sb2 = new StringBuilder();
                sb2.append("SensorHandler: proximity - ");
                f11 = sensorEvent.values[0];
            } else if (type == 4) {
                C12691m c12691m2 = this.f38344a;
                float[] fArr2 = sensorEvent.values;
                c12691m2.m46202a(fArr2[0], fArr2[1], fArr2[2]);
                sb2 = new StringBuilder();
                sb2.append("SensorHandler: gyroscope - ");
                sb2.append(sensorEvent.values[0]);
                sb2.append(AVFSCacheConstants.COMMA_SEP);
                sb2.append(sensorEvent.values[1]);
                sb2.append(AVFSCacheConstants.COMMA_SEP);
                f11 = sensorEvent.values[2];
            } else if (type == 5) {
                this.f38344a.m46201a(sensorEvent.values[0]);
                sb2 = new StringBuilder();
                sb2.append("SensorHandler: light - ");
                f11 = sensorEvent.values[0];
            } else {
                if (type != 6) {
                    return;
                }
                this.f38344a.m46218b(sensorEvent.values[0]);
                sb2 = new StringBuilder();
                sb2.append("SensorHandler: pressure - ");
                f11 = sensorEvent.values[0];
            }
            sb2.append(f11);
            C12728v0.m46439a(sb2.toString());
        }

        /* renamed from: a */
        public void m46417a() {
            C12728v0.m46439a("SensorEventListenerImpl: start()");
            int[] iArr = {5, 2, 4, 6, 8};
            for (int i11 = 0; i11 < 5; i11++) {
                int i12 = iArr[i11];
                if ((i12 != 5 || this.f38346c.useLightSensor) && ((i12 != 2 || this.f38346c.useMagneticFieldSensor) && ((i12 != 4 || this.f38346c.useGyroscope) && ((i12 != 6 || this.f38346c.usePressureSensor) && (i12 != 8 || this.f38346c.useProximitySensor))))) {
                    try {
                        Sensor defaultSensor = this.f38345b.getDefaultSensor(i12);
                        if (defaultSensor != null) {
                            this.f38345b.registerListener(this, defaultSensor, DurationKt.NANOS_IN_MILLIS);
                            this.f38347d.add(defaultSensor);
                        }
                    } catch (Throwable th2) {
                        C12728v0.m46439a("SensorEventListenerImpl: exception at register listener: " + th2);
                    }
                }
            }
        }
    }

    public C12716s0(C12691m c12691m, AntiFraudConfig antiFraudConfig, Context context) {
        this.f38337b = c12691m;
        this.f38338c = antiFraudConfig;
        this.f38339d = context.getApplicationContext();
    }

    /* renamed from: a */
    public static C12716s0 m46407a(C12691m c12691m, AntiFraudConfig antiFraudConfig, Context context) {
        return new C12716s0(c12691m, antiFraudConfig, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m46410b() {
        C12650d.m45994a(new Runnable() { // from class: com.my.tracker.obfuscated.e3
            @Override // java.lang.Runnable
            public final void run() {
                this.f37981a.m46408a();
            }
        });
    }

    /* renamed from: c */
    public void m46415c() {
        Runnable runnable = this.f38342g;
        if (runnable == null) {
            C12728v0.m46439a("SensorHandler: can't start, startRunnable is null");
        } else {
            C12650d.m45994a(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46408a() {
        if (!this.f38336a.compareAndSet(2, 1)) {
            C12728v0.m46439a("SensorHandler: handle isn't running");
        } else {
            this.f38340e.m46418b();
            this.f38337b.m46200a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m46411b(long j11) {
        if (!this.f38336a.compareAndSet(1, 2)) {
            C12728v0.m46439a("SensorHandler: handler can't start, current state: " + this.f38336a.get());
            return;
        }
        if (this.f38340e == null) {
            C12728v0.m46439a("SensorHandler: handler can't start, sensor event listener is null");
        } else if (C12724u0.m46431a() - j11 > 259200) {
            C12728v0.m46439a(String.format(Locale.ENGLISH, "SensorHandler: more than %d seconds passed since the app was installed", 259200));
        } else {
            this.f38340e.m46417a();
            C12650d.f37947a.postDelayed(this.f38341f, 20000L);
        }
    }

    /* renamed from: a */
    public void m46414a(final long j11) {
        if (j11 <= 0) {
            C12728v0.m46439a("SensorHandler: install timestamp is empty, do nothing");
            return;
        }
        if (!this.f38336a.compareAndSet(0, 1)) {
            C12728v0.m46439a("SensorHandler: handler has already been initialized");
            return;
        }
        a aVarM46416a = a.m46416a(this.f38337b, this.f38339d.getApplicationContext(), this.f38338c);
        this.f38340e = aVarM46416a;
        if (aVarM46416a == null) {
            C12728v0.m46439a("SensorHandler: sensor event listener is null");
            return;
        }
        this.f38341f = new Runnable() { // from class: com.my.tracker.obfuscated.c3
            @Override // java.lang.Runnable
            public final void run() {
                this.f37946a.m46410b();
            }
        };
        this.f38342g = new Runnable() { // from class: com.my.tracker.obfuscated.d3
            @Override // java.lang.Runnable
            public final void run() {
                this.f37959a.m46411b(j11);
            }
        };
        this.f38343h = j11;
        C12728v0.m46439a("SensorHandler: initialized");
        this.f38342g.run();
    }
}
