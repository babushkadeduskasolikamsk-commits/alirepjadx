package androidx.camera.video;

import android.graphics.Rect;
import android.media.MediaCodec;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.AbstractC0958a0;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.AbstractC1059n;
import androidx.camera.core.impl.AbstractC1060n0;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.C1132y1;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1037h1;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.camera.core.impl.InterfaceC1081s1;
import androidx.camera.core.impl.InterfaceC1124w1;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.Timebase;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.core.processing.SurfaceProcessorNode;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import androidx.camera.video.C1333n0;
import androidx.camera.video.StreamInfo;
import androidx.camera.video.VideoOutput;
import androidx.camera.video.internal.compat.quirk.SizeCannotEncodeVideoQuirk;
import androidx.camera.video.internal.encoder.C1269c1;
import androidx.camera.video.internal.encoder.C1293k1;
import androidx.camera.video.internal.encoder.InterfaceC1287i1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p006a2.C0068d;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;
import p285i1.InterfaceC15248l;
import p315j$.util.Objects;
import p351k1.AbstractC17632d;
import p405m1.AbstractC19013c;
import p420n1.C19311k0;
import p420n1.C19326s;
import p481p1.AbstractC20006e;
import p632u0.InterfaceC21967a;
import p664v1.C22326a;
import p694w1.AbstractC22624f;
import p729x1.AbstractC22873c;
import p766y1.AbstractC23099c;
import p801z1.AbstractC23296b;

/* renamed from: androidx.camera.video.n0 */
/* loaded from: classes3.dex */
public final class C1333n0 extends UseCase {

    /* renamed from: D */
    public static final e f4562D = new e();

    /* renamed from: A */
    public f f4563A;

    /* renamed from: B */
    public SessionConfig.C0999c f4564B;

    /* renamed from: C */
    public final InterfaceC1124w1.a f4565C;

    /* renamed from: p */
    public DeferrableSurface f4566p;

    /* renamed from: q */
    public C19311k0 f4567q;

    /* renamed from: r */
    public StreamInfo f4568r;

    /* renamed from: s */
    public SessionConfig.C0998b f4569s;

    /* renamed from: t */
    public InterfaceFutureC11769o f4570t;

    /* renamed from: u */
    public SurfaceRequest f4571u;

    /* renamed from: v */
    public VideoOutput.SourceState f4572v;

    /* renamed from: w */
    public SurfaceProcessorNode f4573w;

    /* renamed from: x */
    public Rect f4574x;

    /* renamed from: y */
    public int f4575y;

    /* renamed from: z */
    public boolean f4576z;

    /* renamed from: androidx.camera.video.n0$a */
    public class a implements InterfaceC1124w1.a {
        public a() {
        }

        @Override // androidx.camera.core.impl.InterfaceC1124w1.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4082a(StreamInfo streamInfo) {
            if (streamInfo == null) {
                throw new IllegalArgumentException("StreamInfo can't be null");
            }
            if (C1333n0.this.f4572v == VideoOutput.SourceState.INACTIVE) {
                return;
            }
            AbstractC0967c1.m3806a("VideoCapture", "Stream info update: old: " + C1333n0.this.f4568r + " new: " + streamInfo);
            C1333n0 c1333n0 = C1333n0.this;
            StreamInfo streamInfo2 = c1333n0.f4568r;
            c1333n0.f4568r = streamInfo;
            AbstractC1070p2 abstractC1070p2 = (AbstractC1070p2) AbstractC1614i.m7168g(c1333n0.m3754e());
            if (C1333n0.this.m5243H0(streamInfo2.mo4928a(), streamInfo.mo4928a()) || C1333n0.this.m5250W0(streamInfo2, streamInfo)) {
                C1333n0.this.m5245J0();
                return;
            }
            if ((streamInfo2.mo4928a() != -1 && streamInfo.mo4928a() == -1) || (streamInfo2.mo4928a() == -1 && streamInfo.mo4928a() != -1)) {
                C1333n0 c1333n02 = C1333n0.this;
                c1333n02.m5254t0(c1333n02.f4569s, streamInfo, abstractC1070p2);
                C1333n0 c1333n03 = C1333n0.this;
                c1333n03.m3747X(AbstractC0958a0.m3789a(new Object[]{c1333n03.f4569s.m3995o()}));
                C1333n0.this.m3739G();
                return;
            }
            if (streamInfo2.mo4930c() != streamInfo.mo4930c()) {
                C1333n0 c1333n04 = C1333n0.this;
                c1333n04.m5254t0(c1333n04.f4569s, streamInfo, abstractC1070p2);
                C1333n0 c1333n05 = C1333n0.this;
                c1333n05.m3747X(AbstractC0958a0.m3789a(new Object[]{c1333n05.f4569s.m3995o()}));
                C1333n0.this.m3741I();
            }
        }

        @Override // androidx.camera.core.impl.InterfaceC1124w1.a
        public void onError(Throwable th2) {
            AbstractC0967c1.m3818m("VideoCapture", "Receive onError from StreamState observer", th2);
        }
    }

    /* renamed from: androidx.camera.video.n0$b */
    public class b extends AbstractC1059n {

        /* renamed from: a */
        public boolean f4578a = true;

        /* renamed from: b */
        public final /* synthetic */ AtomicBoolean f4579b;

        /* renamed from: c */
        public final /* synthetic */ CallbackToFutureAdapter.C1421a f4580c;

        /* renamed from: d */
        public final /* synthetic */ SessionConfig.C0998b f4581d;

        public b(AtomicBoolean atomicBoolean, CallbackToFutureAdapter.C1421a c1421a, SessionConfig.C0998b c0998b) {
            this.f4579b = atomicBoolean;
            this.f4580c = c1421a;
            this.f4581d = c0998b;
        }

        /* renamed from: e */
        public static /* synthetic */ void m5259e(b bVar, SessionConfig.C0998b c0998b) {
            bVar.getClass();
            c0998b.m3998s(bVar);
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: b */
        public void mo3351b(int i11, InterfaceC1071q interfaceC1071q) {
            Object objM4269d;
            super.mo3351b(i11, interfaceC1071q);
            if (this.f4578a) {
                this.f4578a = false;
                AbstractC0967c1.m3806a("VideoCapture", "cameraCaptureResult timestampNs = " + interfaceC1071q.getTimestamp() + ", current system uptimeMs = " + SystemClock.uptimeMillis() + ", current system realtimeMs = " + SystemClock.elapsedRealtime());
            }
            if (this.f4579b.get() || (objM4269d = interfaceC1071q.mo3149b().m4269d("androidx.camera.video.VideoCapture.streamUpdate")) == null || ((Integer) objM4269d).intValue() != this.f4580c.hashCode() || !this.f4580c.m5632c(null) || this.f4579b.getAndSet(true)) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceM4333d = AbstractC1101a.m4333d();
            final SessionConfig.C0998b c0998b = this.f4581d;
            scheduledExecutorServiceM4333d.execute(new Runnable() { // from class: androidx.camera.video.o0
                @Override // java.lang.Runnable
                public final void run() {
                    C1333n0.b.m5259e(this.f4595a, c0998b);
                }
            });
        }
    }

    /* renamed from: androidx.camera.video.n0$c */
    public class c implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceFutureC11769o f4583a;

        /* renamed from: b */
        public final /* synthetic */ boolean f4584b;

        public c(InterfaceFutureC11769o interfaceFutureC11769o, boolean z11) {
            this.f4583a = interfaceFutureC11769o;
            this.f4584b = z11;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r32) {
            InterfaceFutureC11769o interfaceFutureC11769o = this.f4583a;
            C1333n0 c1333n0 = C1333n0.this;
            if (interfaceFutureC11769o != c1333n0.f4570t || c1333n0.f4572v == VideoOutput.SourceState.INACTIVE) {
                return;
            }
            c1333n0.m5246O0(this.f4584b ? VideoOutput.SourceState.ACTIVE_STREAMING : VideoOutput.SourceState.ACTIVE_NON_STREAMING);
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            if (th2 instanceof CancellationException) {
                return;
            }
            AbstractC0967c1.m3809d("VideoCapture", "Surface update completed with unexpected exception", th2);
        }
    }

    /* renamed from: androidx.camera.video.n0$d */
    public static final class d implements InterfaceC1010a3.a, ImageOutputConfig.InterfaceC0996a {

        /* renamed from: a */
        public final C1085t1 f4586a;

        public d(VideoOutput videoOutput) {
            this(m5261g(videoOutput));
        }

        /* renamed from: g */
        public static C1085t1 m5261g(VideoOutput videoOutput) {
            C1085t1 c1085t1M4272V = C1085t1.m4272V();
            c1085t1M4272V.mo4265o(C22326a.f66370J, videoOutput);
            return c1085t1M4272V;
        }

        /* renamed from: h */
        public static d m5262h(Config config) {
            return new d(C1085t1.m4273W(config));
        }

        @Override // androidx.camera.core.InterfaceC1193w
        /* renamed from: a */
        public InterfaceC1081s1 mo3562a() {
            return this.f4586a;
        }

        /* renamed from: f */
        public C1333n0 m5263f() {
            return new C1333n0(mo3566e());
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public C22326a mo3566e() {
            return new C22326a(C1132y1.m4449U(this.f4586a));
        }

        /* renamed from: j */
        public d m5265j(UseCaseConfigFactory.CaptureType captureType) {
            mo3562a().mo4265o(InterfaceC1010a3.f3617B, captureType);
            return this;
        }

        /* renamed from: k */
        public d m5266k(DynamicRange dynamicRange) {
            mo3562a().mo4265o(InterfaceC1037h1.f3709i, dynamicRange);
            return this;
        }

        /* renamed from: l */
        public d m5267l(int i11) {
            mo3562a().mo4265o(ImageOutputConfig.f3577m, Integer.valueOf(i11));
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.InterfaceC0996a
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public d mo3564c(ResolutionSelector resolutionSelector) {
            mo3562a().mo4265o(ImageOutputConfig.f3582r, resolutionSelector);
            return this;
        }

        /* renamed from: n */
        public d m5269n(int i11) {
            mo3562a().mo4265o(InterfaceC1010a3.f3624x, Integer.valueOf(i11));
            return this;
        }

        /* renamed from: o */
        public d m5270o(Class cls) {
            mo3562a().mo4265o(InterfaceC15248l.f45166G, cls);
            if (mo3562a().mo2769d(InterfaceC15248l.f45165F, null) == null) {
                m5272q(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* renamed from: p */
        public d m5271p(Range range) {
            mo3562a().mo4265o(InterfaceC1010a3.f3625y, range);
            return this;
        }

        /* renamed from: q */
        public d m5272q(String str) {
            mo3562a().mo4265o(InterfaceC15248l.f45165F, str);
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.InterfaceC0996a
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public d mo3565d(Size size) {
            throw new UnsupportedOperationException("setTargetResolution is not supported.");
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.InterfaceC0996a
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public d mo3563b(int i11) {
            mo3562a().mo4265o(ImageOutputConfig.f3575k, Integer.valueOf(i11));
            return this;
        }

        /* renamed from: t */
        public d m5275t(InterfaceC21967a interfaceC21967a) {
            mo3562a().mo4265o(C22326a.f66371K, interfaceC21967a);
            return this;
        }

        public d(C1085t1 c1085t1) {
            this.f4586a = c1085t1;
            if (!c1085t1.mo2767b(C22326a.f66370J)) {
                throw new IllegalArgumentException("VideoOutput is required");
            }
            Class cls = (Class) c1085t1.mo2769d(InterfaceC15248l.f45166G, null);
            if (cls == null || cls.equals(C1333n0.class)) {
                m5265j(UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE);
                m5270o(C1333n0.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* renamed from: androidx.camera.video.n0$e */
    public static final class e {

        /* renamed from: a */
        public static final VideoOutput f4587a;

        /* renamed from: b */
        public static final C22326a f4588b;

        /* renamed from: c */
        public static final InterfaceC21967a f4589c;

        /* renamed from: d */
        public static final Range f4590d;

        /* renamed from: e */
        public static final DynamicRange f4591e;

        static {
            VideoOutput videoOutput = new VideoOutput() { // from class: androidx.camera.video.p0
                @Override // androidx.camera.video.VideoOutput
                /* renamed from: a */
                public final void mo4881a(SurfaceRequest surfaceRequest) {
                    surfaceRequest.m3716x();
                }

                @Override // androidx.camera.video.VideoOutput
                /* renamed from: b */
                public /* synthetic */ void mo4883b(SurfaceRequest surfaceRequest, Timebase timebase) {
                    AbstractC1353x0.m5285f(this, surfaceRequest, timebase);
                }

                @Override // androidx.camera.video.VideoOutput
                /* renamed from: c */
                public /* synthetic */ InterfaceC1124w1 mo4885c() {
                    return AbstractC1353x0.m5281b(this);
                }

                @Override // androidx.camera.video.VideoOutput
                /* renamed from: d */
                public /* synthetic */ InterfaceC1124w1 mo4886d() {
                    return AbstractC1353x0.m5282c(this);
                }

                @Override // androidx.camera.video.VideoOutput
                /* renamed from: e */
                public /* synthetic */ void mo4888e(VideoOutput.SourceState sourceState) {
                    AbstractC1353x0.m5284e(this, sourceState);
                }

                @Override // androidx.camera.video.VideoOutput
                /* renamed from: f */
                public /* synthetic */ InterfaceC1249f0 mo4890f(CameraInfo cameraInfo) {
                    return AbstractC1353x0.m5280a(this, cameraInfo);
                }

                @Override // androidx.camera.video.VideoOutput
                /* renamed from: g */
                public /* synthetic */ InterfaceC1124w1 mo4892g() {
                    return AbstractC1353x0.m5283d(this);
                }
            };
            f4587a = videoOutput;
            InterfaceC21967a interfaceC21967a = C1293k1.f4484d;
            f4589c = interfaceC21967a;
            f4590d = new Range(30, 30);
            DynamicRange dynamicRange = DynamicRange.f3305d;
            f4591e = dynamicRange;
            f4588b = new d(videoOutput).m5269n(5).m5275t(interfaceC21967a).m5266k(dynamicRange).mo3566e();
        }

        /* renamed from: a */
        public C22326a m5276a() {
            return f4588b;
        }
    }

    /* renamed from: androidx.camera.video.n0$f */
    public static class f implements InterfaceC1124w1.a {

        /* renamed from: a */
        public CameraControlInternal f4592a;

        /* renamed from: b */
        public boolean f4593b = false;

        public f(CameraControlInternal cameraControlInternal) {
            this.f4592a = cameraControlInternal;
        }

        /* renamed from: b */
        public void m5277b() {
            AbstractC1614i.m7171j(AbstractC1116o.m4403c(), "SourceStreamRequirementObserver can be closed from main thread only");
            AbstractC0967c1.m3806a("VideoCapture", "SourceStreamRequirementObserver#close: mIsSourceStreamRequired = " + this.f4593b);
            if (this.f4592a == null) {
                AbstractC0967c1.m3806a("VideoCapture", "SourceStreamRequirementObserver#close: Already closed!");
            } else {
                m5279d(false);
                this.f4592a = null;
            }
        }

        @Override // androidx.camera.core.impl.InterfaceC1124w1.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo4082a(Boolean bool) {
            AbstractC1614i.m7171j(AbstractC1116o.m4403c(), "SourceStreamRequirementObserver can be updated from main thread only");
            m5279d(Boolean.TRUE.equals(bool));
        }

        /* renamed from: d */
        public final void m5279d(boolean z11) {
            if (this.f4593b == z11) {
                return;
            }
            this.f4593b = z11;
            CameraControlInternal cameraControlInternal = this.f4592a;
            if (cameraControlInternal == null) {
                AbstractC0967c1.m3806a("VideoCapture", "SourceStreamRequirementObserver#isSourceStreamRequired: Received new data despite being closed already");
            } else if (z11) {
                cameraControlInternal.mo3340k();
            } else {
                cameraControlInternal.mo3322b();
            }
        }

        @Override // androidx.camera.core.impl.InterfaceC1124w1.a
        public void onError(Throwable th2) {
            AbstractC0967c1.m3818m("VideoCapture", "SourceStreamRequirementObserver#onError", th2);
        }
    }

    public C1333n0(C22326a c22326a) {
        super(c22326a);
        this.f4568r = StreamInfo.f4286a;
        this.f4569s = new SessionConfig.C0998b();
        this.f4570t = null;
        this.f4572v = VideoOutput.SourceState.INACTIVE;
        this.f4576z = false;
        this.f4565C = new a();
    }

    /* renamed from: A0 */
    public static InterfaceC1287i1 m5208A0(InterfaceC21967a interfaceC21967a, AbstractC22624f abstractC22624f, DynamicRange dynamicRange, MediaSpec mediaSpec, Size size, Range range) {
        InterfaceC1287i1 interfaceC1287i1M5211M0;
        int iM60978b;
        if (dynamicRange.m3523e()) {
            return m5211M0(interfaceC21967a, abstractC22624f, mediaSpec, size, dynamicRange, range);
        }
        InterfaceC1287i1 interfaceC1287i1 = null;
        int i11 = Integer.MIN_VALUE;
        for (EncoderProfilesProxy.VideoProfileProxy videoProfileProxy : abstractC22624f.mo3922b()) {
            if (AbstractC23296b.m73689f(videoProfileProxy, dynamicRange) && (interfaceC1287i1M5211M0 = m5211M0(interfaceC21967a, abstractC22624f, mediaSpec, size, new DynamicRange(AbstractC23296b.m73691h(videoProfileProxy.mo3938g()), AbstractC23296b.m73690g(videoProfileProxy.mo3933b())), range)) != null && (iM60978b = AbstractC19013c.m60978b(((Integer) interfaceC1287i1M5211M0.mo155i().getUpper()).intValue(), ((Integer) interfaceC1287i1M5211M0.mo156j().getUpper()).intValue())) > i11) {
                interfaceC1287i1 = interfaceC1287i1M5211M0;
                i11 = iM60978b;
            }
        }
        return interfaceC1287i1;
    }

    /* renamed from: K0 */
    public static Range m5209K0(AbstractC1070p2 abstractC1070p2) {
        Range rangeMo4147c = abstractC1070p2.mo4147c();
        return Objects.equals(rangeMo4147c, AbstractC1070p2.f3804a) ? e.f4590d : rangeMo4147c;
    }

    /* renamed from: L0 */
    public static Timebase m5210L0(CameraInternal cameraInternal, SurfaceProcessorNode surfaceProcessorNode) {
        return (surfaceProcessorNode == null && cameraInternal.mo2642o()) ? Timebase.UPTIME : cameraInternal.mo2634k().mo3258m();
    }

    /* renamed from: M0 */
    public static InterfaceC1287i1 m5211M0(InterfaceC21967a interfaceC21967a, AbstractC22624f abstractC22624f, MediaSpec mediaSpec, Size size, DynamicRange dynamicRange, Range range) {
        InterfaceC1287i1 interfaceC1287i1 = (InterfaceC1287i1) interfaceC21967a.apply(AbstractC23099c.m73074c(AbstractC23099c.m73075d(mediaSpec, dynamicRange, abstractC22624f), Timebase.UPTIME, mediaSpec.mo4831d(), size, dynamicRange, range));
        if (interfaceC1287i1 != null) {
            return C0068d.m146l(interfaceC1287i1, abstractC22624f != null ? new Size(abstractC22624f.mo72015h().mo3942k(), abstractC22624f.mo72015h().mo3939h()) : null);
        }
        AbstractC0967c1.m3817l("VideoCapture", "Can't find videoEncoderInfo");
        return null;
    }

    /* renamed from: N0 */
    private void m5212N0() {
        CameraInternal cameraInternalM3756g = m3756g();
        C19311k0 c19311k0 = this.f4567q;
        if (cameraInternalM3756g == null || c19311k0 == null) {
            return;
        }
        int iM5237B0 = m5237B0(cameraInternalM3756g);
        this.f4575y = iM5237B0;
        c19311k0.m61992z(iM5237B0, m3753d());
    }

    /* renamed from: S0 */
    public static boolean m5213S0(Rect rect, Size size) {
        return (size.getWidth() == rect.width() && size.getHeight() == rect.height()) ? false : true;
    }

    /* renamed from: T0 */
    public static boolean m5214T0(CameraInternal cameraInternal, C22326a c22326a) {
        return cameraInternal.mo2642o() && c22326a.m71213U();
    }

    /* renamed from: U0 */
    public static boolean m5215U0(CameraInternal cameraInternal) {
        if (cameraInternal.mo2642o()) {
            return AbstractC17632d.m57512b(AbstractC22873c.m72510c()) || AbstractC17632d.m57512b(cameraInternal.mo2634k().mo3252g());
        }
        return false;
    }

    /* renamed from: V0 */
    private boolean m5216V0(CameraInternal cameraInternal) {
        return cameraInternal.mo2642o() && m3735C(cameraInternal);
    }

    /* renamed from: b0 */
    public static /* synthetic */ int m5218b0(Rect rect, Size size, Size size2) {
        return (Math.abs(size.getWidth() - rect.width()) + Math.abs(size.getHeight() - rect.height())) - (Math.abs(size2.getWidth() - rect.width()) + Math.abs(size2.getHeight() - rect.height()));
    }

    /* renamed from: c0 */
    public static /* synthetic */ void m5219c0(C1333n0 c1333n0, DeferrableSurface deferrableSurface) {
        if (deferrableSurface == c1333n0.f4566p) {
            c1333n0.m5234v0();
        }
    }

    /* renamed from: e0 */
    public static /* synthetic */ void m5221e0(AtomicBoolean atomicBoolean, SessionConfig.C0998b c0998b, AbstractC1059n abstractC1059n) {
        AbstractC1614i.m7171j(AbstractC1116o.m4403c(), "Surface update cancellation should only occur on main thread.");
        atomicBoolean.set(true);
        c0998b.m3998s(abstractC1059n);
    }

    /* renamed from: f0 */
    public static /* synthetic */ Object m5222f0(C1333n0 c1333n0, final SessionConfig.C0998b c0998b, CallbackToFutureAdapter.C1421a c1421a) {
        c1333n0.getClass();
        c0998b.m3994n("androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(c1421a.hashCode()));
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final b bVar = c1333n0.new b(atomicBoolean, c1421a, c0998b);
        c1421a.m5630a(new Runnable() { // from class: androidx.camera.video.l0
            @Override // java.lang.Runnable
            public final void run() {
                C1333n0.m5221e0(atomicBoolean, c0998b, bVar);
            }
        }, AbstractC1101a.m4330a());
        c0998b.m3990j(bVar);
        return String.format("%s[0x%x]", "androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(c1421a.hashCode()));
    }

    /* renamed from: l0 */
    public static void m5228l0(Set set, int i11, int i12, Size size, InterfaceC1287i1 interfaceC1287i1) {
        if (i11 > size.getWidth() || i12 > size.getHeight()) {
            return;
        }
        try {
            set.add(new Size(i11, ((Integer) interfaceC1287i1.mo154h(i11).clamp(Integer.valueOf(i12))).intValue()));
        } catch (IllegalArgumentException e11) {
            AbstractC0967c1.m3818m("VideoCapture", "No supportedHeights for width: " + i11, e11);
        }
        try {
            set.add(new Size(((Integer) interfaceC1287i1.mo148b(i12).clamp(Integer.valueOf(i11))).intValue(), i12));
        } catch (IllegalArgumentException e12) {
            AbstractC0967c1.m3818m("VideoCapture", "No supportedWidths for height: " + i12, e12);
        }
    }

    /* renamed from: m0 */
    public static Rect m5229m0(Rect rect, int i11, boolean z11, InterfaceC1287i1 interfaceC1287i1) {
        SizeCannotEncodeVideoQuirk sizeCannotEncodeVideoQuirk = (SizeCannotEncodeVideoQuirk) AbstractC22873c.m72509b(SizeCannotEncodeVideoQuirk.class);
        if (sizeCannotEncodeVideoQuirk == null) {
            return rect;
        }
        if (!z11) {
            i11 = 0;
        }
        return sizeCannotEncodeVideoQuirk.m5048d(rect, i11, interfaceC1287i1);
    }

    /* renamed from: n0 */
    public static Rect m5230n0(final Rect rect, Size size, InterfaceC1287i1 interfaceC1287i1) {
        AbstractC0967c1.m3806a("VideoCapture", String.format("Adjust cropRect %s by width/height alignment %d/%d and supported widths %s / supported heights %s", AbstractC1117p.m4418n(rect), Integer.valueOf(interfaceC1287i1.mo152f()), Integer.valueOf(interfaceC1287i1.mo149c()), interfaceC1287i1.mo155i(), interfaceC1287i1.mo156j()));
        if ((!interfaceC1287i1.mo155i().contains((Range) Integer.valueOf(rect.width())) || !interfaceC1287i1.mo156j().contains((Range) Integer.valueOf(rect.height()))) && interfaceC1287i1.mo147a() && interfaceC1287i1.mo156j().contains((Range) Integer.valueOf(rect.width())) && interfaceC1287i1.mo155i().contains((Range) Integer.valueOf(rect.height()))) {
            interfaceC1287i1 = new C1269c1(interfaceC1287i1);
        }
        int iMo152f = interfaceC1287i1.mo152f();
        int iMo149c = interfaceC1287i1.mo149c();
        Range rangeMo155i = interfaceC1287i1.mo155i();
        Range rangeMo156j = interfaceC1287i1.mo156j();
        int iM5232r0 = m5232r0(rect.width(), iMo152f, rangeMo155i);
        int iM5233s0 = m5233s0(rect.width(), iMo152f, rangeMo155i);
        int iM5232r02 = m5232r0(rect.height(), iMo149c, rangeMo156j);
        int iM5233s02 = m5233s0(rect.height(), iMo149c, rangeMo156j);
        HashSet hashSet = new HashSet();
        m5228l0(hashSet, iM5232r0, iM5232r02, size, interfaceC1287i1);
        m5228l0(hashSet, iM5232r0, iM5233s02, size, interfaceC1287i1);
        m5228l0(hashSet, iM5233s0, iM5232r02, size, interfaceC1287i1);
        m5228l0(hashSet, iM5233s0, iM5233s02, size, interfaceC1287i1);
        if (hashSet.isEmpty()) {
            AbstractC0967c1.m3817l("VideoCapture", "Can't find valid cropped size");
            return rect;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        AbstractC0967c1.m3806a("VideoCapture", "candidatesList = " + arrayList);
        Collections.sort(arrayList, new Comparator() { // from class: androidx.camera.video.m0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C1333n0.m5218b0(rect, (Size) obj, (Size) obj2);
            }
        });
        AbstractC0967c1.m3806a("VideoCapture", "sorted candidatesList = " + arrayList);
        Size size2 = (Size) arrayList.get(0);
        int width = size2.getWidth();
        int height = size2.getHeight();
        if (width == rect.width() && height == rect.height()) {
            AbstractC0967c1.m3806a("VideoCapture", "No need to adjust cropRect because crop size is valid.");
            return rect;
        }
        AbstractC1614i.m7170i(width % 2 == 0 && height % 2 == 0 && width <= size.getWidth() && height <= size.getHeight());
        Rect rect2 = new Rect(rect);
        if (width != rect.width()) {
            int iMax = Math.max(0, rect.centerX() - (width / 2));
            rect2.left = iMax;
            int i11 = iMax + width;
            rect2.right = i11;
            if (i11 > size.getWidth()) {
                int width2 = size.getWidth();
                rect2.right = width2;
                rect2.left = width2 - width;
            }
        }
        if (height != rect.height()) {
            int iMax2 = Math.max(0, rect.centerY() - (height / 2));
            rect2.top = iMax2;
            int i12 = iMax2 + height;
            rect2.bottom = i12;
            if (i12 > size.getHeight()) {
                int height2 = size.getHeight();
                rect2.bottom = height2;
                rect2.top = height2 - height;
            }
        }
        AbstractC0967c1.m3806a("VideoCapture", String.format("Adjust cropRect from %s to %s", AbstractC1117p.m4418n(rect), AbstractC1117p.m4418n(rect2)));
        return rect2;
    }

    /* renamed from: q0 */
    public static int m5231q0(boolean z11, int i11, int i12, Range range) {
        int i13 = i11 % i12;
        if (i13 != 0) {
            i11 = z11 ? i11 - i13 : i11 + (i12 - i13);
        }
        return ((Integer) range.clamp(Integer.valueOf(i11))).intValue();
    }

    /* renamed from: r0 */
    public static int m5232r0(int i11, int i12, Range range) {
        return m5231q0(true, i11, i12, range);
    }

    /* renamed from: s0 */
    public static int m5233s0(int i11, int i12, Range range) {
        return m5231q0(false, i11, i12, range);
    }

    /* renamed from: v0 */
    private void m5234v0() {
        AbstractC1116o.m4401a();
        SessionConfig.C0999c c0999c = this.f4564B;
        if (c0999c != null) {
            c0999c.m4006b();
            this.f4564B = null;
        }
        DeferrableSurface deferrableSurface = this.f4566p;
        if (deferrableSurface != null) {
            deferrableSurface.mo3909d();
            this.f4566p = null;
        }
        SurfaceProcessorNode surfaceProcessorNode = this.f4573w;
        if (surfaceProcessorNode != null) {
            surfaceProcessorNode.m4622f();
            this.f4573w = null;
        }
        C19311k0 c19311k0 = this.f4567q;
        if (c19311k0 != null) {
            c19311k0.m61975i();
            this.f4567q = null;
        }
        this.f4574x = null;
        this.f4571u = null;
        this.f4568r = StreamInfo.f4286a;
        this.f4575y = 0;
        this.f4576z = false;
    }

    /* renamed from: y0 */
    public static Object m5235y0(InterfaceC1124w1 interfaceC1124w1, Object obj) {
        InterfaceFutureC11769o interfaceFutureC11769oMo4222b = interfaceC1124w1.mo4222b();
        if (!interfaceFutureC11769oMo4222b.isDone()) {
            return obj;
        }
        try {
            return interfaceFutureC11769oMo4222b.get();
        } catch (InterruptedException | ExecutionException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* renamed from: z0 */
    public static List m5236z0(C22326a c22326a, MediaSpec mediaSpec, DynamicRange dynamicRange, InterfaceC1249f0 interfaceC1249f0, List list, Map map) {
        AbstractC22624f abstractC22624fMo4956a;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Size size = (Size) it.next();
                if (!map.containsValue(size) && (abstractC22624fMo4956a = interfaceC1249f0.mo4956a(size, dynamicRange)) != null) {
                    InterfaceC21967a interfaceC21967aM71211S = c22326a.m71211S();
                    Range rangeMo2779w = c22326a.mo2779w(e.f4590d);
                    Objects.requireNonNull(rangeMo2779w);
                    MediaSpec mediaSpec2 = mediaSpec;
                    DynamicRange dynamicRange2 = dynamicRange;
                    InterfaceC1287i1 interfaceC1287i1M5208A0 = m5208A0(interfaceC21967aM71211S, abstractC22624fMo4956a, dynamicRange2, mediaSpec2, size, rangeMo2779w);
                    if (interfaceC1287i1M5208A0 != null && !interfaceC1287i1M5208A0.mo151e(size.getWidth(), size.getHeight())) {
                        it.remove();
                    }
                    dynamicRange = dynamicRange2;
                    mediaSpec = mediaSpec2;
                }
            }
        }
        return list;
    }

    /* renamed from: B0 */
    public final int m5237B0(CameraInternal cameraInternal) {
        boolean zM3735C = m3735C(cameraInternal);
        int iM3766r = m3766r(cameraInternal, zM3735C);
        if (!m5249R0()) {
            return iM3766r;
        }
        SurfaceRequest.AbstractC0953f abstractC0953fMo4929b = this.f4568r.mo4929b();
        Objects.requireNonNull(abstractC0953fMo4929b);
        int iMo3727b = abstractC0953fMo4929b.mo3727b();
        if (zM3735C != abstractC0953fMo4929b.mo3731f()) {
            iMo3727b = -iMo3727b;
        }
        return AbstractC1117p.m4426v(iM3766r - iMo3727b);
    }

    /* renamed from: C0 */
    public DynamicRange m5238C0() {
        return m3759j().mo2758E() ? m3759j().mo2757C() : e.f4591e;
    }

    /* renamed from: D0 */
    public final MediaSpec m5239D0() {
        return (MediaSpec) m5235y0(m5240E0().mo4885c(), null);
    }

    /* renamed from: E0 */
    public VideoOutput m5240E0() {
        return ((C22326a) m3759j()).m71212T();
    }

    /* renamed from: F0 */
    public final InterfaceC1249f0 m5241F0(CameraInfo cameraInfo) {
        return m5240E0().mo4890f(cameraInfo);
    }

    /* renamed from: G0 */
    public final boolean m5242G0(CameraInternal cameraInternal, C22326a c22326a, Rect rect, Size size) {
        m3760l();
        return m5214T0(cameraInternal, c22326a) || m5215U0(cameraInternal) || m5213S0(rect, size) || m5216V0(cameraInternal) || m5249R0();
    }

    /* renamed from: H0 */
    public boolean m5243H0(int i11, int i12) {
        Set set = StreamInfo.f4287b;
        return (set.contains(Integer.valueOf(i11)) || set.contains(Integer.valueOf(i12)) || i11 == i12) ? false : true;
    }

    /* renamed from: I0 */
    public final void m5244I0(C19311k0 c19311k0, CameraInternal cameraInternal, C22326a c22326a, Timebase timebase) {
        if (cameraInternal == m3756g()) {
            this.f4571u = c19311k0.m61977k(cameraInternal);
            c22326a.m71212T().mo4883b(this.f4571u, timebase);
            m5212N0();
        }
    }

    /* renamed from: J0 */
    public void m5245J0() {
        if (m3756g() == null) {
            return;
        }
        m5234v0();
        SessionConfig.C0998b c0998bM5257x0 = m5257x0((C22326a) m3759j(), (AbstractC1070p2) AbstractC1614i.m7168g(m3754e()));
        this.f4569s = c0998bM5257x0;
        m5254t0(c0998bM5257x0, this.f4568r, m3754e());
        m3747X(AbstractC0958a0.m3789a(new Object[]{this.f4569s.m3995o()}));
        m3739G();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: L */
    public InterfaceC1010a3 mo3537L(InterfaceC1012b0 interfaceC1012b0, InterfaceC1010a3.a aVar) {
        m5251X0(interfaceC1012b0, aVar);
        return aVar.mo3566e();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: M */
    public void mo3742M() {
        super.mo3742M();
        AbstractC0967c1.m3806a("VideoCapture", "VideoCapture#onStateAttached: cameraID = " + m3758i());
        if (m3754e() == null || this.f4571u != null) {
            return;
        }
        AbstractC1070p2 abstractC1070p2 = (AbstractC1070p2) AbstractC1614i.m7168g(m3754e());
        this.f4568r = (StreamInfo) m5235y0(m5240E0().mo4886d(), StreamInfo.f4286a);
        SessionConfig.C0998b c0998bM5257x0 = m5257x0((C22326a) m3759j(), abstractC1070p2);
        this.f4569s = c0998bM5257x0;
        m5254t0(c0998bM5257x0, this.f4568r, abstractC1070p2);
        m3747X(AbstractC0958a0.m3789a(new Object[]{this.f4569s.m3995o()}));
        m3737E();
        m5240E0().mo4886d().mo4223c(AbstractC1101a.m4333d(), this.f4565C);
        f fVar = this.f4563A;
        if (fVar != null) {
            fVar.m5277b();
        }
        this.f4563A = new f(m3757h());
        m5240E0().mo4892g().mo4223c(AbstractC1101a.m4333d(), this.f4563A);
        m5246O0(VideoOutput.SourceState.ACTIVE_NON_STREAMING);
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: N */
    public void mo3600N() {
        AbstractC0967c1.m3806a("VideoCapture", "VideoCapture#onStateDetached");
        AbstractC1614i.m7171j(AbstractC1116o.m4403c(), "VideoCapture can only be detached on the main thread.");
        if (this.f4563A != null) {
            m5240E0().mo4892g().mo4224d(this.f4563A);
            this.f4563A.m5277b();
            this.f4563A = null;
        }
        m5246O0(VideoOutput.SourceState.INACTIVE);
        m5240E0().mo4886d().mo4224d(this.f4565C);
        InterfaceFutureC11769o interfaceFutureC11769o = this.f4570t;
        if (interfaceFutureC11769o != null && interfaceFutureC11769o.cancel(false)) {
            AbstractC0967c1.m3806a("VideoCapture", "VideoCapture is detached from the camera. Surface update cancelled.");
        }
        m5234v0();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: O */
    public AbstractC1070p2 mo3538O(Config config) {
        this.f4569s.m3987g(config);
        m3747X(AbstractC0958a0.m3789a(new Object[]{this.f4569s.m3995o()}));
        AbstractC1070p2 abstractC1070p2M3754e = m3754e();
        Objects.requireNonNull(abstractC1070p2M3754e);
        return abstractC1070p2M3754e.mo4151g().mo4155d(config).mo4152a();
    }

    /* renamed from: O0 */
    public void m5246O0(VideoOutput.SourceState sourceState) {
        if (sourceState != this.f4572v) {
            this.f4572v = sourceState;
            m5240E0().mo4888e(sourceState);
        }
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: P */
    public AbstractC1070p2 mo3539P(AbstractC1070p2 abstractC1070p2, AbstractC1070p2 abstractC1070p22) {
        AbstractC0967c1.m3806a("VideoCapture", "onSuggestedStreamSpecUpdated: " + abstractC1070p2);
        List listMo3945D = ((C22326a) m3759j()).mo3945D(null);
        if (listMo3945D != null && !listMo3945D.contains(abstractC1070p2.mo4149e())) {
            AbstractC0967c1.m3817l("VideoCapture", "suggested resolution " + abstractC1070p2.mo4149e() + " is not in custom ordered resolutions " + listMo3945D);
        }
        return abstractC1070p2;
    }

    /* renamed from: P0 */
    public void m5247P0(int i11) {
        if (m3745U(i11)) {
            m5212N0();
        }
    }

    /* renamed from: Q0 */
    public final void m5248Q0(final SessionConfig.C0998b c0998b, boolean z11) {
        InterfaceFutureC11769o interfaceFutureC11769o = this.f4570t;
        if (interfaceFutureC11769o != null && interfaceFutureC11769o.cancel(false)) {
            AbstractC0967c1.m3806a("VideoCapture", "A newer surface update is requested. Previous surface update cancelled.");
        }
        InterfaceFutureC11769o interfaceFutureC11769oM5629a = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.video.g0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C1333n0.m5222f0(this.f4347a, c0998b, c1421a);
            }
        });
        this.f4570t = interfaceFutureC11769oM5629a;
        AbstractC15002n.m52414j(interfaceFutureC11769oM5629a, new c(interfaceFutureC11769oM5629a, z11), AbstractC1101a.m4333d());
    }

    /* renamed from: R0 */
    public final boolean m5249R0() {
        return this.f4568r.mo4929b() != null;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: V */
    public void mo3542V(Rect rect) {
        super.mo3542V(rect);
        m5212N0();
    }

    /* renamed from: W0 */
    public boolean m5250W0(StreamInfo streamInfo, StreamInfo streamInfo2) {
        return this.f4576z && streamInfo.mo4929b() != null && streamInfo2.mo4929b() == null;
    }

    /* renamed from: X0 */
    public final void m5251X0(InterfaceC1012b0 interfaceC1012b0, InterfaceC1010a3.a aVar) {
        MediaSpec mediaSpecM5239D0 = m5239D0();
        AbstractC1614i.m7163b(mediaSpecM5239D0 != null, "Unable to update target resolution by null MediaSpec.");
        DynamicRange dynamicRangeM5238C0 = m5238C0();
        InterfaceC1249f0 interfaceC1249f0M5241F0 = m5241F0(interfaceC1012b0);
        List listMo4957b = interfaceC1249f0M5241F0.mo4957b(dynamicRangeM5238C0);
        if (listMo4957b.isEmpty()) {
            AbstractC0967c1.m3817l("VideoCapture", "Can't find any supported quality on the device.");
            return;
        }
        AbstractC1355y0 abstractC1355y0Mo4831d = mediaSpecM5239D0.mo4831d();
        C1330m c1330mMo4972e = abstractC1355y0Mo4831d.mo4972e();
        List listM5207d = c1330mMo4972e.m5207d(listMo4957b);
        AbstractC0967c1.m3806a("VideoCapture", "Found selectedQualities " + listM5207d + " by " + c1330mMo4972e);
        if (listM5207d.isEmpty()) {
            throw new IllegalArgumentException("Unable to find supported quality by QualitySelector");
        }
        int iMo4969b = abstractC1355y0Mo4831d.mo4969b();
        Map mapM5205f = C1330m.m5205f(interfaceC1249f0M5241F0, dynamicRangeM5238C0);
        C1328l c1328l = new C1328l(interfaceC1012b0.mo3253h(m3761m()), mapM5205f);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM5207d.iterator();
        while (it.hasNext()) {
            arrayList.addAll(c1328l.m5199g((AbstractC1324j) it.next(), iMo4969b));
        }
        List listM5236z0 = m5236z0((C22326a) aVar.mo3566e(), mediaSpecM5239D0, dynamicRangeM5238C0, interfaceC1249f0M5241F0, arrayList, mapM5205f);
        AbstractC0967c1.m3806a("VideoCapture", "Set custom ordered resolutions = " + listM5236z0);
        aVar.mo3562a().mo4265o(ImageOutputConfig.f3583s, listM5236z0);
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: k */
    public InterfaceC1010a3 mo3549k(boolean z11, UseCaseConfigFactory useCaseConfigFactory) {
        e eVar = f4562D;
        Config configMo3158a = useCaseConfigFactory.mo3158a(eVar.m5276a().mo2762L(), 1);
        if (z11) {
            configMo3158a = AbstractC1060n0.m4208b(configMo3158a, eVar.m5276a());
        }
        if (configMo3158a == null) {
            return null;
        }
        return mo3556z(configMo3158a).mo3566e();
    }

    /* renamed from: o0 */
    public final Rect m5252o0(Rect rect, int i11) {
        return m5249R0() ? AbstractC1117p.m4421q(AbstractC1117p.m4410f(((SurfaceRequest.AbstractC0953f) AbstractC1614i.m7168g(this.f4568r.mo4929b())).mo3726a(), i11)) : rect;
    }

    /* renamed from: p0 */
    public final Size m5253p0(Size size, Rect rect, Rect rect2) {
        if (!m5249R0() || rect2.equals(rect)) {
            return size;
        }
        float fHeight = rect2.height() / rect.height();
        return new Size((int) Math.ceil(size.getWidth() * fHeight), (int) Math.ceil(size.getHeight() * fHeight));
    }

    /* renamed from: t0 */
    public void m5254t0(SessionConfig.C0998b c0998b, StreamInfo streamInfo, AbstractC1070p2 abstractC1070p2) {
        DeferrableSurface deferrableSurface;
        boolean z11 = streamInfo.mo4928a() == -1;
        boolean z12 = streamInfo.mo4930c() == StreamInfo.StreamState.ACTIVE;
        if (z11 && z12) {
            throw new IllegalStateException("Unexpected stream state, stream is error but active");
        }
        c0998b.m3996p();
        DynamicRange dynamicRangeMo4146b = abstractC1070p2.mo4146b();
        if (!z11 && (deferrableSurface = this.f4566p) != null) {
            if (z12) {
                c0998b.m3993m(deferrableSurface, dynamicRangeMo4146b, null, -1);
            } else {
                c0998b.m3989i(deferrableSurface, dynamicRangeMo4146b);
            }
        }
        m5248Q0(c0998b, z12);
    }

    public String toString() {
        return "VideoCapture:" + m3763o();
    }

    /* renamed from: u0 */
    public final Rect m5255u0(Size size, InterfaceC1287i1 interfaceC1287i1) {
        Rect rectM3733A = m3733A() != null ? m3733A() : new Rect(0, 0, size.getWidth(), size.getHeight());
        return (interfaceC1287i1 == null || interfaceC1287i1.mo151e(rectM3733A.width(), rectM3733A.height())) ? rectM3733A : m5230n0(rectM3733A, size, interfaceC1287i1);
    }

    /* renamed from: w0 */
    public final SurfaceProcessorNode m5256w0(CameraInternal cameraInternal, C22326a c22326a, Rect rect, Size size, DynamicRange dynamicRange) {
        if (!m5242G0(cameraInternal, c22326a, rect, size)) {
            return null;
        }
        AbstractC0967c1.m3806a("VideoCapture", "Surface processing is enabled.");
        CameraInternal cameraInternalM3756g = m3756g();
        Objects.requireNonNull(cameraInternalM3756g);
        m3760l();
        return new SurfaceProcessorNode(cameraInternalM3756g, C19326s.a.m62027a(dynamicRange));
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: x */
    public Set mo3616x() {
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        return hashSet;
    }

    /* renamed from: x0 */
    public final SessionConfig.C0998b m5257x0(final C22326a c22326a, AbstractC1070p2 abstractC1070p2) {
        C22326a c22326a2;
        final C1333n0 c1333n0 = this;
        AbstractC1116o.m4401a();
        final CameraInternal cameraInternal = (CameraInternal) AbstractC1614i.m7168g(c1333n0.m3756g());
        Size sizeMo4149e = abstractC1070p2.mo4149e();
        Runnable runnable = new Runnable() { // from class: androidx.camera.video.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f4353a.m3739G();
            }
        };
        Range rangeM5209K0 = m5209K0(abstractC1070p2);
        MediaSpec mediaSpecM5239D0 = c1333n0.m5239D0();
        Objects.requireNonNull(mediaSpecM5239D0);
        InterfaceC1249f0 interfaceC1249f0M5241F0 = c1333n0.m5241F0(cameraInternal.mo2617a());
        DynamicRange dynamicRangeMo4146b = abstractC1070p2.mo4146b();
        InterfaceC1287i1 interfaceC1287i1M5211M0 = m5211M0(c22326a.m71211S(), interfaceC1249f0M5241F0.mo4956a(sizeMo4149e, dynamicRangeMo4146b), mediaSpecM5239D0, sizeMo4149e, dynamicRangeMo4146b, rangeM5209K0);
        c1333n0.f4575y = c1333n0.m5237B0(cameraInternal);
        Rect rectM5255u0 = c1333n0.m5255u0(sizeMo4149e, interfaceC1287i1M5211M0);
        Rect rectM5252o0 = c1333n0.m5252o0(rectM5255u0, c1333n0.f4575y);
        c1333n0.f4574x = rectM5252o0;
        Size sizeM5253p0 = c1333n0.m5253p0(sizeMo4149e, rectM5255u0, rectM5252o0);
        if (c1333n0.m5249R0()) {
            c1333n0.f4576z = true;
        }
        Rect rect = c1333n0.f4574x;
        Rect rectM5229m0 = m5229m0(rect, c1333n0.f4575y, c1333n0.m5242G0(cameraInternal, c22326a, rect, sizeMo4149e), interfaceC1287i1M5211M0);
        c1333n0.f4574x = rectM5229m0;
        SurfaceProcessorNode surfaceProcessorNodeM5256w0 = c1333n0.m5256w0(cameraInternal, c22326a, rectM5229m0, sizeMo4149e, dynamicRangeMo4146b);
        c1333n0.f4573w = surfaceProcessorNodeM5256w0;
        final Timebase timebaseM5210L0 = m5210L0(cameraInternal, surfaceProcessorNodeM5256w0);
        AbstractC0967c1.m3806a("VideoCapture", "camera timebase = " + cameraInternal.mo2634k().mo3258m() + ", processing timebase = " + timebaseM5210L0);
        AbstractC1070p2 abstractC1070p2Mo4152a = abstractC1070p2.mo4151g().mo4156e(sizeM5253p0).mo4154c(rangeM5209K0).mo4152a();
        AbstractC1614i.m7170i(c1333n0.f4567q == null);
        C19311k0 c19311k0 = new C19311k0(2, 34, abstractC1070p2Mo4152a, c1333n0.m3770v(), cameraInternal.mo2642o(), c1333n0.f4574x, c1333n0.f4575y, c1333n0.m3753d(), c1333n0.m5216V0(cameraInternal));
        c1333n0.f4567q = c19311k0;
        c19311k0.m61971e(runnable);
        if (c1333n0.f4573w != null) {
            AbstractC20006e abstractC20006eM64293j = AbstractC20006e.m64293j(c1333n0.f4567q);
            final C19311k0 c19311k02 = c1333n0.f4573w.m4626j(SurfaceProcessorNode.AbstractC1163b.m4629c(c1333n0.f4567q, Collections.singletonList(abstractC20006eM64293j))).get(abstractC20006eM64293j);
            Objects.requireNonNull(c19311k02);
            Runnable runnable2 = new Runnable() { // from class: androidx.camera.video.i0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4355a.m5244I0(c19311k02, cameraInternal, c22326a, timebaseM5210L0);
                }
            };
            c1333n0 = this;
            c22326a2 = c22326a;
            c19311k02.m61971e(runnable2);
            c1333n0.f4571u = c19311k02.m61977k(cameraInternal);
            final DeferrableSurface deferrableSurfaceM61981o = c1333n0.f4567q.m61981o();
            c1333n0.f4566p = deferrableSurfaceM61981o;
            deferrableSurfaceM61981o.m3916k().mo5612b(new Runnable() { // from class: androidx.camera.video.j0
                @Override // java.lang.Runnable
                public final void run() {
                    C1333n0.m5219c0(this.f4548a, deferrableSurfaceM61981o);
                }
            }, AbstractC1101a.m4333d());
        } else {
            c22326a2 = c22326a;
            SurfaceRequest surfaceRequestM61977k = c1333n0.f4567q.m61977k(cameraInternal);
            c1333n0.f4571u = surfaceRequestM61977k;
            c1333n0.f4566p = surfaceRequestM61977k.m3705m();
        }
        c22326a2.m71212T().mo4883b(c1333n0.f4571u, timebaseM5210L0);
        c1333n0.m5212N0();
        c1333n0.f4566p.m3920p(MediaCodec.class);
        SessionConfig.C0998b c0998bM3979q = SessionConfig.C0998b.m3979q(c22326a2, abstractC1070p2.mo4149e());
        c0998bM3979q.m4000u(abstractC1070p2.mo4147c());
        c0998bM3979q.m3980A(c22326a2.mo2778u());
        SessionConfig.C0999c c0999c = c1333n0.f4564B;
        if (c0999c != null) {
            c0999c.m4006b();
        }
        SessionConfig.C0999c c0999c2 = new SessionConfig.C0999c(new SessionConfig.InterfaceC1000d() { // from class: androidx.camera.video.k0
            @Override // androidx.camera.core.impl.SessionConfig.InterfaceC1000d
            /* renamed from: a */
            public final void mo2730a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                this.f4551a.m5245J0();
            }
        });
        c1333n0.f4564B = c0999c2;
        c0998bM3979q.m3999t(c0999c2);
        if (abstractC1070p2.mo4148d() != null) {
            c0998bM3979q.m3987g(abstractC1070p2.mo4148d());
        }
        return c0998bM3979q;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: z */
    public InterfaceC1010a3.a mo3556z(Config config) {
        return d.m5262h(config);
    }
}
