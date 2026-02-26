package androidx.camera.core.impl;

import android.util.Size;
import androidx.camera.core.impl.Config;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.camera.core.impl.i1 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1041i1 {
    static {
        Config.AbstractC0993a abstractC0993a = ImageOutputConfig.f3574j;
    }

    /* renamed from: a */
    public static int m4126a(ImageOutputConfig imageOutputConfig, int i11) {
        return ((Integer) imageOutputConfig.mo2769d(ImageOutputConfig.f3576l, Integer.valueOf(i11))).intValue();
    }

    /* renamed from: b */
    public static List m4127b(ImageOutputConfig imageOutputConfig, List list) {
        List list2 = (List) imageOutputConfig.mo2769d(ImageOutputConfig.f3583s, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    /* renamed from: c */
    public static Size m4128c(ImageOutputConfig imageOutputConfig, Size size) {
        return (Size) imageOutputConfig.mo2769d(ImageOutputConfig.f3579o, size);
    }

    /* renamed from: d */
    public static Size m4129d(ImageOutputConfig imageOutputConfig, Size size) {
        return (Size) imageOutputConfig.mo2769d(ImageOutputConfig.f3580p, size);
    }

    /* renamed from: e */
    public static int m4130e(ImageOutputConfig imageOutputConfig, int i11) {
        return ((Integer) imageOutputConfig.mo2769d(ImageOutputConfig.f3577m, Integer.valueOf(i11))).intValue();
    }

    /* renamed from: f */
    public static ResolutionSelector m4131f(ImageOutputConfig imageOutputConfig) {
        return (ResolutionSelector) imageOutputConfig.mo2766a(ImageOutputConfig.f3582r);
    }

    /* renamed from: g */
    public static ResolutionSelector m4132g(ImageOutputConfig imageOutputConfig, ResolutionSelector resolutionSelector) {
        return (ResolutionSelector) imageOutputConfig.mo2769d(ImageOutputConfig.f3582r, resolutionSelector);
    }

    /* renamed from: h */
    public static List m4133h(ImageOutputConfig imageOutputConfig, List list) {
        return (List) imageOutputConfig.mo2769d(ImageOutputConfig.f3581q, list);
    }

    /* renamed from: i */
    public static int m4134i(ImageOutputConfig imageOutputConfig) {
        return ((Integer) imageOutputConfig.mo2766a(ImageOutputConfig.f3574j)).intValue();
    }

    /* renamed from: j */
    public static Size m4135j(ImageOutputConfig imageOutputConfig, Size size) {
        return (Size) imageOutputConfig.mo2769d(ImageOutputConfig.f3578n, size);
    }

    /* renamed from: k */
    public static int m4136k(ImageOutputConfig imageOutputConfig, int i11) {
        return ((Integer) imageOutputConfig.mo2769d(ImageOutputConfig.f3575k, Integer.valueOf(i11))).intValue();
    }

    /* renamed from: l */
    public static boolean m4137l(ImageOutputConfig imageOutputConfig) {
        return imageOutputConfig.mo2767b(ImageOutputConfig.f3574j);
    }

    /* renamed from: m */
    public static void m4138m(ImageOutputConfig imageOutputConfig) {
        boolean zMo3954x = imageOutputConfig.mo3954x();
        boolean z11 = imageOutputConfig.mo3947J(null) != null;
        if (zMo3954x && z11) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (imageOutputConfig.mo3953v(null) != null) {
            if (zMo3954x || z11) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }
}
