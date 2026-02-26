package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.C0776z;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class ImageCaptureWithFlashUnderexposureQuirk implements UseTorchAsFlashQuirk {

    /* renamed from: a */
    public static final List f2790a = Arrays.asList("sm-a260f", "sm-j530f", "sm-j600g", "sm-j701f", "sm-g610f", "sm-j710mn");

    /* renamed from: d */
    public static boolean m2931d(C0776z c0776z) {
        return f2790a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) c0776z.m3007a(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}
