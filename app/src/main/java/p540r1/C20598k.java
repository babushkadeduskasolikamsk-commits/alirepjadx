package p540r1;

import android.hardware.camera2.CaptureResult;
import androidx.camera.core.impl.AbstractC1067p;
import androidx.camera.core.impl.C1082s2;
import androidx.camera.core.impl.CameraCaptureMetaData$AeMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.camera.core.impl.utils.ExifData;

/* renamed from: r1.k */
/* loaded from: classes3.dex */
public class C20598k implements InterfaceC1071q {

    /* renamed from: a */
    public final InterfaceC1071q f60691a;

    /* renamed from: b */
    public final C1082s2 f60692b;

    /* renamed from: c */
    public final long f60693c;

    public C20598k(C1082s2 c1082s2, InterfaceC1071q interfaceC1071q) {
        this(interfaceC1071q, c1082s2, -1L);
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: a */
    public /* synthetic */ void mo3148a(ExifData.C1092b c1092b) {
        AbstractC1067p.m4231b(this, c1092b);
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: b */
    public C1082s2 mo3149b() {
        return this.f60692b;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: c */
    public CameraCaptureMetaData$FlashState mo3150c() {
        InterfaceC1071q interfaceC1071q = this.f60691a;
        return interfaceC1071q != null ? interfaceC1071q.mo3150c() : CameraCaptureMetaData$FlashState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: d */
    public CameraCaptureMetaData$AwbMode mo3151d() {
        InterfaceC1071q interfaceC1071q = this.f60691a;
        return interfaceC1071q != null ? interfaceC1071q.mo3151d() : CameraCaptureMetaData$AwbMode.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: e */
    public /* synthetic */ CaptureResult mo3152e() {
        return AbstractC1067p.m4230a(this);
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: f */
    public CameraCaptureMetaData$AeMode mo3153f() {
        InterfaceC1071q interfaceC1071q = this.f60691a;
        return interfaceC1071q != null ? interfaceC1071q.mo3153f() : CameraCaptureMetaData$AeMode.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: g */
    public CameraCaptureMetaData$AfState mo3154g() {
        InterfaceC1071q interfaceC1071q = this.f60691a;
        return interfaceC1071q != null ? interfaceC1071q.mo3154g() : CameraCaptureMetaData$AfState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    public long getTimestamp() {
        InterfaceC1071q interfaceC1071q = this.f60691a;
        if (interfaceC1071q != null) {
            return interfaceC1071q.getTimestamp();
        }
        long j11 = this.f60693c;
        if (j11 != -1) {
            return j11;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: h */
    public CameraCaptureMetaData$AwbState mo3155h() {
        InterfaceC1071q interfaceC1071q = this.f60691a;
        return interfaceC1071q != null ? interfaceC1071q.mo3155h() : CameraCaptureMetaData$AwbState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: i */
    public CameraCaptureMetaData$AfMode mo3156i() {
        InterfaceC1071q interfaceC1071q = this.f60691a;
        return interfaceC1071q != null ? interfaceC1071q.mo3156i() : CameraCaptureMetaData$AfMode.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.InterfaceC1071q
    /* renamed from: j */
    public CameraCaptureMetaData$AeState mo3157j() {
        InterfaceC1071q interfaceC1071q = this.f60691a;
        return interfaceC1071q != null ? interfaceC1071q.mo3157j() : CameraCaptureMetaData$AeState.UNKNOWN;
    }

    public C20598k(C1082s2 c1082s2, long j11) {
        this(null, c1082s2, j11);
    }

    public C20598k(InterfaceC1071q interfaceC1071q, C1082s2 c1082s2, long j11) {
        this.f60691a = interfaceC1071q;
        this.f60692b = c1082s2;
        this.f60693c = j11;
    }
}
