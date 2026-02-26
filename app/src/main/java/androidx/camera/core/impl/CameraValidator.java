package androidx.camera.core.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.CameraSelector;
import java.util.LinkedHashSet;

/* loaded from: classes3.dex */
public abstract class CameraValidator {

    /* renamed from: a */
    public static final CameraSelector f3559a = new CameraSelector.C0929a().m3494b(2).m3493a();

    public static class CameraIdListIncorrectException extends Exception {
        private int mAvailableCameraCount;

        public CameraIdListIncorrectException(@Nullable String str, int i11, @Nullable Throwable th2) {
            super(str, th2);
            this.mAvailableCameraCount = i11;
        }

        public int getAvailableCameraCount() {
            return this.mAvailableCameraCount;
        }
    }

    /* renamed from: androidx.camera.core.impl.CameraValidator$a */
    public static class C0992a {
        /* renamed from: a */
        public static int m3899a(Context context) {
            return context.getDeviceId();
        }
    }

    /* renamed from: a */
    public static void m3898a(Context context, C1028f0 c1028f0, CameraSelector cameraSelector) throws CameraIdListIncorrectException {
        Integer numM3491d;
        int i11 = 0;
        IllegalArgumentException illegalArgumentException = null;
        if (Build.VERSION.SDK_INT >= 34 && C0992a.m3899a(context) != 0) {
            LinkedHashSet linkedHashSetM4083a = c1028f0.m4083a();
            if (linkedHashSetM4083a.isEmpty()) {
                throw new CameraIdListIncorrectException("No cameras available", 0, null);
            }
            AbstractC0967c1.m3806a("CameraValidator", "Virtual device with ID: " + C0992a.m3899a(context) + " has " + linkedHashSetM4083a.size() + " cameras. Skipping validation.");
            return;
        }
        if (cameraSelector != null) {
            try {
                numM3491d = cameraSelector.m3491d();
                if (numM3491d == null) {
                    AbstractC0967c1.m3817l("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e11) {
                AbstractC0967c1.m3809d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e11);
                return;
            }
        } else {
            numM3491d = null;
        }
        AbstractC0967c1.m3806a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + numM3491d);
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (cameraSelector == null || numM3491d.intValue() == 1)) {
                CameraSelector.f3283d.m3492e(c1028f0.m4083a());
                i11 = 1;
            }
        } catch (IllegalArgumentException e12) {
            illegalArgumentException = e12;
            AbstractC0967c1.m3818m("CameraValidator", "Camera LENS_FACING_BACK verification failed", illegalArgumentException);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (cameraSelector == null || numM3491d.intValue() == 0)) {
                CameraSelector.f3282c.m3492e(c1028f0.m4083a());
                i11++;
            }
        } catch (IllegalArgumentException e13) {
            illegalArgumentException = e13;
            AbstractC0967c1.m3818m("CameraValidator", "Camera LENS_FACING_FRONT verification failed", illegalArgumentException);
        }
        try {
            f3559a.m3492e(c1028f0.m4083a());
            AbstractC0967c1.m3806a("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i11++;
        } catch (IllegalArgumentException unused) {
        }
        if (illegalArgumentException == null) {
            return;
        }
        AbstractC0967c1.m3808c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + c1028f0.m4083a());
        throw new CameraIdListIncorrectException("Expected camera missing from device.", i11, illegalArgumentException);
    }
}
