package p405m1;

import androidx.camera.core.InterfaceC1182s0;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.AbstractC1075r;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.InterfaceC1071q;
import p405m1.InterfaceC19012b;

/* renamed from: m1.e */
/* loaded from: classes3.dex */
public final class C19015e extends C19011a {
    public C19015e(int i11, InterfaceC19012b.a aVar) {
        super(i11, aVar);
    }

    /* renamed from: c */
    public void m60982c(InterfaceC1197x0 interfaceC1197x0) {
        if (m60983d(interfaceC1197x0.mo3780A1())) {
            super.m60976b(interfaceC1197x0);
        } else {
            this.f55382d.mo3209a(interfaceC1197x0);
        }
    }

    /* renamed from: d */
    public final boolean m60983d(InterfaceC1182s0 interfaceC1182s0) {
        InterfaceC1071q interfaceC1071qM4241a = AbstractC1075r.m4241a(interfaceC1182s0);
        return (interfaceC1071qM4241a.mo3154g() == CameraCaptureMetaData$AfState.LOCKED_FOCUSED || interfaceC1071qM4241a.mo3154g() == CameraCaptureMetaData$AfState.PASSIVE_FOCUSED) && interfaceC1071qM4241a.mo3157j() == CameraCaptureMetaData$AeState.CONVERGED && interfaceC1071qM4241a.mo3155h() == CameraCaptureMetaData$AwbState.CONVERGED;
    }
}
