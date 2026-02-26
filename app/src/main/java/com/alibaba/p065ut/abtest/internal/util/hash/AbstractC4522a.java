package com.alibaba.p065ut.abtest.internal.util.hash;

import java.nio.ByteBuffer;
import p551rc.AbstractC20730f;

/* renamed from: com.alibaba.ut.abtest.internal.util.hash.a */
/* loaded from: classes4.dex */
public abstract class AbstractC4522a implements InterfaceC4524c {
    public HashCode hashBytes(byte[] bArr) {
        return hashBytes(bArr, 0, bArr.length);
    }

    public abstract HashCode hashBytes(byte[] bArr, int i11, int i12);

    public <T> HashCode hashObject(T t11, Funnel<? super T> funnel) {
        return newHasher().mo18947d(t11, funnel).mo18942a();
    }

    public InterfaceC4525d newHasher(int i11) {
        AbstractC20730f.m66373e(i11 >= 0, "expectedInputSize must be >= 0 but was %s", Integer.valueOf(i11));
        return newHasher();
    }

    public HashCode hashBytes(ByteBuffer byteBuffer) {
        return newHasher(byteBuffer.remaining()).mo18944c(byteBuffer).mo18942a();
    }
}
