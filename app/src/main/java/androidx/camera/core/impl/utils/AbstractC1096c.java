package androidx.camera.core.impl.utils;

import androidx.camera.core.AbstractC0967c1;

/* renamed from: androidx.camera.core.impl.utils.c */
/* loaded from: classes3.dex */
public abstract class AbstractC1096c {
    /* renamed from: a */
    public static int m4320a(int i11, int i12, boolean z11) {
        int i13 = z11 ? ((i12 - i11) + 360) % 360 : (i12 + i11) % 360;
        if (AbstractC0967c1.m3813h("CameraOrientationUtil")) {
            AbstractC0967c1.m3806a("CameraOrientationUtil", String.format("getRelativeImageRotation: destRotationDegrees=%s, sourceRotationDegrees=%s, isOppositeFacing=%s, result=%s", Integer.valueOf(i11), Integer.valueOf(i12), Boolean.valueOf(z11), Integer.valueOf(i13)));
        }
        return i13;
    }

    /* renamed from: b */
    public static int m4321b(int i11) {
        if (i11 == 0) {
            return 0;
        }
        if (i11 == 1) {
            return 90;
        }
        if (i11 == 2) {
            return 180;
        }
        if (i11 == 3) {
            return 270;
        }
        throw new IllegalArgumentException("Unsupported surface rotation: " + i11);
    }
}
