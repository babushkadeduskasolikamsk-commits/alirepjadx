package androidx.camera.core.impl;

import android.support.v4.media.AbstractC0272a;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.InterfaceC1200y0;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import p285i1.AbstractC15247k;
import p285i1.InterfaceC15242f;

/* renamed from: androidx.camera.core.impl.f1 */
/* loaded from: classes3.dex */
public final class C1029f1 implements InterfaceC1010a3, ImageOutputConfig, InterfaceC15242f {

    /* renamed from: J */
    public static final Config.AbstractC0993a f3680J;

    /* renamed from: K */
    public static final Config.AbstractC0993a f3681K;

    /* renamed from: L */
    public static final Config.AbstractC0993a f3682L;

    /* renamed from: M */
    public static final Config.AbstractC0993a f3683M;

    /* renamed from: N */
    public static final Config.AbstractC0993a f3684N;

    /* renamed from: O */
    public static final Config.AbstractC0993a f3685O;

    /* renamed from: P */
    public static final Config.AbstractC0993a f3686P;

    /* renamed from: Q */
    public static final Config.AbstractC0993a f3687Q;

    /* renamed from: R */
    public static final Config.AbstractC0993a f3688R;

    /* renamed from: S */
    public static final Config.AbstractC0993a f3689S;

    /* renamed from: T */
    public static final Config.AbstractC0993a f3690T;

    /* renamed from: U */
    public static final Config.AbstractC0993a f3691U;

    /* renamed from: V */
    public static final Config.AbstractC0993a f3692V;

    /* renamed from: I */
    public final C1132y1 f3693I;

    static {
        Class cls = Integer.TYPE;
        f3680J = Config.AbstractC0993a.m3900a("camerax.core.imageCapture.captureMode", cls);
        f3681K = Config.AbstractC0993a.m3900a("camerax.core.imageCapture.flashMode", cls);
        f3682L = Config.AbstractC0993a.m3900a("camerax.core.imageCapture.captureBundle", InterfaceC1048k0.class);
        f3683M = Config.AbstractC0993a.m3900a("camerax.core.imageCapture.bufferFormat", Integer.class);
        f3684N = Config.AbstractC0993a.m3900a("camerax.core.imageCapture.outputFormat", Integer.class);
        f3685O = Config.AbstractC0993a.m3900a("camerax.core.imageCapture.maxCaptureStages", Integer.class);
        f3686P = Config.AbstractC0993a.m3900a("camerax.core.imageCapture.imageReaderProxyProvider", InterfaceC1200y0.class);
        f3687Q = Config.AbstractC0993a.m3900a("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        f3688R = Config.AbstractC0993a.m3900a("camerax.core.imageCapture.flashType", cls);
        f3689S = Config.AbstractC0993a.m3900a("camerax.core.imageCapture.jpegCompressionQuality", cls);
        f3690T = Config.AbstractC0993a.m3900a("camerax.core.imageCapture.screenFlash", ImageCapture.InterfaceC0943i.class);
        f3691U = Config.AbstractC0993a.m3900a("camerax.core.useCase.postviewResolutionSelector", ResolutionSelector.class);
        f3692V = Config.AbstractC0993a.m3900a("camerax.core.useCase.isPostviewEnabled", Boolean.class);
    }

    public C1029f1(C1132y1 c1132y1) {
        this.f3693I = c1132y1;
    }

    @Override // androidx.camera.core.impl.InterfaceC1010a3
    /* renamed from: A */
    public /* synthetic */ int mo2756A() {
        return AbstractC1137z2.m4491f(this);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    /* renamed from: B */
    public /* synthetic */ int mo3944B(int i11) {
        return AbstractC1041i1.m4136k(this, i11);
    }

    @Override // androidx.camera.core.impl.InterfaceC1037h1
    /* renamed from: C */
    public /* synthetic */ DynamicRange mo2757C() {
        return AbstractC1033g1.m4095a(this);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    /* renamed from: D */
    public /* synthetic */ List mo3945D(List list) {
        return AbstractC1041i1.m4127b(this, list);
    }

    @Override // androidx.camera.core.impl.InterfaceC1037h1
    /* renamed from: E */
    public /* synthetic */ boolean mo2758E() {
        return AbstractC1033g1.m4097c(this);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    /* renamed from: F */
    public /* synthetic */ Size mo3946F(Size size) {
        return AbstractC1041i1.m4128c(this, size);
    }

    @Override // androidx.camera.core.impl.InterfaceC1010a3
    /* renamed from: G */
    public /* synthetic */ SessionConfig mo2759G() {
        return AbstractC1137z2.m4489d(this);
    }

    @Override // androidx.camera.core.impl.InterfaceC1010a3
    /* renamed from: H */
    public /* synthetic */ boolean mo2760H(boolean z11) {
        return AbstractC1137z2.m4497l(this, z11);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    /* renamed from: J */
    public /* synthetic */ Size mo3947J(Size size) {
        return AbstractC1041i1.m4135j(this, size);
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: K */
    public /* synthetic */ Config.OptionPriority mo2761K(Config.AbstractC0993a abstractC0993a) {
        return AbstractC1038h2.m4104c(this, abstractC0993a);
    }

    @Override // androidx.camera.core.impl.InterfaceC1010a3
    /* renamed from: L */
    public /* synthetic */ UseCaseConfigFactory.CaptureType mo2762L() {
        return AbstractC1137z2.m4487b(this);
    }

    @Override // androidx.camera.core.impl.InterfaceC1010a3
    /* renamed from: O */
    public /* synthetic */ boolean mo2763O(boolean z11) {
        return AbstractC1137z2.m4496k(this, z11);
    }

    @Override // androidx.camera.core.impl.InterfaceC1010a3
    /* renamed from: P */
    public /* synthetic */ SessionConfig.InterfaceC1001e mo2764P(SessionConfig.InterfaceC1001e interfaceC1001e) {
        return AbstractC1137z2.m4492g(this, interfaceC1001e);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    /* renamed from: Q */
    public /* synthetic */ int mo3948Q(int i11) {
        return AbstractC1041i1.m4130e(this, i11);
    }

    /* renamed from: S */
    public InterfaceC1048k0 m4085S(InterfaceC1048k0 interfaceC1048k0) {
        return (InterfaceC1048k0) mo2769d(f3682L, interfaceC1048k0);
    }

    /* renamed from: T */
    public int m4086T() {
        return ((Integer) mo2766a(f3680J)).intValue();
    }

    /* renamed from: U */
    public int m4087U(int i11) {
        return ((Integer) mo2769d(f3681K, Integer.valueOf(i11))).intValue();
    }

    /* renamed from: V */
    public int m4088V(int i11) {
        return ((Integer) mo2769d(f3688R, Integer.valueOf(i11))).intValue();
    }

    /* renamed from: W */
    public InterfaceC1200y0 m4089W() {
        AbstractC0272a.m854a(mo2769d(f3686P, null));
        return null;
    }

    /* renamed from: X */
    public Executor m4090X(Executor executor) {
        return (Executor) mo2769d(InterfaceC15242f.f45149E, executor);
    }

    /* renamed from: Y */
    public int m4091Y() {
        return ((Integer) mo2766a(f3689S)).intValue();
    }

    /* renamed from: Z */
    public ImageCapture.InterfaceC0943i m4092Z() {
        return (ImageCapture.InterfaceC0943i) mo2769d(f3690T, null);
    }

    @Override // androidx.camera.core.impl.InterfaceC1042i2, androidx.camera.core.impl.Config
    /* renamed from: a */
    public /* synthetic */ Object mo2766a(Config.AbstractC0993a abstractC0993a) {
        return AbstractC1038h2.m4107f(this, abstractC0993a);
    }

    /* renamed from: a0 */
    public boolean m4093a0() {
        return mo2767b(f3680J);
    }

    @Override // androidx.camera.core.impl.InterfaceC1042i2, androidx.camera.core.impl.Config
    /* renamed from: b */
    public /* synthetic */ boolean mo2767b(Config.AbstractC0993a abstractC0993a) {
        return AbstractC1038h2.m4102a(this, abstractC0993a);
    }

    @Override // androidx.camera.core.impl.InterfaceC1042i2, androidx.camera.core.impl.Config
    /* renamed from: c */
    public /* synthetic */ Set mo2768c() {
        return AbstractC1038h2.m4106e(this);
    }

    @Override // androidx.camera.core.impl.InterfaceC1042i2, androidx.camera.core.impl.Config
    /* renamed from: d */
    public /* synthetic */ Object mo2769d(Config.AbstractC0993a abstractC0993a, Object obj) {
        return AbstractC1038h2.m4108g(this, abstractC0993a, obj);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    /* renamed from: e */
    public /* synthetic */ Size mo3949e(Size size) {
        return AbstractC1041i1.m4129d(this, size);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    /* renamed from: g */
    public /* synthetic */ List mo3950g(List list) {
        return AbstractC1041i1.m4133h(this, list);
    }

    @Override // androidx.camera.core.impl.InterfaceC1042i2
    public Config getConfig() {
        return this.f3693I;
    }

    @Override // p285i1.InterfaceC15248l
    public /* synthetic */ String getTargetName() {
        return AbstractC15247k.m53144a(this);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    /* renamed from: h */
    public /* synthetic */ ResolutionSelector mo3951h() {
        return AbstractC1041i1.m4131f(this);
    }

    @Override // androidx.camera.core.impl.InterfaceC1037h1
    /* renamed from: i */
    public int mo2770i() {
        return ((Integer) mo2766a(InterfaceC1037h1.f3708h)).intValue();
    }

    @Override // androidx.camera.core.impl.InterfaceC1010a3
    /* renamed from: j */
    public /* synthetic */ SessionConfig mo2771j(SessionConfig sessionConfig) {
        return AbstractC1137z2.m4490e(this, sessionConfig);
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: l */
    public /* synthetic */ void mo2772l(String str, Config.InterfaceC0994b interfaceC0994b) {
        AbstractC1038h2.m4103b(this, str, interfaceC0994b);
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: m */
    public /* synthetic */ Object mo2773m(Config.AbstractC0993a abstractC0993a, Config.OptionPriority optionPriority) {
        return AbstractC1038h2.m4109h(this, abstractC0993a, optionPriority);
    }

    @Override // androidx.camera.core.impl.InterfaceC1010a3
    /* renamed from: n */
    public /* synthetic */ C1052l0.b mo2774n(C1052l0.b bVar) {
        return AbstractC1137z2.m4486a(this, bVar);
    }

    @Override // androidx.camera.core.impl.InterfaceC1010a3
    /* renamed from: p */
    public /* synthetic */ C1052l0 mo2775p(C1052l0 c1052l0) {
        return AbstractC1137z2.m4488c(this, c1052l0);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    /* renamed from: q */
    public /* synthetic */ int mo3952q(int i11) {
        return AbstractC1041i1.m4126a(this, i11);
    }

    @Override // p285i1.InterfaceC15248l
    /* renamed from: r */
    public /* synthetic */ String mo2776r(String str) {
        return AbstractC15247k.m53145b(this, str);
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: t */
    public /* synthetic */ Set mo2777t(Config.AbstractC0993a abstractC0993a) {
        return AbstractC1038h2.m4105d(this, abstractC0993a);
    }

    @Override // androidx.camera.core.impl.InterfaceC1010a3
    /* renamed from: u */
    public /* synthetic */ int mo2778u() {
        return AbstractC1137z2.m4495j(this);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    /* renamed from: v */
    public /* synthetic */ ResolutionSelector mo3953v(ResolutionSelector resolutionSelector) {
        return AbstractC1041i1.m4132g(this, resolutionSelector);
    }

    @Override // androidx.camera.core.impl.InterfaceC1010a3
    /* renamed from: w */
    public /* synthetic */ Range mo2779w(Range range) {
        return AbstractC1137z2.m4494i(this, range);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    /* renamed from: x */
    public /* synthetic */ boolean mo3954x() {
        return AbstractC1041i1.m4137l(this);
    }

    @Override // androidx.camera.core.impl.InterfaceC1010a3
    /* renamed from: y */
    public /* synthetic */ int mo2780y(int i11) {
        return AbstractC1137z2.m4493h(this, i11);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    /* renamed from: z */
    public /* synthetic */ int mo3955z() {
        return AbstractC1041i1.m4134i(this);
    }
}
