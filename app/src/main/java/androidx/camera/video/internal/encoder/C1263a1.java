package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p254h1.AbstractC15002n;

/* renamed from: androidx.camera.video.internal.encoder.a1 */
/* loaded from: classes3.dex */
public class C1263a1 implements InterfaceC1321y0 {

    /* renamed from: a */
    public final MediaCodec f4423a;

    /* renamed from: b */
    public final int f4424b;

    /* renamed from: c */
    public final ByteBuffer f4425c;

    /* renamed from: d */
    public final InterfaceFutureC11769o f4426d;

    /* renamed from: e */
    public final CallbackToFutureAdapter.C1421a f4427e;

    /* renamed from: f */
    public final AtomicBoolean f4428f = new AtomicBoolean(false);

    /* renamed from: g */
    public long f4429g = 0;

    /* renamed from: h */
    public boolean f4430h = false;

    public C1263a1(MediaCodec mediaCodec, int i11) {
        this.f4423a = (MediaCodec) AbstractC1614i.m7168g(mediaCodec);
        this.f4424b = AbstractC1614i.m7165d(i11);
        this.f4425c = mediaCodec.getInputBuffer(i11);
        final AtomicReference atomicReference = new AtomicReference();
        this.f4426d = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.video.internal.encoder.z0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C1263a1.m5142e(atomicReference, c1421a);
            }
        });
        this.f4427e = (CallbackToFutureAdapter.C1421a) AbstractC1614i.m7168g((CallbackToFutureAdapter.C1421a) atomicReference.get());
    }

    /* renamed from: e */
    public static /* synthetic */ Object m5142e(AtomicReference atomicReference, CallbackToFutureAdapter.C1421a c1421a) {
        atomicReference.set(c1421a);
        return "Terminate InputBuffer";
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1321y0
    /* renamed from: a */
    public void mo5143a(boolean z11) {
        m5148g();
        this.f4430h = z11;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1321y0
    /* renamed from: b */
    public boolean mo5144b() throws MediaCodec.CryptoException {
        if (this.f4428f.getAndSet(true)) {
            return false;
        }
        try {
            this.f4423a.queueInputBuffer(this.f4424b, this.f4425c.position(), this.f4425c.limit(), this.f4429g, this.f4430h ? 4 : 0);
            this.f4427e.m5632c(null);
            return true;
        } catch (IllegalStateException e11) {
            this.f4427e.m5635f(e11);
            return false;
        }
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1321y0
    /* renamed from: c */
    public void mo5145c(long j11) {
        m5148g();
        AbstractC1614i.m7162a(j11 >= 0);
        this.f4429g = j11;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1321y0
    /* renamed from: d */
    public InterfaceFutureC11769o mo5146d() {
        return AbstractC15002n.m52423s(this.f4426d);
    }

    /* renamed from: f */
    public boolean m5147f() throws MediaCodec.CryptoException {
        if (this.f4428f.getAndSet(true)) {
            return false;
        }
        try {
            this.f4423a.queueInputBuffer(this.f4424b, 0, 0, 0L, 0);
            this.f4427e.m5632c(null);
        } catch (IllegalStateException e11) {
            this.f4427e.m5635f(e11);
        }
        return true;
    }

    /* renamed from: g */
    public final void m5148g() {
        if (this.f4428f.get()) {
            throw new IllegalStateException("The buffer is submitted or canceled.");
        }
    }
}
