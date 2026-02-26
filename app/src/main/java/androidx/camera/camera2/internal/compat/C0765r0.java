package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.C0727a0;
import androidx.camera.camera2.internal.compat.C0751m0;
import androidx.core.util.AbstractC1614i;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.camera2.internal.compat.r0 */
/* loaded from: classes3.dex */
public class C0765r0 implements C0751m0.b {

    /* renamed from: a */
    public final CameraManager f2806a;

    /* renamed from: b */
    public final Object f2807b;

    /* renamed from: androidx.camera.camera2.internal.compat.r0$a */
    public static final class a {

        /* renamed from: a */
        public final Map f2808a = new HashMap();

        /* renamed from: b */
        public final Handler f2809b;

        public a(Handler handler) {
            this.f2809b = handler;
        }
    }

    public C0765r0(Context context, Object obj) {
        this.f2806a = (CameraManager) context.getSystemService("camera");
        this.f2807b = obj;
    }

    /* renamed from: g */
    public static C0765r0 m2991g(Context context, Handler handler) {
        return new C0765r0(context, new a(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.C0751m0.b
    /* renamed from: a */
    public void mo2834a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        C0751m0.a aVar;
        if (executor == null) {
            throw new IllegalArgumentException("executor was null");
        }
        a aVar2 = (a) this.f2807b;
        if (availabilityCallback != null) {
            synchronized (aVar2.f2808a) {
                try {
                    aVar = (C0751m0.a) aVar2.f2808a.get(availabilityCallback);
                    if (aVar == null) {
                        aVar = new C0751m0.a(executor, availabilityCallback);
                        aVar2.f2808a.put(availabilityCallback, aVar);
                    }
                } finally {
                }
            }
        } else {
            aVar = null;
        }
        this.f2806a.registerAvailabilityCallback(aVar, aVar2.f2809b);
    }

    @Override // androidx.camera.camera2.internal.compat.C0751m0.b
    /* renamed from: b */
    public CameraCharacteristics mo2835b(String str) throws CameraAccessExceptionCompat {
        try {
            return this.f2806a.getCameraCharacteristics(str);
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e11);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.C0751m0.b
    /* renamed from: c */
    public Set mo2836c() {
        return Collections.EMPTY_SET;
    }

    @Override // androidx.camera.camera2.internal.compat.C0751m0.b
    /* renamed from: d */
    public void mo2837d(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessException, CameraAccessExceptionCompat {
        AbstractC1614i.m7168g(executor);
        AbstractC1614i.m7168g(stateCallback);
        try {
            this.f2806a.openCamera(str, new C0727a0.b(executor, stateCallback), ((a) this.f2807b).f2809b);
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e11);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.C0751m0.b
    /* renamed from: e */
    public String[] mo2838e() throws CameraAccessExceptionCompat {
        try {
            return this.f2806a.getCameraIdList();
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e11);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.C0751m0.b
    /* renamed from: f */
    public void mo2839f(CameraManager.AvailabilityCallback availabilityCallback) {
        C0751m0.a aVar;
        if (availabilityCallback != null) {
            a aVar2 = (a) this.f2807b;
            synchronized (aVar2.f2808a) {
                aVar = (C0751m0.a) aVar2.f2808a.remove(availabilityCallback);
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.m2833d();
        }
        this.f2806a.unregisterAvailabilityCallback(aVar);
    }
}
