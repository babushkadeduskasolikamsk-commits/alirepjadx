package com.google.android.play.core.splitinstall.internal;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.google.android.play.core.splitinstall.internal.a */
/* loaded from: classes5.dex */
public final class C11164a implements InterfaceC11212x {

    /* renamed from: a */
    public final ByteBuffer f34851a;

    public C11164a(ByteBuffer byteBuffer) {
        this.f34851a = byteBuffer.slice();
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11212x
    /* renamed from: a */
    public final void mo40442a(MessageDigest[] messageDigestArr, long j11, int i11) {
        ByteBuffer byteBufferSlice;
        synchronized (this.f34851a) {
            int i12 = (int) j11;
            this.f34851a.position(i12);
            this.f34851a.limit(i12 + i11);
            byteBufferSlice = this.f34851a.slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            byteBufferSlice.position(0);
            messageDigest.update(byteBufferSlice);
        }
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11212x
    public final long zza() {
        return this.f34851a.capacity();
    }
}
