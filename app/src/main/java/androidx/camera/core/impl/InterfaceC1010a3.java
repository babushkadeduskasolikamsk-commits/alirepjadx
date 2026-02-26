package androidx.camera.core.impl;

import android.util.Range;
import androidx.camera.core.InterfaceC1193w;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import p285i1.InterfaceC15248l;

/* renamed from: androidx.camera.core.impl.a3 */
/* loaded from: classes3.dex */
public interface InterfaceC1010a3 extends InterfaceC15248l, InterfaceC1037h1 {

    /* renamed from: A */
    public static final Config.AbstractC0993a f3616A;

    /* renamed from: B */
    public static final Config.AbstractC0993a f3617B;

    /* renamed from: C */
    public static final Config.AbstractC0993a f3618C;

    /* renamed from: D */
    public static final Config.AbstractC0993a f3619D;

    /* renamed from: t */
    public static final Config.AbstractC0993a f3620t = Config.AbstractC0993a.m3900a("camerax.core.useCase.defaultSessionConfig", SessionConfig.class);

    /* renamed from: u */
    public static final Config.AbstractC0993a f3621u = Config.AbstractC0993a.m3900a("camerax.core.useCase.defaultCaptureConfig", C1052l0.class);

    /* renamed from: v */
    public static final Config.AbstractC0993a f3622v = Config.AbstractC0993a.m3900a("camerax.core.useCase.sessionConfigUnpacker", SessionConfig.InterfaceC1001e.class);

    /* renamed from: w */
    public static final Config.AbstractC0993a f3623w = Config.AbstractC0993a.m3900a("camerax.core.useCase.captureConfigUnpacker", C1052l0.b.class);

    /* renamed from: x */
    public static final Config.AbstractC0993a f3624x;

    /* renamed from: y */
    public static final Config.AbstractC0993a f3625y;

    /* renamed from: z */
    public static final Config.AbstractC0993a f3626z;

    /* renamed from: androidx.camera.core.impl.a3$a */
    public interface a extends InterfaceC1193w {
        /* renamed from: e */
        InterfaceC1010a3 mo3566e();
    }

    static {
        Class cls = Integer.TYPE;
        f3624x = Config.AbstractC0993a.m3900a("camerax.core.useCase.surfaceOccupancyPriority", cls);
        f3625y = Config.AbstractC0993a.m3900a("camerax.core.useCase.targetFrameRate", Range.class);
        Class cls2 = Boolean.TYPE;
        f3626z = Config.AbstractC0993a.m3900a("camerax.core.useCase.zslDisabled", cls2);
        f3616A = Config.AbstractC0993a.m3900a("camerax.core.useCase.highResolutionDisabled", cls2);
        f3617B = Config.AbstractC0993a.m3900a("camerax.core.useCase.captureType", UseCaseConfigFactory.CaptureType.class);
        f3618C = Config.AbstractC0993a.m3900a("camerax.core.useCase.previewStabilizationMode", cls);
        f3619D = Config.AbstractC0993a.m3900a("camerax.core.useCase.videoStabilizationMode", cls);
    }

    /* renamed from: A */
    int mo2756A();

    /* renamed from: G */
    SessionConfig mo2759G();

    /* renamed from: H */
    boolean mo2760H(boolean z11);

    /* renamed from: L */
    UseCaseConfigFactory.CaptureType mo2762L();

    /* renamed from: O */
    boolean mo2763O(boolean z11);

    /* renamed from: P */
    SessionConfig.InterfaceC1001e mo2764P(SessionConfig.InterfaceC1001e interfaceC1001e);

    /* renamed from: j */
    SessionConfig mo2771j(SessionConfig sessionConfig);

    /* renamed from: n */
    C1052l0.b mo2774n(C1052l0.b bVar);

    /* renamed from: p */
    C1052l0 mo2775p(C1052l0 c1052l0);

    /* renamed from: u */
    int mo2778u();

    /* renamed from: w */
    Range mo2779w(Range range);

    /* renamed from: y */
    int mo2780y(int i11);
}
