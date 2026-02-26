package com.google.android.play.core.splitinstall.internal;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* renamed from: com.google.android.play.core.splitinstall.internal.p0 */
/* loaded from: classes5.dex */
public final class C11197p0 implements InterfaceC11212x {

    /* renamed from: a */
    public final FileChannel f34889a;

    /* renamed from: b */
    public final long f34890b;

    /* renamed from: c */
    public final long f34891c;

    public C11197p0(FileChannel fileChannel, long j11, long j12) {
        this.f34889a = fileChannel;
        this.f34890b = j11;
        this.f34891c = j12;
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11212x
    /* renamed from: a */
    public final void mo40442a(MessageDigest[] messageDigestArr, long j11, int i11) throws IOException {
        MappedByteBuffer map = this.f34889a.map(FileChannel.MapMode.READ_ONLY, this.f34890b + j11, i11);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11212x
    public final long zza() {
        return this.f34891c;
    }
}
