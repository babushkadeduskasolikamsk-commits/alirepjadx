package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public interface CameraConfig extends InterfaceC1042i2 {

    /* renamed from: a */
    public static final Config.AbstractC0993a f3551a = Config.AbstractC0993a.m3900a("camerax.core.camera.useCaseConfigFactory", UseCaseConfigFactory.class);

    /* renamed from: b */
    public static final Config.AbstractC0993a f3552b = Config.AbstractC0993a.m3900a("camerax.core.camera.compatibilityId", AbstractC1021d1.class);

    /* renamed from: c */
    public static final Config.AbstractC0993a f3553c = Config.AbstractC0993a.m3900a("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);

    /* renamed from: d */
    public static final Config.AbstractC0993a f3554d = Config.AbstractC0993a.m3900a("camerax.core.camera.SessionProcessor", InterfaceC1062n2.class);

    /* renamed from: e */
    public static final Config.AbstractC0993a f3555e = Config.AbstractC0993a.m3900a("camerax.core.camera.isZslDisabled", Boolean.class);

    /* renamed from: f */
    public static final Config.AbstractC0993a f3556f = Config.AbstractC0993a.m3900a("camerax.core.camera.isPostviewSupported", Boolean.class);

    /* renamed from: g */
    public static final Config.AbstractC0993a f3557g = Config.AbstractC0993a.m3900a("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class);

    @Retention(RetentionPolicy.SOURCE)
    public @interface RequiredRule {
    }

    /* renamed from: I */
    boolean mo3891I();

    /* renamed from: M */
    AbstractC1021d1 mo3892M();

    /* renamed from: N */
    boolean mo3893N();

    /* renamed from: R */
    InterfaceC1062n2 mo3894R(InterfaceC1062n2 interfaceC1062n2);

    /* renamed from: f */
    UseCaseConfigFactory mo3895f();

    /* renamed from: s */
    int mo3896s();
}
