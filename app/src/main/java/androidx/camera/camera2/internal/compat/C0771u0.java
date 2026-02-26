package androidx.camera.camera2.internal.compat;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import androidx.camera.camera2.internal.compat.C0767s0;
import androidx.camera.core.AbstractC0967c1;

/* renamed from: androidx.camera.camera2.internal.compat.u0 */
/* loaded from: classes3.dex */
public class C0771u0 implements C0767s0.a {

    /* renamed from: a */
    public final StreamConfigurationMap f2819a;

    /* renamed from: androidx.camera.camera2.internal.compat.u0$a */
    public static class a {
        /* renamed from: a */
        public static Size[] m3001a(StreamConfigurationMap streamConfigurationMap, int i11) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i11);
        }
    }

    public C0771u0(StreamConfigurationMap streamConfigurationMap) {
        this.f2819a = streamConfigurationMap;
    }

    @Override // androidx.camera.camera2.internal.compat.C0767s0.a
    /* renamed from: a */
    public StreamConfigurationMap mo2997a() {
        return this.f2819a;
    }

    @Override // androidx.camera.camera2.internal.compat.C0767s0.a
    /* renamed from: b */
    public Size[] mo2998b(int i11) {
        return i11 == 34 ? this.f2819a.getOutputSizes(SurfaceTexture.class) : this.f2819a.getOutputSizes(i11);
    }

    @Override // androidx.camera.camera2.internal.compat.C0767s0.a
    /* renamed from: c */
    public int[] mo2999c() {
        try {
            return this.f2819a.getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e11) {
            AbstractC0967c1.m3818m("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e11);
            return null;
        }
    }

    @Override // androidx.camera.camera2.internal.compat.C0767s0.a
    /* renamed from: d */
    public Size[] mo3000d(int i11) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.m3001a(this.f2819a, i11);
        }
        return null;
    }
}
