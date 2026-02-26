package androidx.camera.video;

import android.view.Surface;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.internal.encoder.InterfaceC1282h;
import androidx.camera.video.internal.encoder.InterfaceC1294l;
import androidx.camera.video.internal.encoder.InvalidConfigException;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.InterfaceC1607b;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;
import p315j$.util.Objects;
import p694w1.AbstractC22624f;
import p766y1.AbstractC23099c;

/* loaded from: classes3.dex */
public final class VideoEncoderSession {

    /* renamed from: a */
    public final Executor f4289a;

    /* renamed from: b */
    public final Executor f4290b;

    /* renamed from: c */
    public final InterfaceC1294l f4291c;

    /* renamed from: d */
    public InterfaceC1282h f4292d = null;

    /* renamed from: e */
    public Surface f4293e = null;

    /* renamed from: f */
    public SurfaceRequest f4294f = null;

    /* renamed from: g */
    public Executor f4295g = null;

    /* renamed from: h */
    public InterfaceC1282h.b.a f4296h = null;

    /* renamed from: i */
    public VideoEncoderState f4297i = VideoEncoderState.NOT_INITIALIZED;

    /* renamed from: j */
    public InterfaceFutureC11769o f4298j = AbstractC15002n.m52418n(new IllegalStateException("Cannot close the encoder before configuring."));

    /* renamed from: k */
    public CallbackToFutureAdapter.C1421a f4299k = null;

    /* renamed from: l */
    public InterfaceFutureC11769o f4300l = AbstractC15002n.m52418n(new IllegalStateException("Cannot close the encoder before configuring."));

    /* renamed from: m */
    public CallbackToFutureAdapter.C1421a f4301m = null;

    public enum VideoEncoderState {
        NOT_INITIALIZED,
        INITIALIZING,
        PENDING_RELEASE,
        READY,
        RELEASED
    }

    /* renamed from: androidx.camera.video.VideoEncoderSession$a */
    public class C1237a implements InterfaceC14991c {
        public C1237a() {
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(InterfaceC1282h interfaceC1282h) {
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            AbstractC0967c1.m3818m("VideoEncoderSession", "VideoEncoder configuration failed.", th2);
            VideoEncoderSession.this.m4948r();
        }
    }

    public VideoEncoderSession(InterfaceC1294l interfaceC1294l, Executor executor, Executor executor2) {
        this.f4289a = executor2;
        this.f4290b = executor;
        this.f4291c = interfaceC1294l;
    }

    /* renamed from: a */
    public static /* synthetic */ Object m4931a(VideoEncoderSession videoEncoderSession, SurfaceRequest surfaceRequest, Timebase timebase, AbstractC22624f abstractC22624f, MediaSpec mediaSpec, CallbackToFutureAdapter.C1421a c1421a) {
        videoEncoderSession.m4940j(surfaceRequest, timebase, abstractC22624f, mediaSpec, c1421a);
        return "ConfigureVideoEncoderFuture " + videoEncoderSession;
    }

    /* renamed from: d */
    public static /* synthetic */ Object m4934d(VideoEncoderSession videoEncoderSession, CallbackToFutureAdapter.C1421a c1421a) {
        videoEncoderSession.f4299k = c1421a;
        return "ReleasedFuture " + videoEncoderSession;
    }

    /* renamed from: f */
    public static /* synthetic */ Object m4936f(VideoEncoderSession videoEncoderSession, CallbackToFutureAdapter.C1421a c1421a) {
        videoEncoderSession.f4301m = c1421a;
        return "ReadyToReleaseFuture " + videoEncoderSession;
    }

    /* renamed from: g */
    public static /* synthetic */ void m4937g(final VideoEncoderSession videoEncoderSession, CallbackToFutureAdapter.C1421a c1421a, SurfaceRequest surfaceRequest, final Surface surface) throws ExecutionException, InterruptedException {
        Executor executor;
        int iOrdinal = videoEncoderSession.f4297i.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (surfaceRequest.m3712t()) {
                    AbstractC0967c1.m3806a("VideoEncoderSession", "Not provide surface, " + Objects.toString(surfaceRequest, "EMPTY") + " is already serviced.");
                    c1421a.m5632c(null);
                    videoEncoderSession.m4938h();
                    return;
                }
                videoEncoderSession.f4293e = surface;
                AbstractC0967c1.m3806a("VideoEncoderSession", "provide surface: " + surface);
                surfaceRequest.m3713u(surface, videoEncoderSession.f4290b, new InterfaceC1607b() { // from class: androidx.camera.video.q0
                    @Override // androidx.core.util.InterfaceC1607b
                    public final void accept(Object obj) {
                        this.f4599a.m4945o((SurfaceRequest.Result) obj);
                    }
                });
                videoEncoderSession.f4297i = VideoEncoderState.READY;
                c1421a.m5632c(videoEncoderSession.f4292d);
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    if (videoEncoderSession.f4296h != null && (executor = videoEncoderSession.f4295g) != null) {
                        executor.execute(new Runnable() { // from class: androidx.camera.video.r0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f4600a.f4296h.mo5183a(surface);
                            }
                        });
                    }
                    AbstractC0967c1.m3817l("VideoEncoderSession", "Surface is updated in READY state: " + surface);
                    return;
                }
                if (iOrdinal != 4) {
                    throw new IllegalStateException("State " + videoEncoderSession.f4297i + " is not handled");
                }
            }
        }
        AbstractC0967c1.m3806a("VideoEncoderSession", "Not provide surface in " + videoEncoderSession.f4297i);
        c1421a.m5632c(null);
    }

    /* renamed from: h */
    public final void m4938h() {
        int iOrdinal = this.f4297i.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            m4948r();
            return;
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            AbstractC0967c1.m3806a("VideoEncoderSession", "closeInternal in " + this.f4297i + " state");
            this.f4297i = VideoEncoderState.PENDING_RELEASE;
            return;
        }
        if (iOrdinal == 4) {
            AbstractC0967c1.m3806a("VideoEncoderSession", "closeInternal in RELEASED state, No-op");
            return;
        }
        throw new IllegalStateException("State " + this.f4297i + " is not handled");
    }

    /* renamed from: i */
    public InterfaceFutureC11769o m4939i(final SurfaceRequest surfaceRequest, final Timebase timebase, final MediaSpec mediaSpec, final AbstractC22624f abstractC22624f) {
        if (this.f4297i.ordinal() != 0) {
            return AbstractC15002n.m52418n(new IllegalStateException("configure() shouldn't be called in " + this.f4297i));
        }
        this.f4297i = VideoEncoderState.INITIALIZING;
        this.f4294f = surfaceRequest;
        AbstractC0967c1.m3806a("VideoEncoderSession", "Create VideoEncoderSession: " + this);
        this.f4298j = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.video.t0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return VideoEncoderSession.m4934d(this.f4606a, c1421a);
            }
        });
        this.f4300l = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.video.u0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return VideoEncoderSession.m4936f(this.f4608a, c1421a);
            }
        });
        InterfaceFutureC11769o interfaceFutureC11769oM5629a = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.video.v0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return VideoEncoderSession.m4931a(this.f4612a, surfaceRequest, timebase, abstractC22624f, mediaSpec, c1421a);
            }
        });
        AbstractC15002n.m52414j(interfaceFutureC11769oM5629a, new C1237a(), this.f4290b);
        return AbstractC15002n.m52423s(interfaceFutureC11769oM5629a);
    }

    /* renamed from: j */
    public final void m4940j(final SurfaceRequest surfaceRequest, Timebase timebase, AbstractC22624f abstractC22624f, MediaSpec mediaSpec, final CallbackToFutureAdapter.C1421a c1421a) {
        DynamicRange dynamicRangeM3706n = surfaceRequest.m3706n();
        try {
            InterfaceC1282h interfaceC1282hMo5189a = this.f4291c.mo5189a(this.f4289a, AbstractC23099c.m73074c(AbstractC23099c.m73075d(mediaSpec, dynamicRangeM3706n, abstractC22624f), timebase, mediaSpec.mo4831d(), surfaceRequest.m3708p(), dynamicRangeM3706n, surfaceRequest.m3707o()));
            this.f4292d = interfaceC1282hMo5189a;
            InterfaceC1282h.a aVarMo5103b = interfaceC1282hMo5189a.mo5103b();
            if (aVarMo5103b instanceof InterfaceC1282h.b) {
                ((InterfaceC1282h.b) aVarMo5103b).mo5138a(this.f4290b, new InterfaceC1282h.b.a() { // from class: androidx.camera.video.w0
                    @Override // androidx.camera.video.internal.encoder.InterfaceC1282h.b.a
                    /* renamed from: a */
                    public final void mo5183a(Surface surface) throws ExecutionException, InterruptedException {
                        VideoEncoderSession.m4937g(this.f4619a, c1421a, surfaceRequest, surface);
                    }
                });
            } else {
                c1421a.m5635f(new AssertionError("The EncoderInput of video isn't a SurfaceInput."));
            }
        } catch (InvalidConfigException e11) {
            AbstractC0967c1.m3809d("VideoEncoderSession", "Unable to initialize video encoder.", e11);
            c1421a.m5635f(e11);
        }
    }

    /* renamed from: k */
    public Surface m4941k() {
        if (this.f4297i != VideoEncoderState.READY) {
            return null;
        }
        return this.f4293e;
    }

    /* renamed from: l */
    public InterfaceFutureC11769o m4942l() {
        return AbstractC15002n.m52423s(this.f4300l);
    }

    /* renamed from: m */
    public InterfaceC1282h m4943m() {
        return this.f4292d;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m4944n(androidx.camera.core.SurfaceRequest r5) {
        /*
            r4 = this;
            androidx.camera.video.VideoEncoderSession$VideoEncoderState r0 = r4.f4297i
            int r0 = r0.ordinal()
            r1 = 0
            if (r0 == 0) goto L39
            r2 = 1
            if (r0 == r2) goto L34
            r3 = 2
            if (r0 == r3) goto L39
            r3 = 3
            if (r0 == r3) goto L34
            r5 = 4
            if (r0 != r5) goto L16
            goto L39
        L16:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "State "
            r0.append(r1)
            androidx.camera.video.VideoEncoderSession$VideoEncoderState r1 = r4.f4297i
            r0.append(r1)
            java.lang.String r1 = " is not handled"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L34:
            androidx.camera.core.SurfaceRequest r0 = r4.f4294f
            if (r0 != r5) goto L39
            return r2
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.video.VideoEncoderSession.m4944n(androidx.camera.core.SurfaceRequest):boolean");
    }

    /* renamed from: o */
    public final void m4945o(SurfaceRequest.Result result) {
        AbstractC0967c1.m3806a("VideoEncoderSession", "Surface can be closed: " + result.mo3719b().hashCode());
        Surface surfaceMo3719b = result.mo3719b();
        if (surfaceMo3719b != this.f4293e) {
            surfaceMo3719b.release();
            return;
        }
        this.f4293e = null;
        this.f4301m.m5632c(this.f4292d);
        m4938h();
    }

    /* renamed from: p */
    public void m4946p(Executor executor, InterfaceC1282h.b.a aVar) {
        this.f4295g = executor;
        this.f4296h = aVar;
    }

    /* renamed from: q */
    public InterfaceFutureC11769o m4947q() {
        m4938h();
        return AbstractC15002n.m52423s(this.f4298j);
    }

    /* renamed from: r */
    public void m4948r() {
        int iOrdinal = this.f4297i.ordinal();
        if (iOrdinal == 0) {
            this.f4297i = VideoEncoderState.RELEASED;
            return;
        }
        if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new IllegalStateException("State " + this.f4297i + " is not handled");
            }
            AbstractC0967c1.m3806a("VideoEncoderSession", "terminateNow in " + this.f4297i + ", No-op");
            return;
        }
        this.f4297i = VideoEncoderState.RELEASED;
        this.f4301m.m5632c(this.f4292d);
        this.f4294f = null;
        if (this.f4292d == null) {
            AbstractC0967c1.m3817l("VideoEncoderSession", "There's no VideoEncoder to release! Finish release completer.");
            this.f4299k.m5632c(null);
            return;
        }
        AbstractC0967c1.m3806a("VideoEncoderSession", "VideoEncoder is releasing: " + this.f4292d);
        this.f4292d.mo5102a();
        this.f4292d.mo5107f().mo5612b(new Runnable() { // from class: androidx.camera.video.s0
            @Override // java.lang.Runnable
            public final void run() {
                this.f4604a.f4299k.m5632c(null);
            }
        }, this.f4290b);
        this.f4292d = null;
    }

    public String toString() {
        return "VideoEncoderSession@" + hashCode() + " for " + Objects.toString(this.f4294f, "SURFACE_REQUEST_NOT_CONFIGURED");
    }
}
