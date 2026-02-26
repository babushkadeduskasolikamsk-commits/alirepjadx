package androidx.camera.camera2.internal;

import android.content.Context;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.C1132y1;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;

/* renamed from: androidx.camera.camera2.internal.h2 */
/* loaded from: classes3.dex */
public final class C0808h2 implements UseCaseConfigFactory {

    /* renamed from: b */
    public final C0795f3 f2933b;

    public C0808h2(Context context) {
        this.f2933b = C0795f3.m3066c(context);
    }

    @Override // androidx.camera.core.impl.UseCaseConfigFactory
    /* renamed from: a */
    public Config mo3158a(UseCaseConfigFactory.CaptureType captureType, int i11) {
        C1085t1 c1085t1M4272V = C1085t1.m4272V();
        SessionConfig.C0998b c0998b = new SessionConfig.C0998b();
        c0998b.m4005z(AbstractC0892t4.m3281b(captureType, i11));
        c1085t1M4272V.mo4265o(InterfaceC1010a3.f3620t, c0998b.m3995o());
        c1085t1M4272V.mo4265o(InterfaceC1010a3.f3622v, C0801g2.f2892a);
        C1052l0.a aVar = new C1052l0.a();
        aVar.m4193v(AbstractC0892t4.m3280a(captureType, i11));
        c1085t1M4272V.mo4265o(InterfaceC1010a3.f3621u, aVar.m4181h());
        c1085t1M4272V.mo4265o(InterfaceC1010a3.f3623w, captureType == UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE ? C0921y3.f3228c : C0894u0.f3123a);
        if (captureType == UseCaseConfigFactory.CaptureType.PREVIEW) {
            c1085t1M4272V.mo4265o(ImageOutputConfig.f3580p, this.f2933b.m3071f());
        }
        c1085t1M4272V.mo4265o(ImageOutputConfig.f3575k, Integer.valueOf(this.f2933b.m3069d(true).getRotation()));
        if (captureType == UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE || captureType == UseCaseConfigFactory.CaptureType.STREAM_SHARING) {
            c1085t1M4272V.mo4265o(InterfaceC1010a3.f3626z, Boolean.TRUE);
        }
        return C1132y1.m4449U(c1085t1M4272V);
    }
}
