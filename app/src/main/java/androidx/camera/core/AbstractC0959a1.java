package androidx.camera.core;

import android.graphics.Matrix;
import androidx.camera.core.impl.C1082s2;
import androidx.camera.core.impl.utils.ExifData;

/* renamed from: androidx.camera.core.a1 */
/* loaded from: classes3.dex */
public abstract class AbstractC0959a1 implements InterfaceC1182s0 {
    /* renamed from: d */
    public static InterfaceC1182s0 m3790d(C1082s2 c1082s2, long j11, int i11, Matrix matrix) {
        return new C0981g(c1082s2, j11, i11, matrix);
    }

    @Override // androidx.camera.core.InterfaceC1182s0
    /* renamed from: a */
    public void mo3791a(ExifData.C1092b c1092b) {
        c1092b.m4298m(mo3793c());
    }

    @Override // androidx.camera.core.InterfaceC1182s0
    /* renamed from: b */
    public abstract C1082s2 mo3792b();

    @Override // androidx.camera.core.InterfaceC1182s0
    /* renamed from: c */
    public abstract int mo3793c();

    /* renamed from: e */
    public abstract Matrix mo3794e();

    @Override // androidx.camera.core.InterfaceC1182s0
    public abstract long getTimestamp();
}
