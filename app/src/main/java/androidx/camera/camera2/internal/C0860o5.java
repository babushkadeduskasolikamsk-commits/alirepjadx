package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.C0980f1;
import androidx.camera.core.C1176q1;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.AbstractC1059n;
import androidx.camera.core.impl.C1049k1;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.InterfaceC1045j1;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.utils.C1097d;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import p029b1.AbstractC3237d;
import p315j$.util.Objects;
import p318j1.AbstractC17380a;
import p405m1.C19015e;
import p405m1.InterfaceC19012b;

/* renamed from: androidx.camera.camera2.internal.o5 */
/* loaded from: classes3.dex */
public final class C0860o5 implements InterfaceC0818i5 {

    /* renamed from: a */
    public final C0776z f3040a;

    /* renamed from: b */
    public final C19015e f3041b;

    /* renamed from: c */
    public boolean f3042c = false;

    /* renamed from: d */
    public boolean f3043d = false;

    /* renamed from: e */
    public boolean f3044e;

    /* renamed from: f */
    public boolean f3045f;

    /* renamed from: g */
    public C1176q1 f3046g;

    /* renamed from: h */
    public AbstractC1059n f3047h;

    /* renamed from: i */
    public DeferrableSurface f3048i;

    /* renamed from: j */
    public ImageWriter f3049j;

    /* renamed from: androidx.camera.camera2.internal.o5$a */
    public class a extends CameraCaptureSession.StateCallback {
        public a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Surface inputSurface = cameraCaptureSession.getInputSurface();
            if (inputSurface != null) {
                C0860o5.this.f3049j = AbstractC17380a.m56569c(inputSurface, 1);
            }
        }
    }

    public C0860o5(C0776z c0776z) {
        this.f3044e = false;
        this.f3045f = false;
        this.f3040a = c0776z;
        this.f3044e = AbstractC0874q5.m3237a(c0776z, 4);
        this.f3045f = AbstractC3237d.m14898b(ZslDisablerQuirk.class) != null;
        this.f3041b = new C19015e(3, new InterfaceC19012b.a() { // from class: androidx.camera.camera2.internal.l5
            @Override // p405m1.InterfaceC19012b.a
            /* renamed from: a */
            public final void mo3209a(Object obj) {
                ((InterfaceC1197x0) obj).close();
            }
        });
    }

    /* renamed from: h */
    public static /* synthetic */ void m3229h(C0860o5 c0860o5, InterfaceC1045j1 interfaceC1045j1) {
        c0860o5.getClass();
        try {
            InterfaceC1197x0 interfaceC1197x0Mo3826b = interfaceC1045j1.mo3826b();
            if (interfaceC1197x0Mo3826b != null) {
                c0860o5.f3041b.m60982c(interfaceC1197x0Mo3826b);
            }
        } catch (IllegalStateException e11) {
            AbstractC0967c1.m3808c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e11.getMessage());
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0818i5
    /* renamed from: a */
    public void mo3195a(SessionConfig.C0998b c0998b) {
        m3231j();
        if (this.f3042c) {
            c0998b.m4005z(1);
            return;
        }
        if (this.f3045f) {
            c0998b.m4005z(1);
            return;
        }
        Map mapM3232k = m3232k(this.f3040a);
        if (!this.f3044e || mapM3232k.isEmpty() || !mapM3232k.containsKey(34) || !m3233l(this.f3040a, 34)) {
            c0998b.m4005z(1);
            return;
        }
        Size size = (Size) mapM3232k.get(34);
        C0980f1 c0980f1 = new C0980f1(size.getWidth(), size.getHeight(), 34, 9);
        this.f3047h = c0980f1.m3853m();
        this.f3046g = new C1176q1(c0980f1);
        c0980f1.mo3830f(new InterfaceC1045j1.a() { // from class: androidx.camera.camera2.internal.m5
            @Override // androidx.camera.core.impl.InterfaceC1045j1.a
            /* renamed from: a */
            public final void mo3213a(InterfaceC1045j1 interfaceC1045j1) {
                C0860o5.m3229h(this.f3009a, interfaceC1045j1);
            }
        }, AbstractC1101a.m4332c());
        C1049k1 c1049k1 = new C1049k1(this.f3046g.getSurface(), new Size(this.f3046g.mo3834r(), this.f3046g.mo3833q()), 34);
        this.f3048i = c1049k1;
        C1176q1 c1176q1 = this.f3046g;
        InterfaceFutureC11769o interfaceFutureC11769oM3916k = c1049k1.m3916k();
        Objects.requireNonNull(c1176q1);
        interfaceFutureC11769oM3916k.mo5612b(new RunnableC0853n5(c1176q1), AbstractC1101a.m4333d());
        c0998b.m3992l(this.f3048i);
        c0998b.m3985e(this.f3047h);
        c0998b.m3991k(new a());
        AbstractC0832k5.m3207a();
        c0998b.m4002w(AbstractC0825j5.m3204a(this.f3046g.mo3834r(), this.f3046g.mo3833q(), this.f3046g.mo3827c()));
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0818i5
    /* renamed from: b */
    public boolean mo3196b() {
        return this.f3042c;
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0818i5
    /* renamed from: c */
    public void mo3197c(boolean z11) {
        this.f3043d = z11;
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0818i5
    /* renamed from: d */
    public void mo3198d(boolean z11) {
        this.f3042c = z11;
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0818i5
    /* renamed from: e */
    public InterfaceC1197x0 mo3199e() {
        try {
            return (InterfaceC1197x0) this.f3041b.mo60975a();
        } catch (NoSuchElementException unused) {
            AbstractC0967c1.m3808c("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0818i5
    /* renamed from: f */
    public boolean mo3200f(InterfaceC1197x0 interfaceC1197x0) {
        ImageWriter imageWriter;
        Image imageMo3781J1 = interfaceC1197x0.mo3781J1();
        if (Build.VERSION.SDK_INT >= 23 && (imageWriter = this.f3049j) != null && imageMo3781J1 != null) {
            try {
                AbstractC17380a.m56570d(imageWriter, imageMo3781J1);
                return true;
            } catch (IllegalStateException e11) {
                AbstractC0967c1.m3808c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e11.getMessage());
            }
        }
        return false;
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0818i5
    /* renamed from: g */
    public boolean mo3201g() {
        return this.f3043d;
    }

    /* renamed from: j */
    public final void m3231j() {
        C19015e c19015e = this.f3041b;
        while (!c19015e.isEmpty()) {
            ((InterfaceC1197x0) c19015e.mo60975a()).close();
        }
        DeferrableSurface deferrableSurface = this.f3048i;
        if (deferrableSurface != null) {
            C1176q1 c1176q1 = this.f3046g;
            if (c1176q1 != null) {
                deferrableSurface.m3916k().mo5612b(new RunnableC0853n5(c1176q1), AbstractC1101a.m4333d());
                this.f3046g = null;
            }
            deferrableSurface.mo3909d();
            this.f3048i = null;
        }
        ImageWriter imageWriter = this.f3049j;
        if (imageWriter != null) {
            imageWriter.close();
            this.f3049j = null;
        }
    }

    /* renamed from: k */
    public final Map m3232k(C0776z c0776z) {
        StreamConfigurationMap streamConfigurationMap;
        try {
            streamConfigurationMap = (StreamConfigurationMap) c0776z.m3007a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e11) {
            AbstractC0967c1.m3808c("ZslControlImpl", "Failed to retrieve StreamConfigurationMap, error = " + e11.getMessage());
            streamConfigurationMap = null;
        }
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (int i11 : streamConfigurationMap.getInputFormats()) {
            Size[] inputSizes = streamConfigurationMap.getInputSizes(i11);
            if (inputSizes != null) {
                Arrays.sort(inputSizes, new C1097d(true));
                map.put(Integer.valueOf(i11), inputSizes[0]);
            }
        }
        return map;
    }

    /* renamed from: l */
    public final boolean m3233l(C0776z c0776z, int i11) {
        int[] validOutputFormatsForInput;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) c0776z.m3007a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(i11)) == null) {
            return false;
        }
        for (int i12 : validOutputFormatsForInput) {
            if (i12 == 256) {
                return true;
            }
        }
        return false;
    }
}
