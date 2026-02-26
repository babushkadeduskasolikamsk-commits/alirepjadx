package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.C0776z;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class ImageCaptureFlashNotFireQuirk implements UseTorchAsFlashQuirk {

    /* renamed from: a */
    public static final List f2786a = Arrays.asList("itel w6004");

    /* renamed from: b */
    public static final List f2787b = Arrays.asList("sm-j700f", "sm-j710f");

    /* renamed from: d */
    public static boolean m2928d(C0776z c0776z) {
        List list = f2787b;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        return (list.contains(str.toLowerCase(locale)) && ((Integer) c0776z.m3007a(CameraCharacteristics.LENS_FACING)).intValue() == 0) || f2786a.contains(str.toLowerCase(locale));
    }
}
