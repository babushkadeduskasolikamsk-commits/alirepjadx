package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class ImageCaptureFailWithAutoFlashQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final List f2784a = Arrays.asList("sm-j700f", "sm-j710f");

    /* renamed from: d */
    public static boolean m2915d(C0776z c0776z) {
        return f2784a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) c0776z.m3007a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
