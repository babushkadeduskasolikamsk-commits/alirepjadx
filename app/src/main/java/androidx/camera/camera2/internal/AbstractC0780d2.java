package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.view.Surface;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.InterfaceC1071q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p047c1.C3525y;
import p174e1.C14117j;

/* renamed from: androidx.camera.camera2.internal.d2 */
/* loaded from: classes3.dex */
public abstract class AbstractC0780d2 {

    /* renamed from: androidx.camera.camera2.internal.d2$a */
    public static class a {
        /* renamed from: a */
        public static CaptureRequest.Builder m3018a(CameraDevice cameraDevice, TotalCaptureResult totalCaptureResult) {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    /* renamed from: a */
    public static void m3011a(C1052l0 c1052l0, CaptureRequest.Builder builder) {
        if (c1052l0.m4163e().equals(AbstractC1070p2.f3804a)) {
            return;
        }
        builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, c1052l0.m4163e());
    }

    /* renamed from: b */
    public static void m3012b(CaptureRequest.Builder builder, Config config) {
        C14117j c14117jM49882c = C14117j.a.m49881d(config).m49882c();
        for (Config.AbstractC0993a abstractC0993a : c14117jM49882c.mo2768c()) {
            CaptureRequest.Key key = (CaptureRequest.Key) abstractC0993a.mo3903d();
            try {
                builder.set(key, c14117jM49882c.mo2766a(abstractC0993a));
            } catch (IllegalArgumentException unused) {
                AbstractC0967c1.m3808c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    /* renamed from: c */
    public static void m3013c(CaptureRequest.Builder builder, int i11, C3525y c3525y) {
        for (Map.Entry entry : c3525y.m15504a(i11).entrySet()) {
            builder.set((CaptureRequest.Key) entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: d */
    public static void m3014d(C1052l0 c1052l0, CaptureRequest.Builder builder) {
        if (c1052l0.m4166h() == 1 || c1052l0.m4170l() == 1) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
        } else if (c1052l0.m4166h() == 2) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
        } else if (c1052l0.m4170l() == 2) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
        }
    }

    /* renamed from: e */
    public static CaptureRequest m3015e(C1052l0 c1052l0, CameraDevice cameraDevice, Map map, boolean z11, C3525y c3525y) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        List listM3017g = m3017g(c1052l0.m4167i(), map);
        if (listM3017g.isEmpty()) {
            return null;
        }
        InterfaceC1071q interfaceC1071qM4162d = c1052l0.m4162d();
        if (Build.VERSION.SDK_INT < 23 || c1052l0.m4169k() != 5 || interfaceC1071qM4162d == null || !(interfaceC1071qM4162d.mo3152e() instanceof TotalCaptureResult)) {
            AbstractC0967c1.m3806a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (c1052l0.m4169k() == 5) {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(z11 ? 1 : 2);
            } else {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(c1052l0.m4169k());
            }
        } else {
            AbstractC0967c1.m3806a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            builderCreateCaptureRequest = a.m3018a(cameraDevice, (TotalCaptureResult) interfaceC1071qM4162d.mo3152e());
        }
        m3013c(builderCreateCaptureRequest, c1052l0.m4169k(), c3525y);
        m3011a(c1052l0, builderCreateCaptureRequest);
        m3014d(c1052l0, builderCreateCaptureRequest);
        Config configM4165g = c1052l0.m4165g();
        Config.AbstractC0993a abstractC0993a = C1052l0.f3748i;
        if (configM4165g.mo2767b(abstractC0993a)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) c1052l0.m4165g().mo2766a(abstractC0993a));
        }
        Config configM4165g2 = c1052l0.m4165g();
        Config.AbstractC0993a abstractC0993a2 = C1052l0.f3749j;
        if (configM4165g2.mo2767b(abstractC0993a2)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) c1052l0.m4165g().mo2766a(abstractC0993a2)).byteValue()));
        }
        m3012b(builderCreateCaptureRequest, c1052l0.m4165g());
        Iterator it = listM3017g.iterator();
        while (it.hasNext()) {
            builderCreateCaptureRequest.addTarget((Surface) it.next());
        }
        builderCreateCaptureRequest.setTag(c1052l0.m4168j());
        return builderCreateCaptureRequest.build();
    }

    /* renamed from: f */
    public static CaptureRequest m3016f(C1052l0 c1052l0, CameraDevice cameraDevice, C3525y c3525y) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        AbstractC0967c1.m3806a("Camera2CaptureRequestBuilder", "template type = " + c1052l0.m4169k());
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(c1052l0.m4169k());
        m3013c(builderCreateCaptureRequest, c1052l0.m4169k(), c3525y);
        m3012b(builderCreateCaptureRequest, c1052l0.m4165g());
        return builderCreateCaptureRequest.build();
    }

    /* renamed from: g */
    public static List m3017g(List list, Map map) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Surface surface = (Surface) map.get((DeferrableSurface) it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        return arrayList;
    }
}
