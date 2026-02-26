package androidx.camera.video.internal.encoder;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* renamed from: androidx.camera.video.internal.encoder.d1 */
/* loaded from: classes3.dex */
public class C1272d1 implements InterfaceC1275e1 {
    @Override // androidx.camera.video.internal.encoder.InterfaceC1275e1
    /* renamed from: a */
    public long mo5171a() {
        return TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos());
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1275e1
    /* renamed from: b */
    public long mo5172b() {
        return TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
    }
}
