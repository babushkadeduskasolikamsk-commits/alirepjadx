package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes3.dex */
public class JpegCaptureDownsizingQuirk implements SoftwareJpegEncodingPreferredQuirk {

    /* renamed from: a */
    public static final Set f2794a = new HashSet(Arrays.asList("redmi note 8 pro"));

    /* renamed from: d */
    public static boolean m2947d(C0776z c0776z) {
        return f2794a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) c0776z.m3007a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
