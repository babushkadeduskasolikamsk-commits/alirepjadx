package androidx.camera.core.impl;

import android.util.Size;
import androidx.camera.core.AspectRatio;
import androidx.camera.core.impl.Config;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* loaded from: classes3.dex */
public interface ImageOutputConfig extends InterfaceC1042i2 {

    /* renamed from: j */
    public static final Config.AbstractC0993a f3574j = Config.AbstractC0993a.m3900a("camerax.core.imageOutput.targetAspectRatio", AspectRatio.class);

    /* renamed from: k */
    public static final Config.AbstractC0993a f3575k;

    /* renamed from: l */
    public static final Config.AbstractC0993a f3576l;

    /* renamed from: m */
    public static final Config.AbstractC0993a f3577m;

    /* renamed from: n */
    public static final Config.AbstractC0993a f3578n;

    /* renamed from: o */
    public static final Config.AbstractC0993a f3579o;

    /* renamed from: p */
    public static final Config.AbstractC0993a f3580p;

    /* renamed from: q */
    public static final Config.AbstractC0993a f3581q;

    /* renamed from: r */
    public static final Config.AbstractC0993a f3582r;

    /* renamed from: s */
    public static final Config.AbstractC0993a f3583s;

    @Retention(RetentionPolicy.SOURCE)
    public @interface OptionalRotationValue {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RotationDegreesValue {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RotationValue {
    }

    /* renamed from: androidx.camera.core.impl.ImageOutputConfig$a */
    public interface InterfaceC0996a {
        /* renamed from: b */
        Object mo3563b(int i11);

        /* renamed from: c */
        Object mo3564c(ResolutionSelector resolutionSelector);

        /* renamed from: d */
        Object mo3565d(Size size);
    }

    static {
        Class cls = Integer.TYPE;
        f3575k = Config.AbstractC0993a.m3900a("camerax.core.imageOutput.targetRotation", cls);
        f3576l = Config.AbstractC0993a.m3900a("camerax.core.imageOutput.appTargetRotation", cls);
        f3577m = Config.AbstractC0993a.m3900a("camerax.core.imageOutput.mirrorMode", cls);
        f3578n = Config.AbstractC0993a.m3900a("camerax.core.imageOutput.targetResolution", Size.class);
        f3579o = Config.AbstractC0993a.m3900a("camerax.core.imageOutput.defaultResolution", Size.class);
        f3580p = Config.AbstractC0993a.m3900a("camerax.core.imageOutput.maxResolution", Size.class);
        f3581q = Config.AbstractC0993a.m3900a("camerax.core.imageOutput.supportedResolutions", List.class);
        f3582r = Config.AbstractC0993a.m3900a("camerax.core.imageOutput.resolutionSelector", ResolutionSelector.class);
        f3583s = Config.AbstractC0993a.m3900a("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    /* renamed from: B */
    int mo3944B(int i11);

    /* renamed from: D */
    List mo3945D(List list);

    /* renamed from: F */
    Size mo3946F(Size size);

    /* renamed from: J */
    Size mo3947J(Size size);

    /* renamed from: Q */
    int mo3948Q(int i11);

    /* renamed from: e */
    Size mo3949e(Size size);

    /* renamed from: g */
    List mo3950g(List list);

    /* renamed from: h */
    ResolutionSelector mo3951h();

    /* renamed from: q */
    int mo3952q(int i11);

    /* renamed from: v */
    ResolutionSelector mo3953v(ResolutionSelector resolutionSelector);

    /* renamed from: x */
    boolean mo3954x();

    /* renamed from: z */
    int mo3955z();
}
