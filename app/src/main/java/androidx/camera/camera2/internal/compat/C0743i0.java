package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.C0727a0;
import androidx.camera.camera2.internal.compat.C0736f;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.core.AbstractC0967c1;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p005a1.C0050j;

/* renamed from: androidx.camera.camera2.internal.compat.i0 */
/* loaded from: classes3.dex */
public class C0743i0 implements C0727a0.a {

    /* renamed from: a */
    public final CameraDevice f2723a;

    /* renamed from: b */
    public final Object f2724b;

    /* renamed from: androidx.camera.camera2.internal.compat.i0$a */
    public static class a {

        /* renamed from: a */
        public final Handler f2725a;

        public a(Handler handler) {
            this.f2725a = handler;
        }
    }

    public C0743i0(CameraDevice cameraDevice, Object obj) {
        this.f2723a = (CameraDevice) AbstractC1614i.m7168g(cameraDevice);
        this.f2724b = obj;
    }

    /* renamed from: b */
    public static void m2817b(CameraDevice cameraDevice, List list) {
        String id2 = cameraDevice.getId();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strM111c = ((C0050j) it.next()).m111c();
            if (strM111c != null && !strM111c.isEmpty()) {
                AbstractC0967c1.m3817l("CameraDeviceCompat", "Camera " + id2 + ": Camera doesn't support physicalCameraId " + strM111c + ". Ignoring.");
            }
        }
    }

    /* renamed from: c */
    public static void m2818c(CameraDevice cameraDevice, SessionConfigurationCompat sessionConfigurationCompat) {
        AbstractC1614i.m7168g(cameraDevice);
        AbstractC1614i.m7168g(sessionConfigurationCompat);
        AbstractC1614i.m7168g(sessionConfigurationCompat.m2851e());
        List listM2849c = sessionConfigurationCompat.m2849c();
        if (listM2849c == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (sessionConfigurationCompat.m2847a() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        m2817b(cameraDevice, listM2849c);
    }

    /* renamed from: d */
    public static C0743i0 m2819d(CameraDevice cameraDevice, Handler handler) {
        return new C0743i0(cameraDevice, new a(handler));
    }

    /* renamed from: f */
    public static List m2820f(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0050j) it.next()).m112d());
        }
        return arrayList;
    }

    @Override // androidx.camera.camera2.internal.compat.C0727a0.a
    /* renamed from: a */
    public void mo2785a(SessionConfigurationCompat sessionConfigurationCompat) {
        m2818c(this.f2723a, sessionConfigurationCompat);
        if (sessionConfigurationCompat.m2848b() != null) {
            throw new IllegalArgumentException("Reprocessing sessions not supported until API 23");
        }
        if (sessionConfigurationCompat.m2850d() == 1) {
            throw new IllegalArgumentException("High speed capture sessions not supported until API 23");
        }
        C0736f.c cVar = new C0736f.c(sessionConfigurationCompat.m2847a(), sessionConfigurationCompat.m2851e());
        m2821e(this.f2723a, m2820f(sessionConfigurationCompat.m2849c()), cVar, ((a) this.f2724b).f2725a);
    }

    /* renamed from: e */
    public void m2821e(CameraDevice cameraDevice, List list, CameraCaptureSession.StateCallback stateCallback, Handler handler) {
        try {
            cameraDevice.createCaptureSession(list, stateCallback, handler);
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e11);
        }
    }
}
