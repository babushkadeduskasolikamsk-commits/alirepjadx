package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Range;
import android.view.Surface;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.InterfaceC1124w1;
import androidx.camera.core.impl.Timebase;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.video.internal.BufferProvider$State;
import androidx.camera.video.internal.compat.quirk.AudioEncoderIgnoresInputTimestampQuirk;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.compat.quirk.CodecStuckOnFlushQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import androidx.camera.video.internal.compat.quirk.SignalEosOutputBufferNotComeQuirk;
import androidx.camera.video.internal.compat.quirk.StopCodecAfterSurfaceRemovalCrashMediaServerQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk;
import androidx.camera.video.internal.encoder.EncoderImpl;
import androidx.camera.video.internal.encoder.InterfaceC1282h;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;
import p006a2.C0069e;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;
import p315j$.util.Objects;
import p694w1.AbstractC22621c;
import p729x1.AbstractC22873c;
import p801z1.AbstractC23295a;

/* loaded from: classes3.dex */
public class EncoderImpl implements InterfaceC1282h {

    /* renamed from: E */
    public static final Range f4366E;

    /* renamed from: D */
    public Future f4370D;

    /* renamed from: a */
    public final String f4371a;

    /* renamed from: c */
    public final boolean f4373c;

    /* renamed from: d */
    public final MediaFormat f4374d;

    /* renamed from: e */
    public final MediaCodec f4375e;

    /* renamed from: f */
    public final InterfaceC1282h.a f4376f;

    /* renamed from: g */
    public final InterfaceC1317w0 f4377g;

    /* renamed from: h */
    public final Executor f4378h;

    /* renamed from: i */
    public final InterfaceFutureC11769o f4379i;

    /* renamed from: j */
    public final CallbackToFutureAdapter.C1421a f4380j;

    /* renamed from: p */
    public final Timebase f4386p;

    /* renamed from: t */
    public InternalState f4390t;

    /* renamed from: b */
    public final Object f4372b = new Object();

    /* renamed from: k */
    public final Queue f4381k = new ArrayDeque();

    /* renamed from: l */
    public final Queue f4382l = new ArrayDeque();

    /* renamed from: m */
    public final Set f4383m = new HashSet();

    /* renamed from: n */
    public final Set f4384n = new HashSet();

    /* renamed from: o */
    public final Deque f4385o = new ArrayDeque();

    /* renamed from: q */
    public final InterfaceC1275e1 f4387q = new C1272d1();

    /* renamed from: r */
    public InterfaceC1288j f4388r = InterfaceC1288j.f4480a;

    /* renamed from: s */
    public Executor f4389s = AbstractC1101a.m4330a();

    /* renamed from: u */
    public Range f4391u = f4366E;

    /* renamed from: v */
    public long f4392v = 0;

    /* renamed from: w */
    public boolean f4393w = false;

    /* renamed from: x */
    public Long f4394x = null;

    /* renamed from: y */
    public Future f4395y = null;

    /* renamed from: z */
    public C1259d f4396z = null;

    /* renamed from: A */
    public boolean f4367A = false;

    /* renamed from: B */
    public boolean f4368B = false;

    /* renamed from: C */
    public boolean f4369C = false;

    public enum InternalState {
        CONFIGURED,
        STARTED,
        PAUSED,
        STOPPING,
        PENDING_START,
        PENDING_START_PAUSED,
        PENDING_RELEASE,
        ERROR,
        RELEASED
    }

    /* renamed from: androidx.camera.video.internal.encoder.EncoderImpl$a */
    public class C1256a implements InterfaceC14991c {

        /* renamed from: androidx.camera.video.internal.encoder.EncoderImpl$a$a */
        public class a implements InterfaceC14991c {
            public a() {
            }

            @Override // p254h1.InterfaceC14991c
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Void r12) {
            }

            @Override // p254h1.InterfaceC14991c
            public void onFailure(Throwable th2) {
                if (th2 instanceof MediaCodec.CodecException) {
                    EncoderImpl.this.m5086I((MediaCodec.CodecException) th2);
                } else {
                    EncoderImpl.this.m5085H(0, th2.getMessage(), th2);
                }
            }
        }

        public C1256a() {
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(InterfaceC1321y0 interfaceC1321y0) {
            interfaceC1321y0.mo5145c(EncoderImpl.this.m5083F());
            interfaceC1321y0.mo5143a(true);
            interfaceC1321y0.mo5144b();
            AbstractC15002n.m52414j(interfaceC1321y0.mo5146d(), new a(), EncoderImpl.this.f4378h);
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            EncoderImpl.this.m5085H(0, "Unable to acquire InputBuffer.", th2);
        }
    }

    /* renamed from: androidx.camera.video.internal.encoder.EncoderImpl$b */
    public static class C1257b {
        /* renamed from: a */
        public static Surface m5112a() {
            return MediaCodec.createPersistentInputSurface();
        }

        /* renamed from: b */
        public static void m5113b(MediaCodec mediaCodec, Surface surface) {
            mediaCodec.setInputSurface(surface);
        }
    }

    /* renamed from: androidx.camera.video.internal.encoder.EncoderImpl$c */
    public class C1258c implements InterfaceC1282h.a, InterfaceC1124w1 {

        /* renamed from: a */
        public final Map f4399a = new LinkedHashMap();

        /* renamed from: b */
        public BufferProvider$State f4400b = BufferProvider$State.INACTIVE;

        /* renamed from: c */
        public final List f4401c = new ArrayList();

        public C1258c() {
        }

        /* renamed from: g */
        public static /* synthetic */ Object m5116g(final C1258c c1258c, final CallbackToFutureAdapter.C1421a c1421a) {
            EncoderImpl.this.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.e0
                @Override // java.lang.Runnable
                public final void run() {
                    c1421a.m5632c(this.f4458a.f4400b);
                }
            });
            return "fetchData";
        }

        /* renamed from: h */
        public static /* synthetic */ void m5117h(C1258c c1258c, final InterfaceC1124w1.a aVar, Executor executor) {
            c1258c.f4399a.put((InterfaceC1124w1.a) AbstractC1614i.m7168g(aVar), (Executor) AbstractC1614i.m7168g(executor));
            final BufferProvider$State bufferProvider$State = c1258c.f4400b;
            executor.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.f0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo4082a(bufferProvider$State);
                }
            });
        }

        @Override // androidx.camera.core.impl.InterfaceC1124w1
        /* renamed from: b */
        public InterfaceFutureC11769o mo4222b() {
            return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.video.internal.encoder.h0
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return EncoderImpl.C1258c.m5116g(this.f4477a, c1421a);
                }
            });
        }

        @Override // androidx.camera.core.impl.InterfaceC1124w1
        /* renamed from: c */
        public void mo4223c(final Executor executor, final InterfaceC1124w1.a aVar) {
            EncoderImpl.this.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.g0
                @Override // java.lang.Runnable
                public final void run() {
                    EncoderImpl.C1258c.m5117h(this.f4470a, aVar, executor);
                }
            });
        }

        @Override // androidx.camera.core.impl.InterfaceC1124w1
        /* renamed from: d */
        public void mo4224d(final InterfaceC1124w1.a aVar) {
            EncoderImpl.this.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4481a.f4399a.remove(AbstractC1614i.m7168g(aVar));
                }
            });
        }

        /* renamed from: k */
        public void m5120k(boolean z11) {
            final BufferProvider$State bufferProvider$State = z11 ? BufferProvider$State.ACTIVE : BufferProvider$State.INACTIVE;
            if (this.f4400b == bufferProvider$State) {
                return;
            }
            this.f4400b = bufferProvider$State;
            if (bufferProvider$State == BufferProvider$State.INACTIVE) {
                Iterator it = this.f4401c.iterator();
                while (it.hasNext()) {
                    ((InterfaceFutureC11769o) it.next()).cancel(true);
                }
                this.f4401c.clear();
            }
            for (final Map.Entry entry : this.f4399a.entrySet()) {
                try {
                    ((Executor) entry.getValue()).execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.i0
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((InterfaceC1124w1.a) entry.getKey()).mo4082a(bufferProvider$State);
                        }
                    });
                } catch (RejectedExecutionException e11) {
                    AbstractC0967c1.m3809d(EncoderImpl.this.f4371a, "Unable to post to the supplied executor.", e11);
                }
            }
        }
    }

    /* renamed from: androidx.camera.video.internal.encoder.EncoderImpl$d */
    public class C1259d extends MediaCodec.Callback {

        /* renamed from: a */
        public final C0069e f4403a;

        /* renamed from: b */
        public boolean f4404b;

        /* renamed from: c */
        public boolean f4405c = false;

        /* renamed from: d */
        public boolean f4406d = false;

        /* renamed from: e */
        public boolean f4407e = false;

        /* renamed from: f */
        public long f4408f = 0;

        /* renamed from: g */
        public long f4409g = 0;

        /* renamed from: h */
        public boolean f4410h = false;

        /* renamed from: i */
        public boolean f4411i = false;

        /* renamed from: j */
        public boolean f4412j = false;

        /* renamed from: androidx.camera.video.internal.encoder.EncoderImpl$d$a */
        public class a implements InterfaceC14991c {

            /* renamed from: a */
            public final /* synthetic */ C1279g f4414a;

            public a(C1279g c1279g) {
                this.f4414a = c1279g;
            }

            @Override // p254h1.InterfaceC14991c
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Void r22) {
                EncoderImpl.this.f4384n.remove(this.f4414a);
            }

            @Override // p254h1.InterfaceC14991c
            public void onFailure(Throwable th2) {
                EncoderImpl.this.f4384n.remove(this.f4414a);
                if (th2 instanceof MediaCodec.CodecException) {
                    EncoderImpl.this.m5086I((MediaCodec.CodecException) th2);
                } else {
                    EncoderImpl.this.m5085H(0, th2.getMessage(), th2);
                }
            }
        }

        public C1259d() {
            this.f4404b = true;
            if (EncoderImpl.this.f4373c) {
                this.f4403a = new C0069e(EncoderImpl.this.f4387q, EncoderImpl.this.f4386p, (CameraUseInconsistentTimebaseQuirk) AbstractC22873c.m72509b(CameraUseInconsistentTimebaseQuirk.class));
            } else {
                this.f4403a = null;
            }
            CodecStuckOnFlushQuirk codecStuckOnFlushQuirk = (CodecStuckOnFlushQuirk) AbstractC22873c.m72509b(CodecStuckOnFlushQuirk.class);
            if (codecStuckOnFlushQuirk == null || !codecStuckOnFlushQuirk.m5003e(EncoderImpl.this.f4374d.getString("mime"))) {
                return;
            }
            this.f4404b = false;
        }

        /* renamed from: a */
        public static /* synthetic */ void m5121a(C1259d c1259d, Executor executor, final InterfaceC1288j interfaceC1288j) {
            if (EncoderImpl.this.f4390t == InternalState.ERROR) {
                return;
            }
            try {
                Objects.requireNonNull(interfaceC1288j);
                executor.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.r0
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC1288j.mo4901b();
                    }
                });
            } catch (RejectedExecutionException e11) {
                AbstractC0967c1.m3809d(EncoderImpl.this.f4371a, "Unable to post to the supplied executor.", e11);
            }
        }

        /* renamed from: d */
        public static /* synthetic */ void m5124d(C1259d c1259d, MediaCodec.BufferInfo bufferInfo, MediaCodec mediaCodec, int i11) {
            final InterfaceC1288j interfaceC1288j;
            Executor executor;
            if (c1259d.f4412j) {
                AbstractC0967c1.m3817l(EncoderImpl.this.f4371a, "Receives frame after codec is reset.");
                return;
            }
            switch (EncoderImpl.this.f4390t) {
                case CONFIGURED:
                case ERROR:
                case RELEASED:
                    return;
                case STARTED:
                case PAUSED:
                case STOPPING:
                case PENDING_START:
                case PENDING_START_PAUSED:
                case PENDING_RELEASE:
                    synchronized (EncoderImpl.this.f4372b) {
                        EncoderImpl encoderImpl = EncoderImpl.this;
                        interfaceC1288j = encoderImpl.f4388r;
                        executor = encoderImpl.f4389s;
                    }
                    if (!c1259d.f4405c) {
                        c1259d.f4405c = true;
                        try {
                            Objects.requireNonNull(interfaceC1288j);
                            executor.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.k0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    interfaceC1288j.mo4904e();
                                }
                            });
                        } catch (RejectedExecutionException e11) {
                            AbstractC0967c1.m3809d(EncoderImpl.this.f4371a, "Unable to post to the supplied executor.", e11);
                        }
                    }
                    if (c1259d.m5128h(bufferInfo)) {
                        if (!c1259d.f4406d) {
                            c1259d.f4406d = true;
                            AbstractC0967c1.m3806a(EncoderImpl.this.f4371a, "data timestampUs = " + bufferInfo.presentationTimeUs + ", data timebase = " + EncoderImpl.this.f4386p + ", current system uptimeMs = " + SystemClock.uptimeMillis() + ", current system realtimeMs = " + SystemClock.elapsedRealtime());
                        }
                        MediaCodec.BufferInfo bufferInfoM5132l = c1259d.m5132l(bufferInfo);
                        c1259d.f4409g = bufferInfoM5132l.presentationTimeUs;
                        try {
                            c1259d.m5133m(new C1279g(mediaCodec, i11, bufferInfoM5132l), interfaceC1288j, executor);
                        } catch (MediaCodec.CodecException e12) {
                            EncoderImpl.this.m5086I(e12);
                            return;
                        }
                    } else {
                        try {
                            EncoderImpl.this.f4375e.releaseOutputBuffer(i11, false);
                        } catch (MediaCodec.CodecException e13) {
                            EncoderImpl.this.m5086I(e13);
                            return;
                        }
                    }
                    if (c1259d.f4407e || !c1259d.m5129i(bufferInfo)) {
                        return;
                    }
                    c1259d.m5131k();
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + EncoderImpl.this.f4390t);
            }
        }

        /* renamed from: e */
        public static /* synthetic */ void m5125e(C1259d c1259d, final MediaFormat mediaFormat) {
            final InterfaceC1288j interfaceC1288j;
            Executor executor;
            if (c1259d.f4412j) {
                AbstractC0967c1.m3817l(EncoderImpl.this.f4371a, "Receives onOutputFormatChanged after codec is reset.");
                return;
            }
            switch (EncoderImpl.this.f4390t) {
                case CONFIGURED:
                case ERROR:
                case RELEASED:
                    return;
                case STARTED:
                case PAUSED:
                case STOPPING:
                case PENDING_START:
                case PENDING_START_PAUSED:
                case PENDING_RELEASE:
                    synchronized (EncoderImpl.this.f4372b) {
                        EncoderImpl encoderImpl = EncoderImpl.this;
                        interfaceC1288j = encoderImpl.f4388r;
                        executor = encoderImpl.f4389s;
                    }
                    try {
                        executor.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.m0
                            @Override // java.lang.Runnable
                            public final void run() {
                                interfaceC1288j.mo4900a(new InterfaceC1266b1() { // from class: androidx.camera.video.internal.encoder.p0
                                });
                            }
                        });
                        return;
                    } catch (RejectedExecutionException e11) {
                        AbstractC0967c1.m3809d(EncoderImpl.this.f4371a, "Unable to post to the supplied executor.", e11);
                        return;
                    }
                default:
                    throw new IllegalStateException("Unknown state: " + EncoderImpl.this.f4390t);
            }
        }

        /* renamed from: f */
        public static /* synthetic */ void m5126f(C1259d c1259d, int i11) throws MediaCodec.CryptoException {
            if (c1259d.f4412j) {
                AbstractC0967c1.m3817l(EncoderImpl.this.f4371a, "Receives input frame after codec is reset.");
                return;
            }
            switch (EncoderImpl.this.f4390t) {
                case CONFIGURED:
                case ERROR:
                case RELEASED:
                    return;
                case STARTED:
                case PAUSED:
                case STOPPING:
                case PENDING_START:
                case PENDING_START_PAUSED:
                case PENDING_RELEASE:
                    EncoderImpl.this.f4381k.offer(Integer.valueOf(i11));
                    EncoderImpl.this.m5090O();
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + EncoderImpl.this.f4390t);
            }
        }

        /* renamed from: g */
        public static /* synthetic */ void m5127g(C1259d c1259d, MediaCodec.CodecException codecException) {
            switch (EncoderImpl.this.f4390t) {
                case CONFIGURED:
                case ERROR:
                case RELEASED:
                    return;
                case STARTED:
                case PAUSED:
                case STOPPING:
                case PENDING_START:
                case PENDING_START_PAUSED:
                case PENDING_RELEASE:
                    EncoderImpl.this.m5086I(codecException);
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + EncoderImpl.this.f4390t);
            }
        }

        /* renamed from: h */
        public final boolean m5128h(MediaCodec.BufferInfo bufferInfo) {
            if (this.f4407e) {
                AbstractC0967c1.m3806a(EncoderImpl.this.f4371a, "Drop buffer by already reach end of stream.");
                return false;
            }
            if (bufferInfo.size <= 0) {
                AbstractC0967c1.m3806a(EncoderImpl.this.f4371a, "Drop buffer by invalid buffer size.");
                return false;
            }
            if ((bufferInfo.flags & 2) != 0) {
                AbstractC0967c1.m3806a(EncoderImpl.this.f4371a, "Drop buffer by codec config.");
                return false;
            }
            C0069e c0069e = this.f4403a;
            if (c0069e != null) {
                bufferInfo.presentationTimeUs = c0069e.m159b(bufferInfo.presentationTimeUs);
            }
            long j11 = bufferInfo.presentationTimeUs;
            if (j11 <= this.f4408f) {
                AbstractC0967c1.m3806a(EncoderImpl.this.f4371a, "Drop buffer by out of order buffer from MediaCodec.");
                return false;
            }
            this.f4408f = j11;
            if (!EncoderImpl.this.f4391u.contains((Range) Long.valueOf(j11))) {
                AbstractC0967c1.m3806a(EncoderImpl.this.f4371a, "Drop buffer by not in start-stop range.");
                EncoderImpl encoderImpl = EncoderImpl.this;
                if (encoderImpl.f4393w && bufferInfo.presentationTimeUs >= ((Long) encoderImpl.f4391u.getUpper()).longValue()) {
                    Future future = EncoderImpl.this.f4395y;
                    if (future != null) {
                        future.cancel(true);
                    }
                    EncoderImpl.this.f4394x = Long.valueOf(bufferInfo.presentationTimeUs);
                    EncoderImpl.this.m5097V();
                    EncoderImpl.this.f4393w = false;
                }
                return false;
            }
            if (m5135o(bufferInfo)) {
                AbstractC0967c1.m3806a(EncoderImpl.this.f4371a, "Drop buffer by pause.");
                return false;
            }
            if (EncoderImpl.this.m5084G(bufferInfo) <= this.f4409g) {
                AbstractC0967c1.m3806a(EncoderImpl.this.f4371a, "Drop buffer by adjusted time is less than the last sent time.");
                if (EncoderImpl.this.f4373c && EncoderImpl.m5061N(bufferInfo)) {
                    this.f4411i = true;
                }
                return false;
            }
            if (!this.f4406d && !this.f4411i && EncoderImpl.this.f4373c) {
                this.f4411i = true;
            }
            if (this.f4411i) {
                if (!EncoderImpl.m5061N(bufferInfo)) {
                    AbstractC0967c1.m3806a(EncoderImpl.this.f4371a, "Drop buffer by not a key frame.");
                    EncoderImpl.this.m5093R();
                    return false;
                }
                this.f4411i = false;
            }
            return true;
        }

        /* renamed from: i */
        public final boolean m5129i(MediaCodec.BufferInfo bufferInfo) {
            if (EncoderImpl.m5060K(bufferInfo)) {
                return true;
            }
            return this.f4404b && m5130j(bufferInfo);
        }

        /* renamed from: j */
        public final boolean m5130j(MediaCodec.BufferInfo bufferInfo) {
            EncoderImpl encoderImpl = EncoderImpl.this;
            return encoderImpl.f4369C && bufferInfo.presentationTimeUs > ((Long) encoderImpl.f4391u.getUpper()).longValue();
        }

        /* renamed from: k */
        public void m5131k() {
            EncoderImpl encoderImpl;
            final InterfaceC1288j interfaceC1288j;
            final Executor executor;
            if (this.f4407e) {
                return;
            }
            this.f4407e = true;
            if (EncoderImpl.this.f4370D != null) {
                EncoderImpl.this.f4370D.cancel(false);
                EncoderImpl.this.f4370D = null;
            }
            synchronized (EncoderImpl.this.f4372b) {
                encoderImpl = EncoderImpl.this;
                interfaceC1288j = encoderImpl.f4388r;
                executor = encoderImpl.f4389s;
            }
            encoderImpl.m5100Y(new Runnable() { // from class: androidx.camera.video.internal.encoder.n0
                @Override // java.lang.Runnable
                public final void run() {
                    EncoderImpl.C1259d.m5121a(this.f4496a, executor, interfaceC1288j);
                }
            });
        }

        /* renamed from: l */
        public final MediaCodec.BufferInfo m5132l(MediaCodec.BufferInfo bufferInfo) {
            long jM5084G = EncoderImpl.this.m5084G(bufferInfo);
            if (bufferInfo.presentationTimeUs == jM5084G) {
                return bufferInfo;
            }
            AbstractC1614i.m7170i(jM5084G > this.f4409g);
            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
            bufferInfo2.set(bufferInfo.offset, bufferInfo.size, jM5084G, bufferInfo.flags);
            return bufferInfo2;
        }

        /* renamed from: m */
        public final void m5133m(final C1279g c1279g, final InterfaceC1288j interfaceC1288j, Executor executor) {
            EncoderImpl.this.f4384n.add(c1279g);
            AbstractC15002n.m52414j(c1279g.m5180b(), new a(c1279g), EncoderImpl.this.f4378h);
            try {
                executor.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC1288j.mo4902c(c1279g);
                    }
                });
            } catch (RejectedExecutionException e11) {
                AbstractC0967c1.m3809d(EncoderImpl.this.f4371a, "Unable to post to the supplied executor.", e11);
                c1279g.close();
            }
        }

        /* renamed from: n */
        public void m5134n() {
            this.f4412j = true;
        }

        /* renamed from: o */
        public final boolean m5135o(MediaCodec.BufferInfo bufferInfo) {
            Executor executor;
            final InterfaceC1288j interfaceC1288j;
            EncoderImpl.this.m5101Z(bufferInfo.presentationTimeUs);
            boolean zM5089M = EncoderImpl.this.m5089M(bufferInfo.presentationTimeUs);
            boolean z11 = this.f4410h;
            if (!z11 && zM5089M) {
                AbstractC0967c1.m3806a(EncoderImpl.this.f4371a, "Switch to pause state");
                this.f4410h = true;
                synchronized (EncoderImpl.this.f4372b) {
                    EncoderImpl encoderImpl = EncoderImpl.this;
                    executor = encoderImpl.f4389s;
                    interfaceC1288j = encoderImpl.f4388r;
                }
                Objects.requireNonNull(interfaceC1288j);
                executor.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC1288j.mo4903d();
                    }
                });
                EncoderImpl encoderImpl2 = EncoderImpl.this;
                if (encoderImpl2.f4390t == InternalState.PAUSED && ((encoderImpl2.f4373c || AbstractC22873c.m72509b(AudioEncoderIgnoresInputTimestampQuirk.class) == null) && (!EncoderImpl.this.f4373c || AbstractC22873c.m72509b(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class) == null))) {
                    InterfaceC1282h.a aVar = EncoderImpl.this.f4376f;
                    if (aVar instanceof C1258c) {
                        ((C1258c) aVar).m5120k(false);
                    }
                    EncoderImpl.this.m5095T(true);
                }
                EncoderImpl.this.f4394x = Long.valueOf(bufferInfo.presentationTimeUs);
                EncoderImpl encoderImpl3 = EncoderImpl.this;
                if (encoderImpl3.f4393w) {
                    Future future = encoderImpl3.f4395y;
                    if (future != null) {
                        future.cancel(true);
                    }
                    EncoderImpl.this.m5097V();
                    EncoderImpl.this.f4393w = false;
                }
            } else if (z11 && !zM5089M) {
                AbstractC0967c1.m3806a(EncoderImpl.this.f4371a, "Switch to resume state");
                this.f4410h = false;
                if (EncoderImpl.this.f4373c && !EncoderImpl.m5061N(bufferInfo)) {
                    this.f4411i = true;
                }
            }
            return this.f4410h;
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(MediaCodec mediaCodec, final MediaCodec.CodecException codecException) {
            EncoderImpl.this.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.u0
                @Override // java.lang.Runnable
                public final void run() {
                    EncoderImpl.C1259d.m5127g(this.f4523a, codecException);
                }
            });
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(MediaCodec mediaCodec, final int i11) {
            EncoderImpl.this.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.s0
                @Override // java.lang.Runnable
                public final void run() throws MediaCodec.CryptoException {
                    EncoderImpl.C1259d.m5126f(this.f4512a, i11);
                }
            });
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(final MediaCodec mediaCodec, final int i11, final MediaCodec.BufferInfo bufferInfo) {
            EncoderImpl.this.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.t0
                @Override // java.lang.Runnable
                public final void run() {
                    EncoderImpl.C1259d.m5124d(this.f4518a, bufferInfo, mediaCodec, i11);
                }
            });
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(MediaCodec mediaCodec, final MediaFormat mediaFormat) {
            EncoderImpl.this.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.l0
                @Override // java.lang.Runnable
                public final void run() {
                    EncoderImpl.C1259d.m5125e(this.f4486a, mediaFormat);
                }
            });
        }
    }

    /* renamed from: androidx.camera.video.internal.encoder.EncoderImpl$e */
    public class C1260e implements InterfaceC1282h.b {

        /* renamed from: b */
        public Surface f4417b;

        /* renamed from: d */
        public InterfaceC1282h.b.a f4419d;

        /* renamed from: e */
        public Executor f4420e;

        /* renamed from: a */
        public final Object f4416a = new Object();

        /* renamed from: c */
        public final Set f4418c = new HashSet();

        public C1260e() {
        }

        @Override // androidx.camera.video.internal.encoder.InterfaceC1282h.b
        /* renamed from: a */
        public void mo5138a(Executor executor, InterfaceC1282h.b.a aVar) {
            Surface surface;
            synchronized (this.f4416a) {
                this.f4419d = (InterfaceC1282h.b.a) AbstractC1614i.m7168g(aVar);
                this.f4420e = (Executor) AbstractC1614i.m7168g(executor);
                surface = this.f4417b;
            }
            if (surface != null) {
                m5139c(executor, aVar, surface);
            }
        }

        /* renamed from: c */
        public final void m5139c(Executor executor, final InterfaceC1282h.b.a aVar, final Surface surface) {
            try {
                executor.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.v0
                    @Override // java.lang.Runnable
                    public final void run() {
                        aVar.mo5183a(surface);
                    }
                });
            } catch (RejectedExecutionException e11) {
                AbstractC0967c1.m3809d(EncoderImpl.this.f4371a, "Unable to post to the supplied executor.", e11);
            }
        }

        /* renamed from: d */
        public void m5140d() {
            Surface surface;
            HashSet hashSet;
            synchronized (this.f4416a) {
                surface = this.f4417b;
                this.f4417b = null;
                hashSet = new HashSet(this.f4418c);
                this.f4418c.clear();
            }
            if (surface != null) {
                surface.release();
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Surface) it.next()).release();
            }
        }

        /* renamed from: e */
        public void m5141e() {
            Surface surfaceCreateInputSurface;
            InterfaceC1282h.b.a aVar;
            Executor executor;
            EncoderNotUsePersistentInputSurfaceQuirk encoderNotUsePersistentInputSurfaceQuirk = (EncoderNotUsePersistentInputSurfaceQuirk) AbstractC22873c.m72509b(EncoderNotUsePersistentInputSurfaceQuirk.class);
            synchronized (this.f4416a) {
                try {
                    if (encoderNotUsePersistentInputSurfaceQuirk == null) {
                        if (this.f4417b == null) {
                            surfaceCreateInputSurface = C1257b.m5112a();
                            this.f4417b = surfaceCreateInputSurface;
                        } else {
                            surfaceCreateInputSurface = null;
                        }
                        C1257b.m5113b(EncoderImpl.this.f4375e, this.f4417b);
                    } else {
                        Surface surface = this.f4417b;
                        if (surface != null) {
                            this.f4418c.add(surface);
                        }
                        surfaceCreateInputSurface = EncoderImpl.this.f4375e.createInputSurface();
                        this.f4417b = surfaceCreateInputSurface;
                    }
                    aVar = this.f4419d;
                    executor = this.f4420e;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (surfaceCreateInputSurface == null || aVar == null || executor == null) {
                return;
            }
            m5139c(executor, aVar, surfaceCreateInputSurface);
        }
    }

    static {
        Long lValueOf = Long.valueOf(LongCompanionObject.MAX_VALUE);
        f4366E = Range.create(lValueOf, lValueOf);
    }

    public EncoderImpl(Executor executor, InterfaceC1291k interfaceC1291k) throws InvalidConfigException {
        AbstractC1614i.m7168g(executor);
        AbstractC1614i.m7168g(interfaceC1291k);
        MediaCodec mediaCodecM73681a = AbstractC23295a.m73681a(interfaceC1291k);
        this.f4375e = mediaCodecM73681a;
        MediaCodecInfo codecInfo = mediaCodecM73681a.getCodecInfo();
        this.f4378h = AbstractC1101a.m4335f(executor);
        MediaFormat mediaFormatMo5178a = interfaceC1291k.mo5178a();
        this.f4374d = mediaFormatMo5178a;
        Timebase timebaseMo5150c = interfaceC1291k.mo5150c();
        this.f4386p = timebaseMo5150c;
        if (interfaceC1291k instanceof AbstractC1261a) {
            this.f4371a = "AudioEncoder";
            this.f4373c = false;
            this.f4376f = new C1258c();
            this.f4377g = new C1264b(codecInfo, interfaceC1291k.mo5149b());
        } else {
            if (!(interfaceC1291k instanceof AbstractC1278f1)) {
                throw new InvalidConfigException("Unknown encoder config type");
            }
            this.f4371a = "VideoEncoder";
            this.f4373c = true;
            this.f4376f = new C1260e();
            C1293k1 c1293k1 = new C1293k1(codecInfo, interfaceC1291k.mo5149b());
            m5082E(c1293k1, mediaFormatMo5178a);
            this.f4377g = c1293k1;
        }
        AbstractC0967c1.m3806a(this.f4371a, "mInputTimebase = " + timebaseMo5150c);
        AbstractC0967c1.m3806a(this.f4371a, "mMediaFormat = " + mediaFormatMo5178a);
        try {
            m5094S();
            final AtomicReference atomicReference = new AtomicReference();
            this.f4379i = AbstractC15002n.m52423s(CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.video.internal.encoder.s
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return EncoderImpl.m5075v(atomicReference, c1421a);
                }
            }));
            this.f4380j = (CallbackToFutureAdapter.C1421a) AbstractC1614i.m7168g((CallbackToFutureAdapter.C1421a) atomicReference.get());
            m5096U(InternalState.CONFIGURED);
        } catch (MediaCodec.CodecException e11) {
            throw new InvalidConfigException(e11);
        }
    }

    /* renamed from: K */
    public static boolean m5060K(MediaCodec.BufferInfo bufferInfo) {
        return (bufferInfo.flags & 4) != 0;
    }

    /* renamed from: N */
    public static boolean m5061N(MediaCodec.BufferInfo bufferInfo) {
        return (bufferInfo.flags & 1) != 0;
    }

    /* renamed from: i */
    public static /* synthetic */ void m5062i(EncoderImpl encoderImpl) {
        if (encoderImpl.f4393w) {
            AbstractC0967c1.m3817l(encoderImpl.f4371a, "The data didn't reach the expected timestamp before timeout, stop the codec.");
            encoderImpl.f4394x = null;
            encoderImpl.m5097V();
            encoderImpl.f4393w = false;
        }
    }

    /* renamed from: k */
    public static /* synthetic */ void m5064k(EncoderImpl encoderImpl) {
        int iOrdinal = encoderImpl.f4390t.ordinal();
        if (iOrdinal == 1) {
            encoderImpl.m5093R();
        } else if (iOrdinal == 6 || iOrdinal == 8) {
            throw new IllegalStateException("Encoder is released");
        }
    }

    /* renamed from: m */
    public static /* synthetic */ void m5066m(EncoderImpl encoderImpl, long j11) {
        switch (encoderImpl.f4390t) {
            case CONFIGURED:
            case PAUSED:
            case STOPPING:
            case PENDING_START_PAUSED:
            case ERROR:
                return;
            case STARTED:
                AbstractC0967c1.m3806a(encoderImpl.f4371a, "Pause on " + AbstractC22621c.m72027c(j11));
                encoderImpl.f4385o.addLast(Range.create(Long.valueOf(j11), Long.valueOf(LongCompanionObject.MAX_VALUE)));
                encoderImpl.m5096U(InternalState.PAUSED);
                return;
            case PENDING_START:
                encoderImpl.m5096U(InternalState.PENDING_START_PAUSED);
                return;
            case PENDING_RELEASE:
            case RELEASED:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + encoderImpl.f4390t);
        }
    }

    /* renamed from: n */
    public static /* synthetic */ void m5067n(Executor executor, final C1259d c1259d) {
        Objects.requireNonNull(c1259d);
        executor.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.d0
            @Override // java.lang.Runnable
            public final void run() {
                c1259d.m5131k();
            }
        });
    }

    /* renamed from: q */
    public static /* synthetic */ void m5070q(EncoderImpl encoderImpl) {
        encoderImpl.f4368B = true;
        if (encoderImpl.f4367A) {
            encoderImpl.f4375e.stop();
            encoderImpl.m5094S();
        }
    }

    /* renamed from: s */
    public static /* synthetic */ void m5072s(final EncoderImpl encoderImpl, long j11, long j12) {
        switch (encoderImpl.f4390t) {
            case CONFIGURED:
            case STOPPING:
            case ERROR:
                return;
            case STARTED:
            case PAUSED:
                InternalState internalState = encoderImpl.f4390t;
                encoderImpl.m5096U(InternalState.STOPPING);
                Long l11 = (Long) encoderImpl.f4391u.getLower();
                long jLongValue = l11.longValue();
                if (jLongValue == LongCompanionObject.MAX_VALUE) {
                    throw new AssertionError("There should be a \"start\" before \"stop\"");
                }
                if (j11 == -1) {
                    j11 = j12;
                } else if (j11 < jLongValue) {
                    AbstractC0967c1.m3817l(encoderImpl.f4371a, "The expected stop time is less than the start time. Use current time as stop time.");
                    j11 = j12;
                }
                if (j11 < jLongValue) {
                    throw new AssertionError("The start time should be before the stop time.");
                }
                encoderImpl.f4391u = Range.create(l11, Long.valueOf(j11));
                AbstractC0967c1.m3806a(encoderImpl.f4371a, "Stop on " + AbstractC22621c.m72027c(j11));
                if (internalState == InternalState.PAUSED && encoderImpl.f4394x != null) {
                    encoderImpl.m5097V();
                    return;
                } else {
                    encoderImpl.f4393w = true;
                    encoderImpl.f4395y = AbstractC1101a.m4333d().schedule(new Runnable() { // from class: androidx.camera.video.internal.encoder.u
                        @Override // java.lang.Runnable
                        public final void run() {
                            EncoderImpl encoderImpl2 = this.f4522a;
                            encoderImpl2.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.v
                                @Override // java.lang.Runnable
                                public final void run() {
                                    EncoderImpl.m5062i(encoderImpl2);
                                }
                            });
                        }
                    }, 1000L, TimeUnit.MILLISECONDS);
                    return;
                }
            case PENDING_START:
            case PENDING_START_PAUSED:
                encoderImpl.m5096U(InternalState.CONFIGURED);
                return;
            case PENDING_RELEASE:
            case RELEASED:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + encoderImpl.f4390t);
        }
    }

    /* renamed from: t */
    public static /* synthetic */ void m5073t(EncoderImpl encoderImpl, long j11) {
        switch (encoderImpl.f4390t) {
            case CONFIGURED:
                encoderImpl.f4394x = null;
                AbstractC0967c1.m3806a(encoderImpl.f4371a, "Start on " + AbstractC22621c.m72027c(j11));
                try {
                    if (encoderImpl.f4367A) {
                        encoderImpl.m5094S();
                    }
                    encoderImpl.f4391u = Range.create(Long.valueOf(j11), Long.valueOf(LongCompanionObject.MAX_VALUE));
                    encoderImpl.f4375e.start();
                    InterfaceC1282h.a aVar = encoderImpl.f4376f;
                    if (aVar instanceof C1258c) {
                        ((C1258c) aVar).m5120k(true);
                    }
                    encoderImpl.m5096U(InternalState.STARTED);
                    return;
                } catch (MediaCodec.CodecException e11) {
                    encoderImpl.m5086I(e11);
                    return;
                }
            case STARTED:
            case PENDING_START:
            case ERROR:
                return;
            case PAUSED:
                encoderImpl.f4394x = null;
                Range range = (Range) encoderImpl.f4385o.removeLast();
                AbstractC1614i.m7171j(range != null && ((Long) range.getUpper()).longValue() == LongCompanionObject.MAX_VALUE, "There should be a \"pause\" before \"resume\"");
                Long l11 = (Long) range.getLower();
                long jLongValue = l11.longValue();
                encoderImpl.f4385o.addLast(Range.create(l11, Long.valueOf(j11)));
                AbstractC0967c1.m3806a(encoderImpl.f4371a, "Resume on " + AbstractC22621c.m72027c(j11) + "\nPaused duration = " + AbstractC22621c.m72027c(j11 - jLongValue));
                if ((encoderImpl.f4373c || AbstractC22873c.m72509b(AudioEncoderIgnoresInputTimestampQuirk.class) == null) && (!encoderImpl.f4373c || AbstractC22873c.m72509b(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class) == null)) {
                    encoderImpl.m5095T(false);
                    InterfaceC1282h.a aVar2 = encoderImpl.f4376f;
                    if (aVar2 instanceof C1258c) {
                        ((C1258c) aVar2).m5120k(true);
                    }
                }
                if (encoderImpl.f4373c) {
                    encoderImpl.m5093R();
                }
                encoderImpl.m5096U(InternalState.STARTED);
                return;
            case STOPPING:
            case PENDING_START_PAUSED:
                encoderImpl.m5096U(InternalState.PENDING_START);
                return;
            case PENDING_RELEASE:
            case RELEASED:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + encoderImpl.f4390t);
        }
    }

    /* renamed from: v */
    public static /* synthetic */ Object m5075v(AtomicReference atomicReference, CallbackToFutureAdapter.C1421a c1421a) {
        atomicReference.set(c1421a);
        return "mReleasedFuture";
    }

    /* renamed from: w */
    public static /* synthetic */ void m5076w(EncoderImpl encoderImpl, List list, Runnable runnable) {
        if (encoderImpl.f4390t != InternalState.ERROR) {
            if (!list.isEmpty()) {
                AbstractC0967c1.m3806a(encoderImpl.f4371a, "encoded data and input buffers are returned");
            }
            if (!(encoderImpl.f4376f instanceof C1260e) || encoderImpl.f4368B || encoderImpl.m5088L()) {
                encoderImpl.f4375e.stop();
            } else {
                encoderImpl.f4375e.flush();
                encoderImpl.f4367A = true;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        encoderImpl.m5087J();
    }

    /* renamed from: x */
    public static /* synthetic */ void m5077x(EncoderImpl encoderImpl) {
        switch (encoderImpl.f4390t) {
            case CONFIGURED:
            case STARTED:
            case PAUSED:
            case ERROR:
                encoderImpl.m5092Q();
                return;
            case STOPPING:
            case PENDING_START:
            case PENDING_START_PAUSED:
                encoderImpl.m5096U(InternalState.PENDING_RELEASE);
                return;
            case PENDING_RELEASE:
            case RELEASED:
                return;
            default:
                throw new IllegalStateException("Unknown state: " + encoderImpl.f4390t);
        }
    }

    /* renamed from: y */
    public static /* synthetic */ Object m5078y(AtomicReference atomicReference, CallbackToFutureAdapter.C1421a c1421a) {
        atomicReference.set(c1421a);
        return "acquireInputBuffer";
    }

    /* renamed from: C */
    public InterfaceFutureC11769o m5080C() throws MediaCodec.CryptoException {
        switch (this.f4390t) {
            case CONFIGURED:
                return AbstractC15002n.m52418n(new IllegalStateException("Encoder is not started yet."));
            case STARTED:
            case PAUSED:
            case STOPPING:
            case PENDING_START:
            case PENDING_START_PAUSED:
            case PENDING_RELEASE:
                final AtomicReference atomicReference = new AtomicReference();
                InterfaceFutureC11769o interfaceFutureC11769oM5629a = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.video.internal.encoder.a0
                    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                    /* renamed from: a */
                    public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                        return EncoderImpl.m5078y(atomicReference, c1421a);
                    }
                });
                final CallbackToFutureAdapter.C1421a c1421a = (CallbackToFutureAdapter.C1421a) AbstractC1614i.m7168g((CallbackToFutureAdapter.C1421a) atomicReference.get());
                this.f4382l.offer(c1421a);
                c1421a.m5630a(new Runnable() { // from class: androidx.camera.video.internal.encoder.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4432a.f4382l.remove(c1421a);
                    }
                }, this.f4378h);
                m5090O();
                return interfaceFutureC11769oM5629a;
            case ERROR:
                return AbstractC15002n.m52418n(new IllegalStateException("Encoder is in error state."));
            case RELEASED:
                return AbstractC15002n.m52418n(new IllegalStateException("Encoder is released."));
            default:
                throw new IllegalStateException("Unknown state: " + this.f4390t);
        }
    }

    /* renamed from: D */
    public final void m5081D() {
        if (AbstractC22873c.m72509b(SignalEosOutputBufferNotComeQuirk.class) != null) {
            final C1259d c1259d = this.f4396z;
            final Executor executor = this.f4378h;
            Future future = this.f4370D;
            if (future != null) {
                future.cancel(false);
            }
            this.f4370D = AbstractC1101a.m4333d().schedule(new Runnable() { // from class: androidx.camera.video.internal.encoder.z
                @Override // java.lang.Runnable
                public final void run() {
                    EncoderImpl.m5067n(executor, c1259d);
                }
            }, 1000L, TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: E */
    public final void m5082E(InterfaceC1287i1 interfaceC1287i1, MediaFormat mediaFormat) {
        AbstractC1614i.m7170i(this.f4373c);
        if (mediaFormat.containsKey("bitrate")) {
            int integer = mediaFormat.getInteger("bitrate");
            int iIntValue = ((Integer) interfaceC1287i1.mo153g().clamp(Integer.valueOf(integer))).intValue();
            if (integer != iIntValue) {
                mediaFormat.setInteger("bitrate", iIntValue);
                AbstractC0967c1.m3806a(this.f4371a, "updated bitrate from " + integer + " to " + iIntValue);
            }
        }
    }

    /* renamed from: F */
    public long m5083F() {
        return this.f4387q.mo5172b();
    }

    /* renamed from: G */
    public long m5084G(MediaCodec.BufferInfo bufferInfo) {
        long j11 = this.f4392v;
        return j11 > 0 ? bufferInfo.presentationTimeUs - j11 : bufferInfo.presentationTimeUs;
    }

    /* renamed from: H */
    public void m5085H(final int i11, final String str, final Throwable th2) {
        switch (this.f4390t) {
            case CONFIGURED:
                m5091P(i11, str, th2);
                m5094S();
                break;
            case STARTED:
            case PAUSED:
            case STOPPING:
            case PENDING_START:
            case PENDING_START_PAUSED:
            case PENDING_RELEASE:
                m5096U(InternalState.ERROR);
                m5100Y(new Runnable() { // from class: androidx.camera.video.internal.encoder.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4514a.m5091P(i11, str, th2);
                    }
                });
                break;
            case ERROR:
                AbstractC0967c1.m3818m(this.f4371a, "Get more than one error: " + str + "(" + i11 + ")", th2);
                break;
        }
    }

    /* renamed from: I */
    public void m5086I(MediaCodec.CodecException codecException) {
        m5085H(1, codecException.getMessage(), codecException);
    }

    /* renamed from: J */
    public void m5087J() {
        InternalState internalState = this.f4390t;
        if (internalState == InternalState.PENDING_RELEASE) {
            m5092Q();
            return;
        }
        if (!this.f4367A) {
            m5094S();
        }
        m5096U(InternalState.CONFIGURED);
        if (internalState == InternalState.PENDING_START || internalState == InternalState.PENDING_START_PAUSED) {
            start();
            if (internalState == InternalState.PENDING_START_PAUSED) {
                pause();
            }
        }
    }

    /* renamed from: L */
    public final boolean m5088L() {
        return AbstractC22873c.m72509b(StopCodecAfterSurfaceRemovalCrashMediaServerQuirk.class) != null;
    }

    /* renamed from: M */
    public boolean m5089M(long j11) {
        for (Range range : this.f4385o) {
            if (range.contains((Range) Long.valueOf(j11))) {
                return true;
            }
            if (j11 < ((Long) range.getLower()).longValue()) {
                break;
            }
        }
        return false;
    }

    /* renamed from: O */
    public void m5090O() throws MediaCodec.CryptoException {
        while (!this.f4382l.isEmpty() && !this.f4381k.isEmpty()) {
            CallbackToFutureAdapter.C1421a c1421a = (CallbackToFutureAdapter.C1421a) this.f4382l.poll();
            Objects.requireNonNull(c1421a);
            Integer num = (Integer) this.f4381k.poll();
            Objects.requireNonNull(num);
            try {
                final C1263a1 c1263a1 = new C1263a1(this.f4375e, num.intValue());
                if (c1421a.m5632c(c1263a1)) {
                    this.f4383m.add(c1263a1);
                    c1263a1.mo5146d().mo5612b(new Runnable() { // from class: androidx.camera.video.internal.encoder.y
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f4534a.f4383m.remove(c1263a1);
                        }
                    }, this.f4378h);
                } else {
                    c1263a1.m5147f();
                }
            } catch (MediaCodec.CodecException e11) {
                m5086I(e11);
                return;
            }
        }
    }

    /* renamed from: P */
    public void m5091P(final int i11, final String str, final Throwable th2) {
        final InterfaceC1288j interfaceC1288j;
        Executor executor;
        synchronized (this.f4372b) {
            interfaceC1288j = this.f4388r;
            executor = this.f4389s;
        }
        try {
            executor.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.m
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC1288j.mo4905f(new EncodeException(i11, str, th2));
                }
            });
        } catch (RejectedExecutionException e11) {
            AbstractC0967c1.m3809d(this.f4371a, "Unable to post to the supplied executor.", e11);
        }
    }

    /* renamed from: Q */
    public final void m5092Q() {
        if (this.f4367A) {
            this.f4375e.stop();
            this.f4367A = false;
        }
        this.f4375e.release();
        InterfaceC1282h.a aVar = this.f4376f;
        if (aVar instanceof C1260e) {
            ((C1260e) aVar).m5140d();
        }
        m5096U(InternalState.RELEASED);
        this.f4380j.m5632c(null);
    }

    /* renamed from: R */
    public void m5093R() {
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        this.f4375e.setParameters(bundle);
    }

    /* renamed from: S */
    public final void m5094S() {
        this.f4391u = f4366E;
        this.f4392v = 0L;
        this.f4385o.clear();
        this.f4381k.clear();
        Iterator it = this.f4382l.iterator();
        while (it.hasNext()) {
            ((CallbackToFutureAdapter.C1421a) it.next()).m5633d();
        }
        this.f4382l.clear();
        this.f4375e.reset();
        this.f4367A = false;
        this.f4368B = false;
        this.f4369C = false;
        this.f4393w = false;
        Future future = this.f4395y;
        if (future != null) {
            future.cancel(true);
            this.f4395y = null;
        }
        Future future2 = this.f4370D;
        if (future2 != null) {
            future2.cancel(false);
            this.f4370D = null;
        }
        C1259d c1259d = this.f4396z;
        if (c1259d != null) {
            c1259d.m5134n();
        }
        C1259d c1259d2 = new C1259d();
        this.f4396z = c1259d2;
        this.f4375e.setCallback(c1259d2);
        this.f4375e.configure(this.f4374d, (Surface) null, (MediaCrypto) null, 1);
        InterfaceC1282h.a aVar = this.f4376f;
        if (aVar instanceof C1260e) {
            ((C1260e) aVar).m5141e();
        }
    }

    /* renamed from: T */
    public void m5095T(boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putInt("drop-input-frames", z11 ? 1 : 0);
        this.f4375e.setParameters(bundle);
    }

    /* renamed from: U */
    public final void m5096U(InternalState internalState) {
        if (this.f4390t == internalState) {
            return;
        }
        AbstractC0967c1.m3806a(this.f4371a, "Transitioning encoder internal state: " + this.f4390t + " --> " + internalState);
        this.f4390t = internalState;
    }

    /* renamed from: V */
    public void m5097V() {
        AbstractC0967c1.m3806a(this.f4371a, "signalCodecStop");
        InterfaceC1282h.a aVar = this.f4376f;
        if (aVar instanceof C1258c) {
            ((C1258c) aVar).m5120k(false);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f4383m.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC1321y0) it.next()).mo5146d());
            }
            AbstractC15002n.m52427w(arrayList).mo5612b(new Runnable() { // from class: androidx.camera.video.internal.encoder.x
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4531a.m5098W();
                }
            }, this.f4378h);
            return;
        }
        if (aVar instanceof C1260e) {
            try {
                m5081D();
                this.f4375e.signalEndOfInputStream();
                this.f4369C = true;
            } catch (MediaCodec.CodecException e11) {
                m5086I(e11);
            }
        }
    }

    /* renamed from: W */
    public final void m5098W() {
        AbstractC15002n.m52414j(m5080C(), new C1256a(), this.f4378h);
    }

    /* renamed from: X */
    public void m5099X() {
        this.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.p
            @Override // java.lang.Runnable
            public final void run() {
                EncoderImpl.m5070q(this.f4502a);
            }
        });
    }

    /* renamed from: Y */
    public void m5100Y(final Runnable runnable) {
        AbstractC0967c1.m3806a(this.f4371a, "stopMediaCodec");
        final ArrayList arrayList = new ArrayList();
        Iterator it = this.f4384n.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1279g) it.next()).m5180b());
        }
        Iterator it2 = this.f4383m.iterator();
        while (it2.hasNext()) {
            arrayList.add(((InterfaceC1321y0) it2.next()).mo5146d());
        }
        if (!arrayList.isEmpty()) {
            AbstractC0967c1.m3806a(this.f4371a, "Waiting for resources to return. encoded data = " + this.f4384n.size() + ", input buffers = " + this.f4383m.size());
        }
        AbstractC15002n.m52427w(arrayList).mo5612b(new Runnable() { // from class: androidx.camera.video.internal.encoder.w
            @Override // java.lang.Runnable
            public final void run() {
                EncoderImpl.m5076w(this.f4528a, arrayList, runnable);
            }
        }, this.f4378h);
    }

    /* renamed from: Z */
    public void m5101Z(long j11) {
        while (!this.f4385o.isEmpty()) {
            Range range = (Range) this.f4385o.getFirst();
            if (j11 <= ((Long) range.getUpper()).longValue()) {
                return;
            }
            this.f4385o.removeFirst();
            this.f4392v += ((Long) range.getUpper()).longValue() - ((Long) range.getLower()).longValue();
            AbstractC0967c1.m3806a(this.f4371a, "Total paused duration = " + AbstractC22621c.m72027c(this.f4392v));
        }
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1282h
    /* renamed from: a */
    public void mo5102a() {
        this.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.o
            @Override // java.lang.Runnable
            public final void run() {
                EncoderImpl.m5077x(this.f4499a);
            }
        });
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1282h
    /* renamed from: b */
    public InterfaceC1282h.a mo5103b() {
        return this.f4376f;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1282h
    /* renamed from: c */
    public void mo5104c(InterfaceC1288j interfaceC1288j, Executor executor) {
        synchronized (this.f4372b) {
            this.f4388r = interfaceC1288j;
            this.f4389s = executor;
        }
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1282h
    /* renamed from: d */
    public void mo5105d(final long j11) {
        final long jM5083F = m5083F();
        this.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.r
            @Override // java.lang.Runnable
            public final void run() {
                EncoderImpl.m5072s(this.f4507a, j11, jM5083F);
            }
        });
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1282h
    /* renamed from: e */
    public InterfaceC1317w0 mo5106e() {
        return this.f4377g;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1282h
    /* renamed from: f */
    public InterfaceFutureC11769o mo5107f() {
        return this.f4379i;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1282h
    /* renamed from: g */
    public void mo5108g() {
        this.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.c0
            @Override // java.lang.Runnable
            public final void run() {
                EncoderImpl.m5064k(this.f4452a);
            }
        });
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1282h
    /* renamed from: h */
    public int mo5109h() {
        if (this.f4374d.containsKey("bitrate")) {
            return this.f4374d.getInteger("bitrate");
        }
        return 0;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1282h
    public void pause() {
        final long jM5083F = m5083F();
        this.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.n
            @Override // java.lang.Runnable
            public final void run() {
                EncoderImpl.m5066m(this.f4494a, jM5083F);
            }
        });
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1282h
    public void start() {
        final long jM5083F = m5083F();
        this.f4378h.execute(new Runnable() { // from class: androidx.camera.video.internal.encoder.q
            @Override // java.lang.Runnable
            public final void run() {
                EncoderImpl.m5073t(this.f4504a, jM5083F);
            }
        });
    }
}
