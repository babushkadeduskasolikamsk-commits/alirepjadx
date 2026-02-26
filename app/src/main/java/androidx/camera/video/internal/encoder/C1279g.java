package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p254h1.AbstractC15002n;

/* renamed from: androidx.camera.video.internal.encoder.g */
/* loaded from: classes3.dex */
public class C1279g implements InterfaceC1273e {

    /* renamed from: a */
    public final MediaCodec f4463a;

    /* renamed from: b */
    public final MediaCodec.BufferInfo f4464b;

    /* renamed from: c */
    public final int f4465c;

    /* renamed from: d */
    public final ByteBuffer f4466d;

    /* renamed from: e */
    public final InterfaceFutureC11769o f4467e;

    /* renamed from: f */
    public final CallbackToFutureAdapter.C1421a f4468f;

    /* renamed from: g */
    public final AtomicBoolean f4469g = new AtomicBoolean(false);

    public C1279g(MediaCodec mediaCodec, int i11, MediaCodec.BufferInfo bufferInfo) {
        this.f4463a = (MediaCodec) AbstractC1614i.m7168g(mediaCodec);
        this.f4465c = i11;
        this.f4466d = mediaCodec.getOutputBuffer(i11);
        this.f4464b = (MediaCodec.BufferInfo) AbstractC1614i.m7168g(bufferInfo);
        final AtomicReference atomicReference = new AtomicReference();
        this.f4467e = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.video.internal.encoder.f
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C1279g.m5179a(atomicReference, c1421a);
            }
        });
        this.f4468f = (CallbackToFutureAdapter.C1421a) AbstractC1614i.m7168g((CallbackToFutureAdapter.C1421a) atomicReference.get());
    }

    /* renamed from: a */
    public static /* synthetic */ Object m5179a(AtomicReference atomicReference, CallbackToFutureAdapter.C1421a c1421a) {
        atomicReference.set(c1421a);
        return "Data closed";
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1273e
    /* renamed from: A0 */
    public long mo5173A0() {
        return this.f4464b.presentationTimeUs;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1273e
    /* renamed from: W */
    public MediaCodec.BufferInfo mo5174W() {
        return this.f4464b;
    }

    /* renamed from: b */
    public InterfaceFutureC11769o m5180b() {
        return AbstractC15002n.m52423s(this.f4467e);
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1273e
    /* renamed from: b0 */
    public boolean mo5175b0() {
        return (this.f4464b.flags & 1) != 0;
    }

    /* renamed from: c */
    public final void m5181c() {
        if (this.f4469g.get()) {
            throw new IllegalStateException("encoded data is closed.");
        }
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1273e, java.lang.AutoCloseable
    public void close() {
        if (this.f4469g.getAndSet(true)) {
            return;
        }
        try {
            this.f4463a.releaseOutputBuffer(this.f4465c, false);
            this.f4468f.m5632c(null);
        } catch (IllegalStateException e11) {
            this.f4468f.m5635f(e11);
        }
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1273e
    public long size() {
        return this.f4464b.size;
    }

    @Override // androidx.camera.video.internal.encoder.InterfaceC1273e
    /* renamed from: u0 */
    public ByteBuffer mo5176u0() {
        m5181c();
        this.f4466d.position(this.f4464b.offset);
        ByteBuffer byteBuffer = this.f4466d;
        MediaCodec.BufferInfo bufferInfo = this.f4464b;
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        return this.f4466d;
    }
}
