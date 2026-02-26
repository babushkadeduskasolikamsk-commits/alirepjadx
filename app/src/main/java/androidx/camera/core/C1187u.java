package androidx.camera.core;

import android.os.Handler;
import androidx.camera.core.impl.AbstractC1038h2;
import androidx.camera.core.impl.C1022d2;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.C1132y1;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.InterfaceC1081s1;
import androidx.camera.core.impl.InterfaceC1130y;
import androidx.camera.core.impl.InterfaceC1134z;
import androidx.camera.core.impl.UseCaseConfigFactory;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p285i1.AbstractC15247k;
import p285i1.InterfaceC15248l;
import p315j$.util.Objects;

/* renamed from: androidx.camera.core.u */
/* loaded from: classes3.dex */
public final class C1187u implements InterfaceC15248l {

    /* renamed from: J */
    public static final Config.AbstractC0993a f4110J = Config.AbstractC0993a.m3900a("camerax.core.appConfig.cameraFactoryProvider", InterfaceC1134z.a.class);

    /* renamed from: K */
    public static final Config.AbstractC0993a f4111K = Config.AbstractC0993a.m3900a("camerax.core.appConfig.deviceSurfaceManagerProvider", InterfaceC1130y.a.class);

    /* renamed from: L */
    public static final Config.AbstractC0993a f4112L = Config.AbstractC0993a.m3900a("camerax.core.appConfig.useCaseConfigFactoryProvider", UseCaseConfigFactory.InterfaceC1005b.class);

    /* renamed from: M */
    public static final Config.AbstractC0993a f4113M = Config.AbstractC0993a.m3900a("camerax.core.appConfig.cameraExecutor", Executor.class);

    /* renamed from: N */
    public static final Config.AbstractC0993a f4114N = Config.AbstractC0993a.m3900a("camerax.core.appConfig.schedulerHandler", Handler.class);

    /* renamed from: O */
    public static final Config.AbstractC0993a f4115O = Config.AbstractC0993a.m3900a("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);

    /* renamed from: P */
    public static final Config.AbstractC0993a f4116P = Config.AbstractC0993a.m3900a("camerax.core.appConfig.availableCamerasLimiter", CameraSelector.class);

    /* renamed from: Q */
    public static final Config.AbstractC0993a f4117Q = Config.AbstractC0993a.m3900a("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE);

    /* renamed from: R */
    public static final Config.AbstractC0993a f4118R = Config.AbstractC0993a.m3900a("camerax.core.appConfig.cameraProviderInitRetryPolicy", RetryPolicy.class);

    /* renamed from: S */
    public static final Config.AbstractC0993a f4119S = Config.AbstractC0993a.m3900a("camerax.core.appConfig.quirksSettings", C1022d2.class);

    /* renamed from: I */
    public final C1132y1 f4120I;

    /* renamed from: androidx.camera.core.u$a */
    public static final class a {

        /* renamed from: a */
        public final C1085t1 f4121a;

        public a() {
            this(C1085t1.m4272V());
        }

        /* renamed from: a */
        public C1187u m4715a() {
            return new C1187u(C1132y1.m4449U(this.f4121a));
        }

        /* renamed from: b */
        public final InterfaceC1081s1 m4716b() {
            return this.f4121a;
        }

        /* renamed from: c */
        public a m4717c(InterfaceC1134z.a aVar) {
            m4716b().mo4265o(C1187u.f4110J, aVar);
            return this;
        }

        /* renamed from: d */
        public a m4718d(InterfaceC1130y.a aVar) {
            m4716b().mo4265o(C1187u.f4111K, aVar);
            return this;
        }

        /* renamed from: e */
        public a m4719e(Class cls) {
            m4716b().mo4265o(InterfaceC15248l.f45166G, cls);
            if (m4716b().mo2769d(InterfaceC15248l.f45165F, null) == null) {
                m4720f(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* renamed from: f */
        public a m4720f(String str) {
            m4716b().mo4265o(InterfaceC15248l.f45165F, str);
            return this;
        }

        /* renamed from: g */
        public a m4721g(UseCaseConfigFactory.InterfaceC1005b interfaceC1005b) {
            m4716b().mo4265o(C1187u.f4112L, interfaceC1005b);
            return this;
        }

        public a(C1085t1 c1085t1) {
            this.f4121a = c1085t1;
            Class cls = (Class) c1085t1.mo2769d(InterfaceC15248l.f45166G, null);
            if (cls == null || cls.equals(CameraX.class)) {
                m4719e(CameraX.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* renamed from: androidx.camera.core.u$b */
    public interface b {
        C1187u getCameraXConfig();
    }

    public C1187u(C1132y1 c1132y1) {
        this.f4120I = c1132y1;
    }

    @Override // androidx.camera.core.impl.Config
    /* renamed from: K */
    public /* synthetic */ Config.OptionPriority mo2761K(Config.AbstractC0993a abstractC0993a) {
        return AbstractC1038h2.m4104c(this, abstractC0993a);
    }

    /* renamed from: S */
    public CameraSelector m4706S(CameraSelector cameraSelector) {
        return (CameraSelector) this.f4120I.mo2769d(f4116P, cameraSelector);
    }

    /* renamed from: T */
    public Executor m4707T(Executor executor) {
        return (Executor) this.f4120I.mo2769d(f4113M, executor);
    }

    /* renamed from: U */
    public InterfaceC1134z.a m4708U(InterfaceC1134z.a aVar) {
        return (InterfaceC1134z.a) this.f4120I.mo2769d(f4110J, aVar);
    }

    /* renamed from: V */
    public long m4709V() {
        return ((Long) this.f4120I.mo2769d(f4117Q, -1L)).longValue();
    }

    /* renamed from: W */
    public RetryPolicy m4710W() {
        RetryPolicy retryPolicy = (RetryPolicy) this.f4120I.mo2769d(f4118R, RetryPolicy.f3373b);
        Objects.requireNonNull(retryPolicy);
        return retryPolicy;
    }

    /* renamed from: X */
    public InterfaceC1130y.a m4711X(InterfaceC1130y.a aVar) {
        return (InterfaceC1130y.a) this.f4120I.mo2769d(f4111K, aVar);
    }

    /* renamed from: Y */
    public C1022d2 m4712Y() {
        return (C1022d2) this.f4120I.mo2769d(f4119S, null);
    }

    /* renamed from: Z */
    public Handler m4713Z(Handler handler) {
        return (Handler) this.f4120I.mo2769d(f4114N, handler);
    }

    @Override // androidx.camera.core.impl.InterfaceC1042i2, androidx.camera.core.impl.Config
    /* renamed from: a */
    public /* synthetic */ Object mo2766a(Config.AbstractC0993a abstractC0993a) {
        return AbstractC1038h2.m4107f(this, abstractC0993a);
    }

    /* renamed from: a0 */
    public UseCaseConfigFactory.InterfaceC1005b m4714a0(UseCaseConfigFactory.InterfaceC1005b interfaceC1005b) {
        return (UseCaseConfigFactory.InterfaceC1005b) this.f4120I.mo2769d(f4112L, interfaceC1005b);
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

    @Override // androidx.camera.core.impl.InterfaceC1042i2
    public Config getConfig() {
        return this.f4120I;
    }

    @Override // p285i1.InterfaceC15248l
    public /* synthetic */ String getTargetName() {
        return AbstractC15247k.m53144a(this);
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
}
