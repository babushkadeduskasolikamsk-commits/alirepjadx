package androidx.camera.view;

import android.content.Context;
import android.graphics.Matrix;
import android.support.v4.media.AbstractC0272a;
import android.util.Range;
import android.util.Rational;
import androidx.annotation.RestrictTo;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.AbstractC0986h1;
import androidx.camera.core.C0973d2;
import androidx.camera.core.C1149l1;
import androidx.camera.core.C1196x;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.InterfaceC0977e2;
import androidx.camera.core.InterfaceC1147l;
import androidx.camera.core.ViewPort;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.utils.AbstractC1096c;
import androidx.camera.core.impl.utils.AbstractC1098e;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.core.resolutionselector.AspectRatioStrategy;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.video.C1330m;
import androidx.camera.video.C1333n0;
import androidx.camera.video.Recorder;
import androidx.camera.view.C1366d;
import androidx.camera.view.CameraController;
import androidx.camera.view.internal.ScreenFlashUiInfo;
import androidx.core.util.AbstractC1614i;
import androidx.view.C2141c0;
import androidx.view.LiveData;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import p030b2.C3257i;
import p030b2.C3263l;
import p030b2.InterfaceC3274w;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;
import p315j$.util.Objects;
import p632u0.InterfaceC21967a;

/* loaded from: classes3.dex */
public abstract class CameraController {

    /* renamed from: L */
    public static final ImageCapture.InterfaceC0943i f4628L = new C1357a();

    /* renamed from: A */
    public boolean f4629A;

    /* renamed from: B */
    public final C3257i f4630B;

    /* renamed from: C */
    public final C3257i f4631C;

    /* renamed from: D */
    public final C2141c0 f4632D;

    /* renamed from: E */
    public final C3263l f4633E;

    /* renamed from: F */
    public final C3263l f4634F;

    /* renamed from: G */
    public final C3263l f4635G;

    /* renamed from: H */
    public final Set f4636H;

    /* renamed from: I */
    public final Context f4637I;

    /* renamed from: J */
    public final InterfaceFutureC11769o f4638J;

    /* renamed from: K */
    public final Map f4639K;

    /* renamed from: a */
    public CameraSelector f4640a;

    /* renamed from: b */
    public int f4641b;

    /* renamed from: c */
    public C1149l1 f4642c;

    /* renamed from: d */
    public ResolutionSelector f4643d;

    /* renamed from: e */
    public ImageCapture f4644e;

    /* renamed from: f */
    public ResolutionSelector f4645f;

    /* renamed from: g */
    public Executor f4646g;

    /* renamed from: h */
    public Executor f4647h;

    /* renamed from: i */
    public Executor f4648i;

    /* renamed from: j */
    public ImageAnalysis.InterfaceC0932a f4649j;

    /* renamed from: k */
    public ImageAnalysis f4650k;

    /* renamed from: l */
    public ResolutionSelector f4651l;

    /* renamed from: m */
    public C1333n0 f4652m;

    /* renamed from: n */
    public Map f4653n;

    /* renamed from: o */
    public C1330m f4654o;

    /* renamed from: p */
    public int f4655p;

    /* renamed from: q */
    public DynamicRange f4656q;

    /* renamed from: r */
    public DynamicRange f4657r;

    /* renamed from: s */
    public Range f4658s;

    /* renamed from: t */
    public InterfaceC1147l f4659t;

    /* renamed from: u */
    public InterfaceC3274w f4660u;

    /* renamed from: v */
    public ViewPort f4661v;

    /* renamed from: w */
    public C1149l1.c f4662w;

    /* renamed from: x */
    public final C1366d f4663x;

    /* renamed from: y */
    public final C1366d.b f4664y;

    /* renamed from: z */
    public boolean f4665z;

    public static final class OutputSize {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface OutputAspectRatio {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface UseCases {
    }

    /* renamed from: androidx.camera.view.CameraController$a */
    public class C1357a implements ImageCapture.InterfaceC0943i {
        @Override // androidx.camera.core.ImageCapture.InterfaceC0943i
        /* renamed from: a */
        public void mo3656a(long j11, ImageCapture.InterfaceC0944j interfaceC0944j) {
            interfaceC0944j.mo3210a();
        }

        @Override // androidx.camera.core.ImageCapture.InterfaceC0943i
        public void clear() {
        }
    }

    /* renamed from: androidx.camera.view.CameraController$b */
    public class C1358b implements InterfaceC14991c {
        public C1358b() {
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C1196x c1196x) {
            if (c1196x == null) {
                return;
            }
            AbstractC0967c1.m3806a("CameraController", "Tap to focus onSuccess: " + c1196x.m4726c());
            CameraController.this.f4632D.mo10281m(Integer.valueOf(c1196x.m4726c() ? 2 : 3));
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            if (th2 instanceof CameraControl.OperationCanceledException) {
                AbstractC0967c1.m3806a("CameraController", "Tap-to-focus is canceled by new action.");
            } else {
                AbstractC0967c1.m3807b("CameraController", "Tap to focus failed.", th2);
                CameraController.this.f4632D.mo10281m(4);
            }
        }
    }

    public CameraController(Context context) {
        this(context, AbstractC15002n.m52428x(ProcessCameraProvider.m4796s(context), new InterfaceC21967a() { // from class: b2.d
            @Override // p632u0.InterfaceC21967a
            public final Object apply(Object obj) {
                return new C3275x((ProcessCameraProvider) obj);
            }
        }, AbstractC1101a.m4330a()));
    }

    /* renamed from: a */
    public static /* synthetic */ Void m5287a(CameraController cameraController, InterfaceC3274w interfaceC3274w) {
        cameraController.f4660u = interfaceC3274w;
        cameraController.m5308S();
        cameraController.m5302M();
        return null;
    }

    /* renamed from: b */
    public static /* synthetic */ void m5288b(CameraController cameraController, int i11) {
        cameraController.f4650k.m3554o0(i11);
        cameraController.f4644e.m3593B0(i11);
        cameraController.f4652m.m5247P0(i11);
    }

    /* renamed from: A */
    public boolean m5290A() {
        AbstractC1116o.m4401a();
        return m5338z(4);
    }

    /* renamed from: B */
    public void m5291B(float f11) {
        if (!m5333u()) {
            AbstractC0967c1.m3817l("CameraController", "Use cases not attached to camera.");
            return;
        }
        if (!this.f4665z) {
            AbstractC0967c1.m3806a("CameraController", "Pinch to zoom disabled.");
            return;
        }
        AbstractC0967c1.m3806a("CameraController", "Pinch to zoom with scale: " + f11);
        InterfaceC0977e2 interfaceC0977e2 = (InterfaceC0977e2) m5332t().mo3271f();
        if (interfaceC0977e2 == null) {
            return;
        }
        m5299J(Math.min(Math.max(interfaceC0977e2.mo3184d() * m5300K(f11), interfaceC0977e2.mo3183c()), interfaceC0977e2.mo3181a()));
    }

    /* renamed from: C */
    public void m5292C(AbstractC0986h1 abstractC0986h1, float f11, float f12) {
        if (!m5333u()) {
            AbstractC0967c1.m3817l("CameraController", "Use cases not attached to camera.");
            return;
        }
        if (!this.f4629A) {
            AbstractC0967c1.m3806a("CameraController", "Tap to focus disabled. ");
            return;
        }
        AbstractC0967c1.m3806a("CameraController", "Tap to focus started: " + f11 + AVFSCacheConstants.COMMA_SEP + f12);
        this.f4632D.mo10281m(1);
        AbstractC15002n.m52414j(this.f4659t.mo2619c().mo3338j(new FocusMeteringAction.C0931a(abstractC0986h1.m3865c(f11, f12, 0.16666667f), 1).m3529a(abstractC0986h1.m3865c(f11, f12, 0.25f), 2).m3530b()), new C1358b(), AbstractC1101a.m4330a());
    }

    /* renamed from: D */
    public final void m5293D(ImageAnalysis.InterfaceC0932a interfaceC0932a, ImageAnalysis.InterfaceC0932a interfaceC0932a2) {
        if (Objects.equals(interfaceC0932a == null ? null : interfaceC0932a.mo3557a(), interfaceC0932a2 != null ? interfaceC0932a2.mo3557a() : null)) {
            return;
        }
        m5309T(Integer.valueOf(this.f4650k.m3546h0()), Integer.valueOf(this.f4650k.m3547i0()), Integer.valueOf(this.f4650k.m3550k0()));
        m5302M();
    }

    /* renamed from: E */
    public void m5294E(CameraSelector cameraSelector) {
        AbstractC1116o.m4401a();
        if (this.f4640a == cameraSelector) {
            return;
        }
        Integer numM3491d = cameraSelector.m3491d();
        if (this.f4644e.m3607m0() == 3 && numM3491d != null && numM3491d.intValue() != 0) {
            throw new IllegalStateException("Not a front camera despite setting FLASH_MODE_SCREEN");
        }
        final CameraSelector cameraSelector2 = this.f4640a;
        this.f4640a = cameraSelector;
        InterfaceC3274w interfaceC3274w = this.f4660u;
        if (interfaceC3274w == null) {
            return;
        }
        interfaceC3274w.mo14915d(this.f4642c, this.f4644e, this.f4650k, this.f4652m);
        m5303N(new Runnable() { // from class: b2.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f11645a.f4640a = cameraSelector2;
            }
        });
    }

    /* renamed from: F */
    public void m5295F(Executor executor, ImageAnalysis.InterfaceC0932a interfaceC0932a) {
        AbstractC1116o.m4401a();
        ImageAnalysis.InterfaceC0932a interfaceC0932a2 = this.f4649j;
        if (interfaceC0932a2 == interfaceC0932a && this.f4647h == executor) {
            return;
        }
        this.f4647h = executor;
        this.f4649j = interfaceC0932a;
        this.f4650k.m3553n0(executor, interfaceC0932a);
        m5293D(interfaceC0932a2, interfaceC0932a);
    }

    /* renamed from: G */
    public void m5296G(int i11) {
        AbstractC1116o.m4401a();
        if (i11 == 3) {
            Integer numM3491d = this.f4640a.m3491d();
            if (numM3491d != null && numM3491d.intValue() != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN");
            }
            m5315Z();
        }
        this.f4644e.m3617x0(i11);
    }

    /* renamed from: H */
    public InterfaceFutureC11769o m5297H(float f11) {
        AbstractC1116o.m4401a();
        return !m5333u() ? this.f4634F.m14907c(Float.valueOf(f11)) : this.f4659t.mo2619c().mo3324c(f11);
    }

    /* renamed from: I */
    public void m5298I(ScreenFlashUiInfo screenFlashUiInfo) {
        ScreenFlashUiInfo screenFlashUiInfoM5329q = m5329q();
        this.f4639K.put(screenFlashUiInfo.m5425a(), screenFlashUiInfo);
        ScreenFlashUiInfo screenFlashUiInfoM5329q2 = m5329q();
        if (screenFlashUiInfoM5329q2 == null || screenFlashUiInfoM5329q2.equals(screenFlashUiInfoM5329q)) {
            return;
        }
        m5315Z();
    }

    /* renamed from: J */
    public InterfaceFutureC11769o m5299J(float f11) {
        AbstractC1116o.m4401a();
        return !m5333u() ? this.f4635G.m14907c(Float.valueOf(f11)) : this.f4659t.mo2619c().mo3328e(f11);
    }

    /* renamed from: K */
    public final float m5300K(float f11) {
        return f11 > 1.0f ? ((f11 - 1.0f) * 2.0f) + 1.0f : 1.0f - ((1.0f - f11) * 2.0f);
    }

    /* renamed from: L */
    public abstract InterfaceC1147l mo5301L();

    /* renamed from: M */
    public void m5302M() {
        m5303N(null);
    }

    /* renamed from: N */
    public void m5303N(Runnable runnable) {
        try {
            this.f4659t = mo5301L();
            if (!m5333u()) {
                AbstractC0967c1.m3806a("CameraController", "Use cases not attached to camera.");
                return;
            }
            this.f4630B.m14902r(this.f4659t.mo2617a().mo3262q());
            this.f4631C.m14902r(this.f4659t.mo2617a().mo3256k());
            this.f4633E.m14906b(new InterfaceC21967a() { // from class: b2.a
                @Override // p632u0.InterfaceC21967a
                public final Object apply(Object obj) {
                    return this.f11636a.m5325m(((Boolean) obj).booleanValue());
                }
            });
            this.f4634F.m14906b(new InterfaceC21967a() { // from class: b2.b
                @Override // p632u0.InterfaceC21967a
                public final Object apply(Object obj) {
                    return this.f11638a.m5297H(((Float) obj).floatValue());
                }
            });
            this.f4635G.m14906b(new InterfaceC21967a() { // from class: b2.c
                @Override // p632u0.InterfaceC21967a
                public final Object apply(Object obj) {
                    return this.f11640a.m5299J(((Float) obj).floatValue());
                }
            });
        } catch (RuntimeException e11) {
            if (runnable != null) {
                runnable.run();
            }
            throw e11;
        }
    }

    /* renamed from: O */
    public final void m5304O() {
        this.f4663x.m5399a(AbstractC1101a.m4333d(), this.f4664y);
    }

    /* renamed from: P */
    public final void m5305P() {
        this.f4663x.m5400c(this.f4664y);
    }

    /* renamed from: Q */
    public void m5306Q(ImageCapture.C0941g c0941g, Executor executor, ImageCapture.InterfaceC0940f interfaceC0940f) {
        AbstractC1116o.m4401a();
        AbstractC1614i.m7171j(m5334v(), "Camera not initialized.");
        AbstractC1614i.m7171j(m5336x(), "ImageCapture disabled.");
        m5307R();
        m5313X(c0941g);
        this.f4644e.m3595D0(c0941g, executor, interfaceC0940f);
    }

    /* renamed from: R */
    public final void m5307R() {
        if (m5327o() == 3) {
            if (m5329q() == null || m5329q().m5426b() == null) {
                throw new IllegalStateException("No window set in PreviewView despite setting FLASH_MODE_SCREEN");
            }
        }
    }

    /* renamed from: S */
    public final void m5308S() {
        m5311V();
        m5310U(Integer.valueOf(m5328p()));
        m5309T(Integer.valueOf(this.f4650k.m3546h0()), Integer.valueOf(this.f4650k.m3547i0()), Integer.valueOf(this.f4650k.m3550k0()));
        m5312W();
    }

    /* renamed from: T */
    public final void m5309T(Integer num, Integer num2, Integer num3) {
        ImageAnalysis.InterfaceC0932a interfaceC0932a;
        AbstractC1116o.m4401a();
        if (m5334v()) {
            this.f4660u.mo14915d(this.f4650k);
        }
        ImageAnalysis imageAnalysisM5320h = m5320h(num, num2, num3);
        this.f4650k = imageAnalysisM5320h;
        Executor executor = this.f4647h;
        if (executor == null || (interfaceC0932a = this.f4649j) == null) {
            return;
        }
        imageAnalysisM5320h.m3553n0(executor, interfaceC0932a);
    }

    /* renamed from: U */
    public final void m5310U(Integer num) {
        if (m5334v()) {
            this.f4660u.mo14915d(this.f4644e);
        }
        int iM3607m0 = this.f4644e.m3607m0();
        this.f4644e = m5321i(num);
        m5296G(iM3607m0);
    }

    /* renamed from: V */
    public final void m5311V() {
        if (m5334v()) {
            this.f4660u.mo14915d(this.f4642c);
        }
        C1149l1 c1149l1M5322j = m5322j();
        this.f4642c = c1149l1M5322j;
        C1149l1.c cVar = this.f4662w;
        if (cVar != null) {
            c1149l1M5322j.m4592i0(cVar);
        }
    }

    /* renamed from: W */
    public final void m5312W() {
        if (m5334v()) {
            this.f4660u.mo14915d(this.f4652m);
        }
        this.f4652m = m5324l();
    }

    /* renamed from: X */
    public void m5313X(ImageCapture.C0941g c0941g) {
        if (this.f4640a.m3491d() == null || c0941g.m3651d().m3641c()) {
            return;
        }
        c0941g.m3651d().m3643e(this.f4640a.m3491d().intValue() == 0);
    }

    /* renamed from: Y */
    public void m5314Y(Matrix matrix) {
        AbstractC1116o.m4401a();
        ImageAnalysis.InterfaceC0932a interfaceC0932a = this.f4649j;
        if (interfaceC0932a != null && interfaceC0932a.mo3558b() == 1) {
            this.f4649j.mo3559c(matrix);
        }
    }

    /* renamed from: Z */
    public void m5315Z() {
        ScreenFlashUiInfo screenFlashUiInfoM5329q = m5329q();
        if (screenFlashUiInfoM5329q == null) {
            AbstractC0967c1.m3806a("CameraController", "No ScreenFlash instance set yet, need to wait for controller to be set to either ScreenFlashView or PreviewView");
            this.f4644e.m3618y0(f4628L);
            return;
        }
        this.f4644e.m3618y0(screenFlashUiInfoM5329q.m5426b());
        AbstractC0967c1.m3806a("CameraController", "Set ScreenFlash instance to ImageCapture, provided by " + screenFlashUiInfoM5329q.m5425a().name());
    }

    /* renamed from: d */
    public void m5316d(C1149l1.c cVar, ViewPort viewPort) {
        AbstractC1116o.m4401a();
        if (this.f4662w != cVar) {
            this.f4662w = cVar;
            this.f4642c.m4592i0(cVar);
        }
        boolean z11 = this.f4661v == null || m5331s(viewPort) != m5331s(this.f4661v);
        this.f4661v = viewPort;
        m5304O();
        if (z11) {
            m5308S();
        }
        m5302M();
    }

    /* renamed from: e */
    public void m5317e() {
        AbstractC1116o.m4401a();
        ImageAnalysis.InterfaceC0932a interfaceC0932a = this.f4649j;
        this.f4647h = null;
        this.f4649j = null;
        this.f4650k.m3543e0();
        m5293D(interfaceC0932a, null);
    }

    /* renamed from: f */
    public void m5318f() {
        AbstractC1116o.m4401a();
        InterfaceC3274w interfaceC3274w = this.f4660u;
        if (interfaceC3274w != null) {
            interfaceC3274w.mo14915d(this.f4642c, this.f4644e, this.f4650k, this.f4652m);
        }
        this.f4642c.m4592i0(null);
        this.f4659t = null;
        this.f4662w = null;
        this.f4661v = null;
        m5305P();
    }

    /* renamed from: g */
    public final void m5319g(ImageOutputConfig.InterfaceC0996a interfaceC0996a, ResolutionSelector resolutionSelector, OutputSize outputSize) {
        AspectRatioStrategy aspectRatioStrategyM5331s;
        if (resolutionSelector != null) {
            interfaceC0996a.mo3564c(resolutionSelector);
            return;
        }
        ViewPort viewPort = this.f4661v;
        if (viewPort == null || (aspectRatioStrategyM5331s = m5331s(viewPort)) == null) {
            return;
        }
        interfaceC0996a.mo3564c(new ResolutionSelector.C1180a().m4699d(aspectRatioStrategyM5331s).m4697a());
    }

    /* renamed from: h */
    public final ImageAnalysis m5320h(Integer num, Integer num2, Integer num3) {
        ImageAnalysis.C0933b c0933b = new ImageAnalysis.C0933b();
        if (num != null) {
            c0933b.m3570j(num.intValue());
        }
        if (num2 != null) {
            c0933b.m3574n(num2.intValue());
        }
        if (num3 != null) {
            c0933b.m3575o(num3.intValue());
        }
        m5319g(c0933b, this.f4651l, null);
        Executor executor = this.f4648i;
        if (executor != null) {
            c0933b.m3569i(executor);
        }
        return c0933b.m3567f();
    }

    /* renamed from: i */
    public final ImageCapture m5321i(Integer num) {
        ImageCapture.C0936b c0936b = new ImageCapture.C0936b();
        if (num != null) {
            c0936b.m3626i(num.intValue());
        }
        m5319g(c0936b, this.f4645f, null);
        Executor executor = this.f4646g;
        if (executor != null) {
            c0936b.m3629l(executor);
        }
        return c0936b.m3624f();
    }

    /* renamed from: j */
    public final C1149l1 m5322j() {
        C1149l1.a aVar = new C1149l1.a();
        m5319g(aVar, this.f4643d, null);
        aVar.m4600j(this.f4657r);
        return aVar.m4597f();
    }

    /* renamed from: k */
    public C0973d2 m5323k() {
        if (!m5334v()) {
            AbstractC0967c1.m3806a("CameraController", "Camera not initialized.");
            return null;
        }
        if (!m5337y()) {
            AbstractC0967c1.m3806a("CameraController", "PreviewView not attached to CameraController.");
            return null;
        }
        C0973d2.a aVarM3839b = new C0973d2.a().m3839b(this.f4642c);
        if (m5336x()) {
            aVarM3839b.m3839b(this.f4644e);
        } else {
            this.f4660u.mo14915d(this.f4644e);
        }
        if (m5335w()) {
            aVarM3839b.m3839b(this.f4650k);
        } else {
            this.f4660u.mo14915d(this.f4650k);
        }
        if (m5290A()) {
            aVarM3839b.m3839b(this.f4652m);
        } else {
            this.f4660u.mo14915d(this.f4652m);
        }
        aVarM3839b.m3842e(this.f4661v);
        Iterator it = this.f4636H.iterator();
        while (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            aVarM3839b.m3838a(null);
        }
        return aVarM3839b.m3840c();
    }

    /* renamed from: l */
    public final C1333n0 m5324l() {
        int iM5330r;
        Recorder.C1234e c1234eM4911e = new Recorder.C1234e().m4911e(this.f4654o);
        ViewPort viewPort = this.f4661v;
        if (viewPort != null && this.f4654o == Recorder.f4200h0 && (iM5330r = m5330r(viewPort)) != -1) {
            c1234eM4911e.m4910d(iM5330r);
        }
        return new C1333n0.d(c1234eM4911e.m4909c()).m5271p(this.f4658s).m5267l(this.f4655p).m5266k(this.f4656q).m5263f();
    }

    /* renamed from: m */
    public InterfaceFutureC11769o m5325m(boolean z11) {
        AbstractC1116o.m4401a();
        return !m5333u() ? this.f4633E.m14907c(Boolean.valueOf(z11)) : this.f4659t.mo2619c().mo3334h(z11);
    }

    /* renamed from: n */
    public CameraControl m5326n() {
        AbstractC1116o.m4401a();
        InterfaceC1147l interfaceC1147l = this.f4659t;
        if (interfaceC1147l == null) {
            return null;
        }
        return interfaceC1147l.mo2619c();
    }

    /* renamed from: o */
    public int m5327o() {
        AbstractC1116o.m4401a();
        return this.f4644e.m3607m0();
    }

    /* renamed from: p */
    public int m5328p() {
        AbstractC1116o.m4401a();
        return this.f4644e.m3606l0();
    }

    /* renamed from: q */
    public ScreenFlashUiInfo m5329q() {
        Map map = this.f4639K;
        ScreenFlashUiInfo.ProviderType providerType = ScreenFlashUiInfo.ProviderType.SCREEN_FLASH_VIEW;
        if (map.get(providerType) != null) {
            return (ScreenFlashUiInfo) this.f4639K.get(providerType);
        }
        Map map2 = this.f4639K;
        ScreenFlashUiInfo.ProviderType providerType2 = ScreenFlashUiInfo.ProviderType.PREVIEW_VIEW;
        if (map2.get(providerType2) != null) {
            return (ScreenFlashUiInfo) this.f4639K.get(providerType2);
        }
        return null;
    }

    /* renamed from: r */
    public final int m5330r(ViewPort viewPort) {
        int iM4321b = viewPort == null ? 0 : AbstractC1096c.m4321b(viewPort.m3775c());
        InterfaceC3274w interfaceC3274w = this.f4660u;
        int iMo3246a = interfaceC3274w == null ? 0 : interfaceC3274w.mo14914c(this.f4640a).mo3246a();
        InterfaceC3274w interfaceC3274w2 = this.f4660u;
        int iM4320a = AbstractC1096c.m4320a(iM4321b, iMo3246a, interfaceC3274w2 == null || interfaceC3274w2.mo14914c(this.f4640a).mo3250e() == 1);
        Rational rationalM3773a = viewPort.m3773a();
        if (iM4320a == 90 || iM4320a == 270) {
            rationalM3773a = new Rational(rationalM3773a.getDenominator(), rationalM3773a.getNumerator());
        }
        if (rationalM3773a.equals(new Rational(4, 3))) {
            return 0;
        }
        return rationalM3773a.equals(new Rational(16, 9)) ? 1 : -1;
    }

    /* renamed from: s */
    public final AspectRatioStrategy m5331s(ViewPort viewPort) {
        int iM5330r = m5330r(viewPort);
        if (iM5330r != -1) {
            return new AspectRatioStrategy(iM5330r, 1);
        }
        return null;
    }

    /* renamed from: t */
    public LiveData m5332t() {
        AbstractC1116o.m4401a();
        return this.f4630B;
    }

    /* renamed from: u */
    public final boolean m5333u() {
        return this.f4659t != null;
    }

    /* renamed from: v */
    public final boolean m5334v() {
        return this.f4660u != null;
    }

    /* renamed from: w */
    public boolean m5335w() {
        AbstractC1116o.m4401a();
        return m5338z(2);
    }

    /* renamed from: x */
    public boolean m5336x() {
        AbstractC1116o.m4401a();
        return m5338z(1);
    }

    /* renamed from: y */
    public final boolean m5337y() {
        return (this.f4662w == null || this.f4661v == null) ? false : true;
    }

    /* renamed from: z */
    public final boolean m5338z(int i11) {
        return (i11 & this.f4641b) != 0;
    }

    public CameraController(Context context, InterfaceFutureC11769o interfaceFutureC11769o) {
        this.f4640a = CameraSelector.f3283d;
        this.f4641b = 3;
        this.f4653n = new HashMap();
        this.f4654o = Recorder.f4200h0;
        this.f4655p = 0;
        DynamicRange dynamicRange = DynamicRange.f3304c;
        this.f4656q = dynamicRange;
        this.f4657r = dynamicRange;
        this.f4658s = AbstractC1070p2.f3804a;
        this.f4665z = true;
        this.f4629A = true;
        this.f4630B = new C3257i();
        this.f4631C = new C3257i();
        this.f4632D = new C2141c0(0);
        this.f4633E = new C3263l();
        this.f4634F = new C3263l();
        this.f4635G = new C3263l();
        this.f4636H = new HashSet();
        this.f4639K = new HashMap();
        Context contextM4323a = AbstractC1098e.m4323a(context);
        this.f4637I = contextM4323a;
        this.f4642c = m5322j();
        this.f4644e = m5321i(null);
        this.f4650k = m5320h(null, null, null);
        this.f4652m = m5324l();
        this.f4638J = AbstractC15002n.m52428x(interfaceFutureC11769o, new InterfaceC21967a() { // from class: b2.f
            @Override // p632u0.InterfaceC21967a
            public final Object apply(Object obj) {
                return CameraController.m5287a(this.f11648a, (InterfaceC3274w) obj);
            }
        }, AbstractC1101a.m4333d());
        this.f4663x = new C1366d(contextM4323a);
        this.f4664y = new C1366d.b() { // from class: b2.g
            @Override // androidx.camera.view.C1366d.b
            /* renamed from: a */
            public final void mo5401a(int i11) {
                CameraController.m5288b(this.f11650a, i11);
            }
        };
    }
}
