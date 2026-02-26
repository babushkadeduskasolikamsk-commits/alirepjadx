package androidx.camera.video;

import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.AbstractC1066o2;
import androidx.camera.core.impl.C1089u1;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1124w1;
import androidx.camera.core.impl.Timebase;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.video.AbstractC1355y0;
import androidx.camera.video.MediaSpec;
import androidx.camera.video.Recorder;
import androidx.camera.video.StreamInfo;
import androidx.camera.video.VideoOutput;
import androidx.camera.video.internal.compat.quirk.DeactivateEncoderSurfaceBeforeStopEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import androidx.camera.video.internal.encoder.AbstractC1285i;
import androidx.camera.video.internal.encoder.C1293k1;
import androidx.camera.video.internal.encoder.EncodeException;
import androidx.camera.video.internal.encoder.EncoderImpl;
import androidx.camera.video.internal.encoder.InterfaceC1266b1;
import androidx.camera.video.internal.encoder.InterfaceC1273e;
import androidx.camera.video.internal.encoder.InterfaceC1282h;
import androidx.camera.video.internal.encoder.InterfaceC1287i1;
import androidx.camera.video.internal.encoder.InterfaceC1288j;
import androidx.camera.video.internal.encoder.InterfaceC1291k;
import androidx.camera.video.internal.encoder.InterfaceC1294l;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.InterfaceC1607b;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;
import p405m1.C19011a;
import p405m1.InterfaceC19012b;
import p694w1.AbstractC22621c;
import p694w1.AbstractC22624f;
import p729x1.AbstractC22873c;

/* loaded from: classes3.dex */
public final class Recorder implements VideoOutput {

    /* renamed from: f0 */
    public static final Set f4198f0 = Collections.unmodifiableSet(EnumSet.of(State.PENDING_RECORDING, State.PENDING_PAUSED));

    /* renamed from: g0 */
    public static final Set f4199g0 = Collections.unmodifiableSet(EnumSet.of(State.CONFIGURING, State.IDLING, State.RESETTING, State.STOPPING, State.ERROR));

    /* renamed from: h0 */
    public static final C1330m f4200h0;

    /* renamed from: i0 */
    public static final AbstractC1355y0 f4201i0;

    /* renamed from: j0 */
    public static final MediaSpec f4202j0;

    /* renamed from: k0 */
    public static final Exception f4203k0;

    /* renamed from: l0 */
    public static final InterfaceC1294l f4204l0;

    /* renamed from: m0 */
    public static final Executor f4205m0;

    /* renamed from: n0 */
    public static int f4206n0;

    /* renamed from: o0 */
    public static long f4207o0;

    /* renamed from: A */
    public final C1089u1 f4208A;

    /* renamed from: B */
    public InterfaceC1282h f4209B;

    /* renamed from: C */
    public InterfaceC1266b1 f4210C;

    /* renamed from: D */
    public InterfaceC1282h f4211D;

    /* renamed from: E */
    public InterfaceC1266b1 f4212E;

    /* renamed from: F */
    public AudioState f4213F;

    /* renamed from: G */
    public Uri f4214G;

    /* renamed from: H */
    public long f4215H;

    /* renamed from: I */
    public long f4216I;

    /* renamed from: J */
    public long f4217J;

    /* renamed from: K */
    public int f4218K;

    /* renamed from: L */
    public Range f4219L;

    /* renamed from: M */
    public long f4220M;

    /* renamed from: N */
    public long f4221N;

    /* renamed from: O */
    public long f4222O;

    /* renamed from: P */
    public long f4223P;

    /* renamed from: Q */
    public long f4224Q;

    /* renamed from: R */
    public int f4225R;

    /* renamed from: S */
    public Throwable f4226S;

    /* renamed from: T */
    public InterfaceC1273e f4227T;

    /* renamed from: U */
    public final InterfaceC19012b f4228U;

    /* renamed from: V */
    public Throwable f4229V;

    /* renamed from: W */
    public boolean f4230W;

    /* renamed from: X */
    public VideoOutput.SourceState f4231X;

    /* renamed from: Y */
    public ScheduledFuture f4232Y;

    /* renamed from: Z */
    public boolean f4233Z;

    /* renamed from: a */
    public final C1089u1 f4234a;

    /* renamed from: a0 */
    public VideoEncoderSession f4235a0;

    /* renamed from: b */
    public final C1089u1 f4236b;

    /* renamed from: b0 */
    public VideoEncoderSession f4237b0;

    /* renamed from: c */
    public final Executor f4238c;

    /* renamed from: c0 */
    public double f4239c0;

    /* renamed from: d */
    public final Executor f4240d;

    /* renamed from: d0 */
    public boolean f4241d0;

    /* renamed from: e */
    public final Executor f4242e;

    /* renamed from: e0 */
    public C1236g f4243e0;

    /* renamed from: f */
    public final InterfaceC1294l f4244f;

    /* renamed from: g */
    public final InterfaceC1294l f4245g;

    /* renamed from: h */
    public final Object f4246h = new Object();

    /* renamed from: i */
    public final boolean f4247i;

    /* renamed from: j */
    public final int f4248j;

    /* renamed from: k */
    public State f4249k;

    /* renamed from: l */
    public State f4250l;

    /* renamed from: m */
    public int f4251m;

    /* renamed from: n */
    public long f4252n;

    /* renamed from: o */
    public boolean f4253o;

    /* renamed from: p */
    public SurfaceRequest.AbstractC0953f f4254p;

    /* renamed from: q */
    public SurfaceRequest.AbstractC0953f f4255q;

    /* renamed from: r */
    public AbstractC22624f f4256r;

    /* renamed from: s */
    public final List f4257s;

    /* renamed from: t */
    public Integer f4258t;

    /* renamed from: u */
    public Integer f4259u;

    /* renamed from: v */
    public SurfaceRequest f4260v;

    /* renamed from: w */
    public Timebase f4261w;

    /* renamed from: x */
    public Surface f4262x;

    /* renamed from: y */
    public Surface f4263y;

    /* renamed from: z */
    public MediaMuxer f4264z;

    public enum AudioState {
        INITIALIZING,
        IDLING,
        DISABLED,
        ENABLED,
        ERROR_ENCODER,
        ERROR_SOURCE
    }

    public enum State {
        CONFIGURING,
        PENDING_RECORDING,
        PENDING_PAUSED,
        IDLING,
        RECORDING,
        PAUSED,
        STOPPING,
        RESETTING,
        ERROR
    }

    /* renamed from: androidx.camera.video.Recorder$a */
    public class C1230a implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ VideoEncoderSession f4265a;

        public C1230a(VideoEncoderSession videoEncoderSession) {
            this.f4265a = videoEncoderSession;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(InterfaceC1282h interfaceC1282h) {
            InterfaceC1282h interfaceC1282h2;
            AbstractC0967c1.m3806a("Recorder", "VideoEncoder can be released: " + interfaceC1282h);
            if (interfaceC1282h == null) {
                return;
            }
            ScheduledFuture scheduledFuture = Recorder.this.f4232Y;
            if (scheduledFuture != null && scheduledFuture.cancel(false) && (interfaceC1282h2 = Recorder.this.f4209B) != null && interfaceC1282h2 == interfaceC1282h) {
                Recorder.m4841I(interfaceC1282h2);
            }
            Recorder recorder = Recorder.this;
            recorder.f4237b0 = this.f4265a;
            recorder.m4878X(null);
            Recorder recorder2 = Recorder.this;
            recorder2.m4872Q(4, null, recorder2.m4863G());
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            AbstractC0967c1.m3806a("Recorder", "Error in ReadyToReleaseFuture: " + th2);
        }
    }

    /* renamed from: androidx.camera.video.Recorder$b */
    public class C1231b implements InterfaceC1288j {

        /* renamed from: b */
        public final /* synthetic */ CallbackToFutureAdapter.C1421a f4267b;

        public C1231b(CallbackToFutureAdapter.C1421a c1421a, AbstractC1235f abstractC1235f) {
            this.f4267b = c1421a;
        }

        @Override // androidx.camera.video.internal.encoder.InterfaceC1288j
        /* renamed from: a */
        public void mo4900a(InterfaceC1266b1 interfaceC1266b1) {
            Recorder.this.f4210C = interfaceC1266b1;
        }

        @Override // androidx.camera.video.internal.encoder.InterfaceC1288j
        /* renamed from: b */
        public void mo4901b() {
            this.f4267b.m5632c(null);
        }

        @Override // androidx.camera.video.internal.encoder.InterfaceC1288j
        /* renamed from: c */
        public void mo4902c(InterfaceC1273e interfaceC1273e) {
            boolean z11;
            Recorder recorder = Recorder.this;
            if (recorder.f4264z != null) {
                try {
                    recorder.m4894h0(interfaceC1273e, null);
                    if (interfaceC1273e != null) {
                        interfaceC1273e.close();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    if (interfaceC1273e != null) {
                        try {
                            interfaceC1273e.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
            if (recorder.f4253o) {
                AbstractC0967c1.m3806a("Recorder", "Drop video data since recording is stopping.");
                interfaceC1273e.close();
                return;
            }
            InterfaceC1273e interfaceC1273e2 = recorder.f4227T;
            if (interfaceC1273e2 != null) {
                interfaceC1273e2.close();
                Recorder.this.f4227T = null;
                z11 = true;
            } else {
                z11 = false;
            }
            if (!interfaceC1273e.mo5175b0()) {
                if (z11) {
                    AbstractC0967c1.m3806a("Recorder", "Dropped cached keyframe since we have new video data and have not yet received audio data.");
                }
                AbstractC0967c1.m3806a("Recorder", "Dropped video data since muxer has not yet started and data is not a keyframe.");
                Recorder.this.f4209B.mo5108g();
                interfaceC1273e.close();
                return;
            }
            Recorder recorder2 = Recorder.this;
            recorder2.f4227T = interfaceC1273e;
            if (!recorder2.m4862F() || !Recorder.this.f4228U.isEmpty()) {
                AbstractC0967c1.m3806a("Recorder", "Received video keyframe. Starting muxer...");
                Recorder.this.m4882a0(null);
            } else if (z11) {
                AbstractC0967c1.m3806a("Recorder", "Replaced cached video keyframe with newer keyframe.");
            } else {
                AbstractC0967c1.m3806a("Recorder", "Cached video keyframe while we wait for first audio sample before starting muxer.");
            }
        }

        @Override // androidx.camera.video.internal.encoder.InterfaceC1288j
        /* renamed from: d */
        public /* synthetic */ void mo4903d() {
            AbstractC1285i.m5185a(this);
        }

        @Override // androidx.camera.video.internal.encoder.InterfaceC1288j
        /* renamed from: e */
        public void mo4904e() {
        }

        @Override // androidx.camera.video.internal.encoder.InterfaceC1288j
        /* renamed from: f */
        public void mo4905f(EncodeException encodeException) {
            this.f4267b.m5635f(encodeException);
        }
    }

    /* renamed from: androidx.camera.video.Recorder$c */
    public class C1232c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC1607b f4269a;

        public C1232c(InterfaceC1607b interfaceC1607b) {
            this.f4269a = interfaceC1607b;
        }
    }

    /* renamed from: androidx.camera.video.Recorder$d */
    public class C1233d implements InterfaceC14991c {
        public C1233d() {
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List list) {
            AbstractC0967c1.m3806a("Recorder", "Encodings end successfully.");
            Recorder recorder = Recorder.this;
            recorder.m4898z(recorder.f4225R, recorder.f4226S);
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            Recorder.this.getClass();
            AbstractC1614i.m7171j(false, "In-progress recording shouldn't be null");
            Recorder.this.getClass();
            throw null;
        }
    }

    /* renamed from: androidx.camera.video.Recorder$e */
    public static final class C1234e {

        /* renamed from: a */
        public final MediaSpec.AbstractC1229a f4272a;

        /* renamed from: b */
        public int f4273b = 0;

        /* renamed from: c */
        public Executor f4274c = null;

        /* renamed from: d */
        public InterfaceC1294l f4275d;

        /* renamed from: e */
        public InterfaceC1294l f4276e;

        public C1234e() {
            InterfaceC1294l interfaceC1294l = Recorder.f4204l0;
            this.f4275d = interfaceC1294l;
            this.f4276e = interfaceC1294l;
            this.f4272a = MediaSpec.m4826a();
        }

        /* renamed from: c */
        public Recorder m4909c() {
            return new Recorder(this.f4274c, this.f4272a.mo4833a(), this.f4273b, this.f4275d, this.f4276e);
        }

        /* renamed from: d */
        public C1234e m4910d(final int i11) {
            this.f4272a.m4834b(new InterfaceC1607b() { // from class: androidx.camera.video.z
                @Override // androidx.core.util.InterfaceC1607b
                public final void accept(Object obj) {
                    ((AbstractC1355y0.a) obj).mo4975b(i11);
                }
            });
            return this;
        }

        /* renamed from: e */
        public C1234e m4911e(final C1330m c1330m) {
            AbstractC1614i.m7169h(c1330m, "The specified quality selector can't be null.");
            this.f4272a.m4834b(new InterfaceC1607b() { // from class: androidx.camera.video.a0
                @Override // androidx.core.util.InterfaceC1607b
                public final void accept(Object obj) {
                    ((AbstractC1355y0.a) obj).mo4978e(c1330m);
                }
            });
            return this;
        }
    }

    /* renamed from: androidx.camera.video.Recorder$f */
    public static abstract class AbstractC1235f implements AutoCloseable {
    }

    /* renamed from: androidx.camera.video.Recorder$g */
    public class C1236g {

        /* renamed from: a */
        public final SurfaceRequest f4277a;

        /* renamed from: b */
        public final Timebase f4278b;

        /* renamed from: c */
        public final int f4279c;

        /* renamed from: d */
        public boolean f4280d = false;

        /* renamed from: e */
        public int f4281e = 0;

        /* renamed from: f */
        public ScheduledFuture f4282f = null;

        /* renamed from: androidx.camera.video.Recorder$g$a */
        public class a implements InterfaceC14991c {

            /* renamed from: a */
            public final /* synthetic */ VideoEncoderSession f4284a;

            public a(VideoEncoderSession videoEncoderSession) {
                this.f4284a = videoEncoderSession;
            }

            /* renamed from: a */
            public static /* synthetic */ void m4924a(a aVar) {
                if (C1236g.this.f4280d) {
                    return;
                }
                AbstractC0967c1.m3806a("Recorder", "Retry setupVideo #" + C1236g.this.f4281e);
                C1236g c1236g = C1236g.this;
                c1236g.m4922k(c1236g.f4277a, C1236g.this.f4278b);
            }

            @Override // p254h1.InterfaceC14991c
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(InterfaceC1282h interfaceC1282h) {
                AbstractC0967c1.m3806a("Recorder", "VideoEncoder is created. " + interfaceC1282h);
                if (interfaceC1282h == null) {
                    return;
                }
                AbstractC1614i.m7170i(Recorder.this.f4235a0 == this.f4284a);
                AbstractC1614i.m7170i(Recorder.this.f4209B == null);
                Recorder.this.m4871P(this.f4284a);
                Recorder.this.m4865J();
            }

            @Override // p254h1.InterfaceC14991c
            public void onFailure(Throwable th2) {
                AbstractC0967c1.m3818m("Recorder", "VideoEncoder Setup error: " + th2, th2);
                if (C1236g.this.f4281e >= C1236g.this.f4279c) {
                    Recorder.this.m4866K(th2);
                    return;
                }
                C1236g.m4916e(C1236g.this);
                C1236g.this.f4282f = Recorder.m4842V(new Runnable() { // from class: androidx.camera.video.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        Recorder.C1236g.a.m4924a(this.f4325a);
                    }
                }, Recorder.this.f4242e, Recorder.f4207o0, TimeUnit.MILLISECONDS);
            }
        }

        public C1236g(SurfaceRequest surfaceRequest, Timebase timebase, int i11) {
            this.f4277a = surfaceRequest;
            this.f4278b = timebase;
            this.f4279c = i11;
        }

        /* renamed from: a */
        public static /* synthetic */ void m4912a(C1236g c1236g, SurfaceRequest surfaceRequest, Timebase timebase) {
            c1236g.getClass();
            if (!surfaceRequest.m3712t() && (!Recorder.this.f4235a0.m4944n(surfaceRequest) || Recorder.this.m4863G())) {
                InterfaceC1294l interfaceC1294l = Recorder.this.f4244f;
                Recorder recorder = Recorder.this;
                VideoEncoderSession videoEncoderSession = new VideoEncoderSession(interfaceC1294l, recorder.f4242e, recorder.f4240d);
                Recorder recorder2 = Recorder.this;
                InterfaceFutureC11769o interfaceFutureC11769oM4939i = videoEncoderSession.m4939i(surfaceRequest, timebase, (MediaSpec) recorder2.m4860B(recorder2.f4208A), Recorder.this.f4256r);
                Recorder.this.f4235a0 = videoEncoderSession;
                AbstractC15002n.m52414j(interfaceFutureC11769oM4939i, c1236g.new a(videoEncoderSession), Recorder.this.f4242e);
                return;
            }
            AbstractC0967c1.m3817l("Recorder", "Ignore the SurfaceRequest " + surfaceRequest + " isServiced: " + surfaceRequest.m3712t() + " VideoEncoderSession: " + Recorder.this.f4235a0 + " has been configured with a persistent in-progress recording.");
        }

        /* renamed from: e */
        public static /* synthetic */ int m4916e(C1236g c1236g) {
            int i11 = c1236g.f4281e;
            c1236g.f4281e = i11 + 1;
            return i11;
        }

        /* renamed from: j */
        public void m4921j() {
            if (this.f4280d) {
                return;
            }
            this.f4280d = true;
            ScheduledFuture scheduledFuture = this.f4282f;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.f4282f = null;
            }
        }

        /* renamed from: k */
        public final void m4922k(final SurfaceRequest surfaceRequest, final Timebase timebase) {
            Recorder.this.m4876U().mo5612b(new Runnable() { // from class: androidx.camera.video.b0
                @Override // java.lang.Runnable
                public final void run() {
                    Recorder.C1236g.m4912a(this.f4316a, surfaceRequest, timebase);
                }
            }, Recorder.this.f4242e);
        }

        /* renamed from: l */
        public void m4923l() {
            m4922k(this.f4277a, this.f4278b);
        }
    }

    static {
        AbstractC1324j abstractC1324j = AbstractC1324j.f4541c;
        C1330m c1330mM5203c = C1330m.m5203c(Arrays.asList(abstractC1324j, AbstractC1324j.f4540b, AbstractC1324j.f4539a), AbstractC1254i.m4986a(abstractC1324j));
        f4200h0 = c1330mM5203c;
        AbstractC1355y0 abstractC1355y0Mo4974a = AbstractC1355y0.m5286a().mo4978e(c1330mM5203c).mo4975b(-1).mo4974a();
        f4201i0 = abstractC1355y0Mo4974a;
        f4202j0 = MediaSpec.m4826a().mo4837e(-1).mo4838f(abstractC1355y0Mo4974a).mo4833a();
        f4203k0 = new RuntimeException("The video frame producer became inactive before any data was received.");
        f4204l0 = new InterfaceC1294l() { // from class: androidx.camera.video.r
            @Override // androidx.camera.video.internal.encoder.InterfaceC1294l
            /* renamed from: a */
            public final InterfaceC1282h mo5189a(Executor executor, InterfaceC1291k interfaceC1291k) {
                return new EncoderImpl(executor, interfaceC1291k);
            }
        };
        f4205m0 = AbstractC1101a.m4335f(AbstractC1101a.m4332c());
        f4206n0 = 3;
        f4207o0 = 1000L;
    }

    public Recorder(Executor executor, MediaSpec mediaSpec, int i11, InterfaceC1294l interfaceC1294l, InterfaceC1294l interfaceC1294l2) {
        this.f4247i = AbstractC22873c.m72509b(EncoderNotUsePersistentInputSurfaceQuirk.class) != null;
        this.f4249k = State.CONFIGURING;
        this.f4250l = null;
        this.f4251m = 0;
        this.f4252n = 0L;
        this.f4253o = false;
        this.f4254p = null;
        this.f4255q = null;
        this.f4256r = null;
        this.f4257s = new ArrayList();
        this.f4258t = null;
        this.f4259u = null;
        this.f4262x = null;
        this.f4263y = null;
        this.f4264z = null;
        this.f4209B = null;
        this.f4210C = null;
        this.f4211D = null;
        this.f4212E = null;
        this.f4213F = AudioState.INITIALIZING;
        this.f4214G = Uri.EMPTY;
        this.f4215H = 0L;
        this.f4216I = 0L;
        this.f4217J = LongCompanionObject.MAX_VALUE;
        this.f4218K = 0;
        this.f4219L = null;
        this.f4220M = LongCompanionObject.MAX_VALUE;
        this.f4221N = LongCompanionObject.MAX_VALUE;
        this.f4222O = LongCompanionObject.MAX_VALUE;
        this.f4223P = 0L;
        this.f4224Q = 0L;
        this.f4225R = 1;
        this.f4226S = null;
        this.f4227T = null;
        this.f4228U = new C19011a(60);
        this.f4229V = null;
        this.f4230W = false;
        this.f4231X = VideoOutput.SourceState.INACTIVE;
        this.f4232Y = null;
        this.f4233Z = false;
        this.f4237b0 = null;
        this.f4239c0 = 0.0d;
        this.f4241d0 = false;
        this.f4243e0 = null;
        this.f4238c = executor;
        executor = executor == null ? AbstractC1101a.m4332c() : executor;
        this.f4240d = executor;
        Executor executorM4335f = AbstractC1101a.m4335f(executor);
        this.f4242e = executorM4335f;
        this.f4208A = C1089u1.m4276h(m4896x(mediaSpec));
        this.f4248j = i11;
        this.f4234a = C1089u1.m4276h(StreamInfo.m4926d(this.f4251m, m4861E(this.f4249k)));
        this.f4236b = C1089u1.m4276h(Boolean.FALSE);
        this.f4244f = interfaceC1294l;
        this.f4245g = interfaceC1294l2;
        this.f4235a0 = new VideoEncoderSession(interfaceC1294l, executorM4335f, executor);
    }

    /* renamed from: C */
    public static InterfaceC1249f0 m4839C(CameraInfo cameraInfo) {
        return m4840D(cameraInfo, 0);
    }

    /* renamed from: D */
    public static InterfaceC1249f0 m4840D(CameraInfo cameraInfo, int i11) {
        return new C1245d0(i11, (InterfaceC1012b0) cameraInfo, C1293k1.f4484d);
    }

    /* renamed from: I */
    public static void m4841I(InterfaceC1282h interfaceC1282h) {
        if (interfaceC1282h instanceof EncoderImpl) {
            ((EncoderImpl) interfaceC1282h).m5099X();
        }
    }

    /* renamed from: V */
    public static ScheduledFuture m4842V(final Runnable runnable, final Executor executor, long j11, TimeUnit timeUnit) {
        return AbstractC1101a.m4333d().schedule(new Runnable() { // from class: androidx.camera.video.w
            @Override // java.lang.Runnable
            public final void run() {
                executor.execute(runnable);
            }
        }, j11, timeUnit);
    }

    /* renamed from: c0 */
    public static int m4843c0(AbstractC22624f abstractC22624f, int i11) {
        if (abstractC22624f != null) {
            int iMo3923c = abstractC22624f.mo3923c();
            if (iMo3923c == 1) {
                return Build.VERSION.SDK_INT < 26 ? 0 : 2;
            }
            if (iMo3923c == 2) {
                return 0;
            }
            if (iMo3923c == 9) {
                return 1;
            }
        }
        return i11;
    }

    /* renamed from: k */
    public static /* synthetic */ Object m4847k(final Recorder recorder, AbstractC1235f abstractC1235f, final CallbackToFutureAdapter.C1421a c1421a) {
        recorder.getClass();
        recorder.new C1232c(new InterfaceC1607b() { // from class: androidx.camera.video.p
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                Recorder.m4850n(this.f4597a, c1421a, (Throwable) obj);
            }
        });
        throw null;
    }

    /* renamed from: m */
    public static /* synthetic */ void m4849m(InterfaceC1282h interfaceC1282h) {
        AbstractC0967c1.m3806a("Recorder", "The source didn't become non-streaming before timeout. Waited 1000ms");
        if (AbstractC22873c.m72509b(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class) != null) {
            m4841I(interfaceC1282h);
        }
    }

    /* renamed from: n */
    public static /* synthetic */ void m4850n(Recorder recorder, CallbackToFutureAdapter.C1421a c1421a, Throwable th2) {
        if (recorder.f4229V == null) {
            if (th2 instanceof EncodeException) {
                recorder.m4877W(AudioState.ERROR_ENCODER);
            } else {
                recorder.m4877W(AudioState.ERROR_SOURCE);
            }
            recorder.f4229V = th2;
            recorder.m4891f0();
            c1421a.m5632c(null);
        }
    }

    /* renamed from: q */
    public static /* synthetic */ Object m4853q(Recorder recorder, AbstractC1235f abstractC1235f, CallbackToFutureAdapter.C1421a c1421a) {
        recorder.f4209B.mo5104c(recorder.new C1231b(c1421a, abstractC1235f), recorder.f4242e);
        return "videoEncodingFuture";
    }

    /* renamed from: A */
    public final List m4859A(long j11) {
        ArrayList arrayList = new ArrayList();
        while (!this.f4228U.isEmpty()) {
            InterfaceC1273e interfaceC1273e = (InterfaceC1273e) this.f4228U.mo60975a();
            if (interfaceC1273e.mo5173A0() >= j11) {
                arrayList.add(interfaceC1273e);
            }
        }
        return arrayList;
    }

    /* renamed from: B */
    public Object m4860B(AbstractC1066o2 abstractC1066o2) {
        try {
            return abstractC1066o2.mo4222b().get();
        } catch (InterruptedException | ExecutionException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* renamed from: E */
    public final StreamInfo.StreamState m4861E(State state) {
        return (state == State.RECORDING || (state == State.STOPPING && ((DeactivateEncoderSurfaceBeforeStopEncoderQuirk) AbstractC22873c.m72509b(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class)) == null)) ? StreamInfo.StreamState.ACTIVE : StreamInfo.StreamState.INACTIVE;
    }

    /* renamed from: F */
    public boolean m4862F() {
        return this.f4213F == AudioState.ENABLED;
    }

    /* renamed from: G */
    public boolean m4863G() {
        return false;
    }

    /* renamed from: H */
    public final AbstractC1235f m4864H(State state) {
        if (state == State.PENDING_PAUSED || state == State.PENDING_RECORDING) {
            throw new AssertionError("Pending recording should exist when in a PENDING state.");
        }
        throw new AssertionError("makePendingRecordingActiveLocked() can only be called from a pending state.");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0003, B:5:0x000b, B:27:0x0065, B:7:0x000f, B:10:0x0019, B:13:0x001e, B:14:0x0025, B:16:0x0027, B:17:0x0033, B:18:0x004b, B:21:0x004f, B:23:0x0055, B:24:0x0059, B:25:0x005f), top: B:38:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0003, B:5:0x000b, B:27:0x0065, B:7:0x000f, B:10:0x0019, B:13:0x001e, B:14:0x0025, B:16:0x0027, B:17:0x0033, B:18:0x004b, B:21:0x004f, B:23:0x0055, B:24:0x0059, B:25:0x005f), top: B:38:0x0003 }] */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m4865J() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f4246h
            monitor-enter(r0)
            androidx.camera.video.Recorder$State r1 = r6.f4249k     // Catch: java.lang.Throwable -> L17
            int r1 = r1.ordinal()     // Catch: java.lang.Throwable -> L17
            r2 = 1
            r3 = 0
            switch(r1) {
                case 0: goto L5f;
                case 1: goto L4e;
                case 2: goto L4c;
                case 3: goto L33;
                case 4: goto L27;
                case 5: goto L26;
                case 6: goto L19;
                case 7: goto L33;
                case 8: goto Lf;
                default: goto Le;
            }     // Catch: java.lang.Throwable -> L17
        Le:
            goto L64
        Lf:
            java.lang.String r1 = "Recorder"
            java.lang.String r4 = "onConfigured() was invoked when the Recorder had encountered error"
            androidx.camera.core.AbstractC0967c1.m3808c(r1, r4)     // Catch: java.lang.Throwable -> L17
            goto L64
        L17:
            r1 = move-exception
            goto L7f
        L19:
            boolean r1 = r6.f4247i     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L1e
            goto L64
        L1e:
            java.lang.AssertionError r1 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L17
            java.lang.String r2 = "Unexpectedly invoke onConfigured() in a STOPPING state when it's not waiting for a new surface."
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L17
            throw r1     // Catch: java.lang.Throwable -> L17
        L26:
            r3 = 1
        L27:
            boolean r1 = r6.m4863G()     // Catch: java.lang.Throwable -> L17
            java.lang.String r4 = "Unexpectedly invoke onConfigured() when there's a non-persistent in-progress recording"
            androidx.core.util.AbstractC1614i.m7171j(r1, r4)     // Catch: java.lang.Throwable -> L17
            r1 = r3
            r3 = 1
            goto L65
        L33:
            java.lang.AssertionError r1 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L17
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17
            r2.<init>()     // Catch: java.lang.Throwable -> L17
            java.lang.String r3 = "Incorrectly invoke onConfigured() in state "
            r2.append(r3)     // Catch: java.lang.Throwable -> L17
            androidx.camera.video.Recorder$State r3 = r6.f4249k     // Catch: java.lang.Throwable -> L17
            r2.append(r3)     // Catch: java.lang.Throwable -> L17
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L17
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L17
            throw r1     // Catch: java.lang.Throwable -> L17
        L4c:
            r1 = 1
            goto L4f
        L4e:
            r1 = 0
        L4f:
            androidx.camera.video.VideoOutput$SourceState r4 = r6.f4231X     // Catch: java.lang.Throwable -> L17
            androidx.camera.video.VideoOutput$SourceState r5 = androidx.camera.video.VideoOutput.SourceState.INACTIVE     // Catch: java.lang.Throwable -> L17
            if (r4 != r5) goto L59
            r6.m4875T()     // Catch: java.lang.Throwable -> L17
            goto L65
        L59:
            androidx.camera.video.Recorder$State r4 = r6.f4249k     // Catch: java.lang.Throwable -> L17
            r6.m4864H(r4)     // Catch: java.lang.Throwable -> L17
            goto L65
        L5f:
            androidx.camera.video.Recorder$State r1 = androidx.camera.video.Recorder.State.IDLING     // Catch: java.lang.Throwable -> L17
            r6.m4879Y(r1)     // Catch: java.lang.Throwable -> L17
        L64:
            r1 = 0
        L65:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            if (r3 == 0) goto L7e
            r0 = 0
            r6.m4889e0(r0, r2)
            androidx.camera.video.internal.encoder.h r2 = r6.f4209B
            r2.start()
            boolean r2 = r6.f4241d0
            if (r2 != 0) goto L7d
            if (r1 == 0) goto L7e
            androidx.camera.video.internal.encoder.h r0 = r6.f4209B
            r0.pause()
            return
        L7d:
            throw r0
        L7e:
            return
        L7f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.video.Recorder.m4865J():void");
    }

    /* renamed from: K */
    public void m4866K(Throwable th2) {
        synchronized (this.f4246h) {
            try {
                switch (this.f4249k) {
                    case CONFIGURING:
                    case PENDING_RECORDING:
                    case PENDING_PAUSED:
                        m4880Z(-1);
                        m4879Y(State.ERROR);
                        break;
                    case IDLING:
                    case RECORDING:
                    case PAUSED:
                    case STOPPING:
                    case RESETTING:
                        throw new AssertionError("Encountered encoder setup error while in unexpected state " + this.f4249k + ": " + th2);
                }
            } finally {
            }
        }
    }

    /* renamed from: L */
    public void m4867L(AbstractC1235f abstractC1235f, int i11, Throwable th2) throws Throwable {
        Throwable th3;
        synchronized (this.f4246h) {
            try {
                try {
                    boolean z11 = false;
                    switch (this.f4249k) {
                        case CONFIGURING:
                        case IDLING:
                        case ERROR:
                            throw new AssertionError("In-progress recording error occurred while in unexpected state: " + this.f4249k);
                        case RECORDING:
                        case PAUSED:
                            try {
                                m4879Y(State.STOPPING);
                                z11 = true;
                            } catch (Throwable th4) {
                                th3 = th4;
                                throw th3;
                            }
                        case PENDING_RECORDING:
                        case PENDING_PAUSED:
                        case STOPPING:
                        case RESETTING:
                        default:
                            if (z11) {
                                m4884b0(abstractC1235f, -1L, i11, th2);
                                return;
                            }
                            return;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th3 = th;
                    throw th3;
                }
            } catch (Throwable th6) {
                th = th6;
                th3 = th;
                throw th3;
            }
        }
    }

    /* renamed from: M */
    public final void m4868M() {
        boolean z11;
        SurfaceRequest surfaceRequest;
        synchronized (this.f4246h) {
            try {
                switch (this.f4249k.ordinal()) {
                    case 1:
                    case 2:
                        m4893g0(State.CONFIGURING);
                        z11 = true;
                        break;
                    case 4:
                    case 5:
                    case 8:
                        if (m4863G()) {
                            z11 = false;
                            break;
                        }
                    case 3:
                    case 6:
                    case 7:
                        m4879Y(State.CONFIGURING);
                        z11 = true;
                        break;
                    default:
                        z11 = true;
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f4233Z = false;
        if (!z11 || (surfaceRequest = this.f4260v) == null || surfaceRequest.m3712t()) {
            return;
        }
        m4897y(this.f4260v, this.f4261w, false);
    }

    /* renamed from: N */
    public void m4869N(VideoOutput.SourceState sourceState) {
        ScheduledFuture scheduledFuture;
        InterfaceC1282h interfaceC1282h;
        VideoOutput.SourceState sourceState2 = this.f4231X;
        this.f4231X = sourceState;
        if (sourceState2 == sourceState) {
            AbstractC0967c1.m3806a("Recorder", "Video source transitions to the same state: " + sourceState);
            return;
        }
        AbstractC0967c1.m3806a("Recorder", "Video source has transitioned to state: " + sourceState);
        if (sourceState != VideoOutput.SourceState.INACTIVE) {
            if (sourceState != VideoOutput.SourceState.ACTIVE_NON_STREAMING || (scheduledFuture = this.f4232Y) == null || !scheduledFuture.cancel(false) || (interfaceC1282h = this.f4209B) == null) {
                return;
            }
            m4841I(interfaceC1282h);
            return;
        }
        if (this.f4263y != null) {
            this.f4233Z = true;
            return;
        }
        C1236g c1236g = this.f4243e0;
        if (c1236g != null) {
            c1236g.m4921j();
            this.f4243e0 = null;
        }
        m4872Q(4, null, false);
    }

    /* renamed from: O */
    public final void m4870O(SurfaceRequest surfaceRequest, Timebase timebase) {
        SurfaceRequest surfaceRequest2 = this.f4260v;
        if (surfaceRequest2 != null && !surfaceRequest2.m3712t()) {
            this.f4260v.m3716x();
        }
        this.f4260v = surfaceRequest;
        this.f4261w = timebase;
        m4897y(surfaceRequest, timebase, true);
    }

    /* renamed from: P */
    public void m4871P(VideoEncoderSession videoEncoderSession) {
        InterfaceC1282h interfaceC1282hM4943m = videoEncoderSession.m4943m();
        this.f4209B = interfaceC1282hM4943m;
        this.f4219L = ((InterfaceC1287i1) interfaceC1282hM4943m.mo5106e()).mo153g();
        this.f4218K = this.f4209B.mo5109h();
        Surface surfaceM4941k = videoEncoderSession.m4941k();
        this.f4263y = surfaceM4941k;
        m4878X(surfaceM4941k);
        videoEncoderSession.m4946p(this.f4242e, new InterfaceC1282h.b.a() { // from class: androidx.camera.video.x
            @Override // androidx.camera.video.internal.encoder.InterfaceC1282h.b.a
            /* renamed from: a */
            public final void mo5183a(Surface surface) {
                this.f4622a.m4878X(surface);
            }
        });
        AbstractC15002n.m52414j(videoEncoderSession.m4942l(), new C1230a(videoEncoderSession), this.f4242e);
    }

    /* renamed from: Q */
    public void m4872Q(int i11, Throwable th2, boolean z11) {
        boolean z12;
        boolean z13;
        synchronized (this.f4246h) {
            try {
                z12 = true;
                z13 = false;
                switch (this.f4249k) {
                    case CONFIGURING:
                    case IDLING:
                    case ERROR:
                        break;
                    case PENDING_RECORDING:
                    case PENDING_PAUSED:
                        m4893g0(State.RESETTING);
                        break;
                    case RECORDING:
                    case PAUSED:
                        AbstractC1614i.m7171j(false, "In-progress recording shouldn't be null when in state " + this.f4249k);
                        if (!m4863G()) {
                            m4879Y(State.RESETTING);
                            z12 = false;
                            z13 = true;
                            break;
                        } else {
                            break;
                        }
                    case STOPPING:
                        m4879Y(State.RESETTING);
                        z12 = false;
                        break;
                    case RESETTING:
                    default:
                        z12 = false;
                        break;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (!z12) {
            if (z13) {
                m4884b0(null, -1L, i11, th2);
            }
        } else if (z11) {
            m4874S();
        } else {
            m4873R();
        }
    }

    /* renamed from: R */
    public final void m4873R() {
        if (this.f4211D != null) {
            AbstractC0967c1.m3806a("Recorder", "Releasing audio encoder.");
            this.f4211D.mo5102a();
            this.f4211D = null;
            this.f4212E = null;
        }
        m4877W(AudioState.INITIALIZING);
        m4874S();
    }

    /* renamed from: S */
    public final void m4874S() {
        if (this.f4209B != null) {
            AbstractC0967c1.m3806a("Recorder", "Releasing video encoder.");
            m4887d0();
        }
        m4868M();
    }

    /* renamed from: T */
    public final void m4875T() {
        if (f4198f0.contains(this.f4249k)) {
            m4879Y(this.f4250l);
            return;
        }
        throw new AssertionError("Cannot restore non-pending state when in state " + this.f4249k);
    }

    /* renamed from: U */
    public final InterfaceFutureC11769o m4876U() {
        AbstractC0967c1.m3806a("Recorder", "Try to safely release video encoder: " + this.f4209B);
        return this.f4235a0.m4947q();
    }

    /* renamed from: W */
    public void m4877W(AudioState audioState) {
        AbstractC0967c1.m3806a("Recorder", "Transitioning audio state: " + this.f4213F + " --> " + audioState);
        this.f4213F = audioState;
    }

    /* renamed from: X */
    public void m4878X(Surface surface) {
        int iHashCode;
        if (this.f4262x == surface) {
            return;
        }
        this.f4262x = surface;
        synchronized (this.f4246h) {
            if (surface != null) {
                try {
                    iHashCode = surface.hashCode();
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                iHashCode = 0;
            }
            m4880Z(iHashCode);
        }
    }

    /* renamed from: Y */
    public void m4879Y(State state) {
        if (this.f4249k == state) {
            throw new AssertionError("Attempted to transition to state " + state + ", but Recorder is already in state " + state);
        }
        AbstractC0967c1.m3806a("Recorder", "Transitioning Recorder internal state: " + this.f4249k + " --> " + state);
        Set set = f4198f0;
        StreamInfo.StreamState streamStateM4861E = null;
        if (set.contains(state)) {
            if (!set.contains(this.f4249k)) {
                if (!f4199g0.contains(this.f4249k)) {
                    throw new AssertionError("Invalid state transition. Should not be transitioning to a PENDING state from state " + this.f4249k);
                }
                State state2 = this.f4249k;
                this.f4250l = state2;
                streamStateM4861E = m4861E(state2);
            }
        } else if (this.f4250l != null) {
            this.f4250l = null;
        }
        this.f4249k = state;
        if (streamStateM4861E == null) {
            streamStateM4861E = m4861E(state);
        }
        this.f4234a.m4277g(StreamInfo.m4927e(this.f4251m, streamStateM4861E, this.f4254p));
    }

    /* renamed from: Z */
    public final void m4880Z(int i11) {
        if (this.f4251m == i11) {
            return;
        }
        AbstractC0967c1.m3806a("Recorder", "Transitioning streamId: " + this.f4251m + " --> " + i11);
        this.f4251m = i11;
        this.f4234a.m4277g(StreamInfo.m4927e(i11, m4861E(this.f4249k), this.f4254p));
    }

    @Override // androidx.camera.video.VideoOutput
    /* renamed from: a */
    public void mo4881a(SurfaceRequest surfaceRequest) {
        mo4883b(surfaceRequest, Timebase.UPTIME);
    }

    /* renamed from: a0 */
    public void m4882a0(AbstractC1235f abstractC1235f) {
        if (this.f4264z != null) {
            throw new AssertionError("Unable to set up media muxer when one already exists.");
        }
        if (m4862F() && this.f4228U.isEmpty()) {
            throw new AssertionError("Audio is enabled but no audio sample is ready. Cannot start media muxer.");
        }
        InterfaceC1273e interfaceC1273e = this.f4227T;
        if (interfaceC1273e == null) {
            throw new AssertionError("Media muxer cannot be started without an encoded video frame.");
        }
        try {
            this.f4227T = null;
            List listM4859A = m4859A(interfaceC1273e.mo5173A0());
            long size = interfaceC1273e.size();
            Iterator it = listM4859A.iterator();
            while (it.hasNext()) {
                size += ((InterfaceC1273e) it.next()).size();
            }
            long j11 = this.f4223P;
            if (j11 != 0 && size > j11) {
                AbstractC0967c1.m3806a("Recorder", String.format("Initial data exceeds file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.f4223P)));
                m4867L(abstractC1235f, 2, null);
                interfaceC1273e.close();
                return;
            }
            try {
                MediaSpec mediaSpec = (MediaSpec) m4860B(this.f4208A);
                if (mediaSpec.mo4830c() == -1) {
                    m4843c0(this.f4256r, MediaSpec.m4827e(f4202j0.mo4830c()));
                } else {
                    MediaSpec.m4827e(mediaSpec.mo4830c());
                }
                new InterfaceC1607b() { // from class: androidx.camera.video.n
                    @Override // androidx.core.util.InterfaceC1607b
                    public final void accept(Object obj) {
                        this.f4561a.f4214G = (Uri) obj;
                    }
                };
                throw null;
            } catch (IOException e11) {
                m4867L(abstractC1235f, 5, e11);
                interfaceC1273e.close();
            }
        } catch (Throwable th2) {
            if (interfaceC1273e != null) {
                try {
                    interfaceC1273e.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // androidx.camera.video.VideoOutput
    /* renamed from: b */
    public void mo4883b(final SurfaceRequest surfaceRequest, final Timebase timebase) {
        synchronized (this.f4246h) {
            try {
                AbstractC0967c1.m3806a("Recorder", "Surface is requested in state: " + this.f4249k + ", Current surface: " + this.f4251m);
                if (this.f4249k == State.ERROR) {
                    m4879Y(State.CONFIGURING);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f4242e.execute(new Runnable() { // from class: androidx.camera.video.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f4609a.m4870O(surfaceRequest, timebase);
            }
        });
    }

    /* renamed from: b0 */
    public void m4884b0(AbstractC1235f abstractC1235f, long j11, int i11, Throwable th2) {
        if (this.f4253o) {
            return;
        }
        this.f4253o = true;
        this.f4225R = i11;
        this.f4226S = th2;
        if (m4862F()) {
            m4895w();
            this.f4211D.mo5105d(j11);
        }
        InterfaceC1273e interfaceC1273e = this.f4227T;
        if (interfaceC1273e != null) {
            interfaceC1273e.close();
            this.f4227T = null;
        }
        if (this.f4231X != VideoOutput.SourceState.ACTIVE_NON_STREAMING) {
            final InterfaceC1282h interfaceC1282h = this.f4209B;
            this.f4232Y = m4842V(new Runnable() { // from class: androidx.camera.video.u
                @Override // java.lang.Runnable
                public final void run() {
                    Recorder.m4849m(interfaceC1282h);
                }
            }, this.f4242e, 1000L, TimeUnit.MILLISECONDS);
        } else {
            m4841I(this.f4209B);
        }
        this.f4209B.mo5105d(j11);
    }

    @Override // androidx.camera.video.VideoOutput
    /* renamed from: c */
    public InterfaceC1124w1 mo4885c() {
        return this.f4208A;
    }

    @Override // androidx.camera.video.VideoOutput
    /* renamed from: d */
    public InterfaceC1124w1 mo4886d() {
        return this.f4234a;
    }

    /* renamed from: d0 */
    public final void m4887d0() {
        VideoEncoderSession videoEncoderSession = this.f4237b0;
        if (videoEncoderSession == null) {
            m4876U();
            return;
        }
        AbstractC1614i.m7170i(videoEncoderSession.m4943m() == this.f4209B);
        AbstractC0967c1.m3806a("Recorder", "Releasing video encoder: " + this.f4209B);
        this.f4237b0.m4948r();
        this.f4237b0 = null;
        this.f4209B = null;
        this.f4210C = null;
        m4878X(null);
    }

    @Override // androidx.camera.video.VideoOutput
    /* renamed from: e */
    public void mo4888e(final VideoOutput.SourceState sourceState) {
        this.f4242e.execute(new Runnable() { // from class: androidx.camera.video.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f4602a.m4869N(sourceState);
            }
        });
    }

    /* renamed from: e0 */
    public final void m4889e0(final AbstractC1235f abstractC1235f, boolean z11) {
        if (!this.f4257s.isEmpty()) {
            InterfaceFutureC11769o interfaceFutureC11769oM52415k = AbstractC15002n.m52415k(this.f4257s);
            if (!interfaceFutureC11769oM52415k.isDone()) {
                interfaceFutureC11769oM52415k.cancel(true);
            }
            this.f4257s.clear();
        }
        this.f4257s.add(CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b(abstractC1235f) { // from class: androidx.camera.video.y
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return Recorder.m4853q(this.f4623a, null, c1421a);
            }
        }));
        if (m4862F() && !z11) {
            this.f4257s.add(CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b(abstractC1235f) { // from class: androidx.camera.video.o
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return Recorder.m4847k(this.f4594a, null, c1421a);
                }
            }));
        }
        AbstractC15002n.m52414j(AbstractC15002n.m52415k(this.f4257s), new C1233d(), AbstractC1101a.m4330a());
    }

    @Override // androidx.camera.video.VideoOutput
    /* renamed from: f */
    public InterfaceC1249f0 mo4890f(CameraInfo cameraInfo) {
        return m4840D(cameraInfo, this.f4248j);
    }

    /* renamed from: f0 */
    public void m4891f0() {
    }

    @Override // androidx.camera.video.VideoOutput
    /* renamed from: g */
    public InterfaceC1124w1 mo4892g() {
        return this.f4236b;
    }

    /* renamed from: g0 */
    public final void m4893g0(State state) {
        if (!f4198f0.contains(this.f4249k)) {
            throw new AssertionError("Can only updated non-pending state from a pending state, but state is " + this.f4249k);
        }
        if (!f4199g0.contains(state)) {
            throw new AssertionError("Invalid state transition. State is not a valid non-pending state while in a pending state: " + state);
        }
        if (this.f4250l != state) {
            this.f4250l = state;
            this.f4234a.m4277g(StreamInfo.m4927e(this.f4251m, m4861E(state), this.f4254p));
        }
    }

    /* renamed from: h0 */
    public void m4894h0(InterfaceC1273e interfaceC1273e, AbstractC1235f abstractC1235f) throws Throwable {
        if (this.f4259u == null) {
            throw new AssertionError("Video data comes before the track is added to MediaMuxer.");
        }
        long size = this.f4215H + interfaceC1273e.size();
        long j11 = this.f4223P;
        long nanos = 0;
        if (j11 != 0 && size > j11) {
            AbstractC0967c1.m3806a("Recorder", String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.f4223P)));
            m4867L(abstractC1235f, 2, null);
            return;
        }
        long jMo5173A0 = interfaceC1273e.mo5173A0();
        long j12 = this.f4217J;
        if (j12 == LongCompanionObject.MAX_VALUE) {
            this.f4217J = jMo5173A0;
            AbstractC0967c1.m3806a("Recorder", String.format("First video time: %d (%s)", Long.valueOf(jMo5173A0), AbstractC22621c.m72027c(this.f4217J)));
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            nanos = timeUnit.toNanos(jMo5173A0 - Math.min(j12, this.f4220M));
            AbstractC1614i.m7171j(this.f4221N != LongCompanionObject.MAX_VALUE, "There should be a previous data for adjusting the duration.");
            long nanos2 = timeUnit.toNanos(jMo5173A0 - this.f4221N) + nanos;
            long j13 = this.f4224Q;
            if (j13 != 0 && nanos2 > j13) {
                AbstractC0967c1.m3806a("Recorder", String.format("Video data reaches duration limit %d > %d", Long.valueOf(nanos2), Long.valueOf(this.f4224Q)));
                m4867L(abstractC1235f, 9, null);
                return;
            }
        }
        this.f4264z.writeSampleData(this.f4259u.intValue(), interfaceC1273e.mo5176u0(), interfaceC1273e.mo5174W());
        this.f4215H = size;
        this.f4216I = nanos;
        this.f4221N = jMo5173A0;
        m4891f0();
    }

    /* renamed from: w */
    public final void m4895w() {
        while (!this.f4228U.isEmpty()) {
            this.f4228U.mo60975a();
        }
    }

    /* renamed from: x */
    public final MediaSpec m4896x(MediaSpec mediaSpec) {
        MediaSpec.AbstractC1229a abstractC1229aMo4832g = mediaSpec.mo4832g();
        if (mediaSpec.mo4831d().mo4969b() == -1) {
            abstractC1229aMo4832g.m4834b(new InterfaceC1607b() { // from class: androidx.camera.video.q
                @Override // androidx.core.util.InterfaceC1607b
                public final void accept(Object obj) {
                    ((AbstractC1355y0.a) obj).mo4975b(Recorder.f4201i0.mo4969b());
                }
            });
        }
        return abstractC1229aMo4832g.mo4833a();
    }

    /* renamed from: y */
    public final void m4897y(SurfaceRequest surfaceRequest, Timebase timebase, boolean z11) {
        if (surfaceRequest.m3712t()) {
            AbstractC0967c1.m3817l("Recorder", "Ignore the SurfaceRequest since it is already served.");
            return;
        }
        surfaceRequest.m3714v(this.f4242e, new SurfaceRequest.InterfaceC0954g() { // from class: androidx.camera.video.t
            @Override // androidx.camera.core.SurfaceRequest.InterfaceC0954g
            /* renamed from: a */
            public final void mo3732a(SurfaceRequest.AbstractC0953f abstractC0953f) {
                this.f4605a.f4255q = abstractC0953f;
            }
        });
        Size sizeM3708p = surfaceRequest.m3708p();
        DynamicRange dynamicRangeM3706n = surfaceRequest.m3706n();
        InterfaceC1249f0 interfaceC1249f0M4839C = m4839C(surfaceRequest.m3704l().mo2617a());
        AbstractC1324j abstractC1324jMo4959d = interfaceC1249f0M4839C.mo4959d(sizeM3708p, dynamicRangeM3706n);
        AbstractC0967c1.m3806a("Recorder", "Using supported quality of " + abstractC1324jMo4959d + " for surface size " + sizeM3708p);
        if (abstractC1324jMo4959d != AbstractC1324j.f4545g) {
            AbstractC22624f abstractC22624fMo4958c = interfaceC1249f0M4839C.mo4958c(abstractC1324jMo4959d, dynamicRangeM3706n);
            this.f4256r = abstractC22624fMo4958c;
            if (abstractC22624fMo4958c == null) {
                throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles  for advertised quality.");
            }
        }
        C1236g c1236g = this.f4243e0;
        if (c1236g != null) {
            c1236g.m4921j();
        }
        C1236g c1236g2 = new C1236g(surfaceRequest, timebase, z11 ? f4206n0 : 0);
        this.f4243e0 = c1236g2;
        c1236g2.m4923l();
    }

    /* renamed from: z */
    public void m4898z(int i11, Throwable th2) {
        throw new AssertionError("Attempted to finalize in-progress recording, but no recording is in progress.");
    }
}
