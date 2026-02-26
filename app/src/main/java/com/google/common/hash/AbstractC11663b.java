package com.google.common.hash;

import com.google.common.base.AbstractC11267o;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.google.common.hash.b */
/* loaded from: classes5.dex */
public abstract class AbstractC11663b implements InterfaceC11666e {
    public HashCode hashBytes(byte[] bArr) {
        return hashBytes(bArr, 0, bArr.length);
    }

    public HashCode hashInt(int i11) {
        return newHasher(4).mo41587d(i11).mo41566a();
    }

    public HashCode hashLong(long j11) {
        return newHasher(8).mo41589f(j11).mo41566a();
    }

    @Override // com.google.common.hash.InterfaceC11666e
    public <T> HashCode hashObject(@ParametricNullness T t11, Funnel<? super T> funnel) {
        return newHasher().mo41603h(t11, funnel).mo41566a();
    }

    public HashCode hashString(CharSequence charSequence, Charset charset) {
        return newHasher().mo41588e(charSequence, charset).mo41566a();
    }

    public HashCode hashUnencodedChars(CharSequence charSequence) {
        return newHasher(charSequence.length() * 2).mo41602b(charSequence).mo41566a();
    }

    public InterfaceC11667f newHasher(int i11) {
        AbstractC11267o.m40605f(i11 >= 0, "expectedInputSize must be >= 0 but was %s", i11);
        return newHasher();
    }

    public HashCode hashBytes(byte[] bArr, int i11, int i12) {
        AbstractC11267o.m40619t(i11, i11 + i12, bArr.length);
        return newHasher(i12).mo41590i(bArr, i11, i12).mo41566a();
    }

    public HashCode hashBytes(ByteBuffer byteBuffer) {
        return newHasher(byteBuffer.remaining()).mo41586c(byteBuffer).mo41566a();
    }
}
