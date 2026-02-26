package com.google.common.hash;

import com.google.common.base.AbstractC11267o;
import com.google.errorprone.annotations.Immutable;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import java.nio.ByteBuffer;
import javax.annotation.CheckForNull;

@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
final class SipHashFunction extends AbstractC11663b implements Serializable {
    static final InterfaceC11666e SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;

    /* renamed from: c */
    private final int f35599c;

    /* renamed from: d */
    private final int f35600d;

    /* renamed from: k0 */
    private final long f35601k0;

    /* renamed from: k1 */
    private final long f35602k1;

    /* renamed from: com.google.common.hash.SipHashFunction$a */
    public static final class C11659a extends AbstractC11665d {

        /* renamed from: d */
        public final int f35603d;

        /* renamed from: e */
        public final int f35604e;

        /* renamed from: f */
        public long f35605f;

        /* renamed from: g */
        public long f35606g;

        /* renamed from: h */
        public long f35607h;

        /* renamed from: i */
        public long f35608i;

        /* renamed from: j */
        public long f35609j;

        /* renamed from: k */
        public long f35610k;

        public C11659a(int i11, int i12, long j11, long j12) {
            super(8);
            this.f35609j = 0L;
            this.f35610k = 0L;
            this.f35603d = i11;
            this.f35604e = i12;
            this.f35605f = 8317987319222330741L ^ j11;
            this.f35606g = 7237128888997146477L ^ j12;
            this.f35607h = 7816392313619706465L ^ j11;
            this.f35608i = 8387220255154660723L ^ j12;
        }

        @Override // com.google.common.hash.AbstractC11665d
        /* renamed from: l */
        public HashCode mo41582l() {
            long j11 = this.f35610k ^ (this.f35609j << 56);
            this.f35610k = j11;
            m41594r(j11);
            this.f35607h ^= 255;
            m41595s(this.f35604e);
            return HashCode.fromLong(((this.f35605f ^ this.f35606g) ^ this.f35607h) ^ this.f35608i);
        }

        @Override // com.google.common.hash.AbstractC11665d
        /* renamed from: o */
        public void mo41583o(ByteBuffer byteBuffer) {
            this.f35609j += 8;
            m41594r(byteBuffer.getLong());
        }

        @Override // com.google.common.hash.AbstractC11665d
        /* renamed from: p */
        public void mo41584p(ByteBuffer byteBuffer) {
            this.f35609j += byteBuffer.remaining();
            int i11 = 0;
            while (byteBuffer.hasRemaining()) {
                this.f35610k ^= (byteBuffer.get() & 255) << i11;
                i11 += 8;
            }
        }

        /* renamed from: r */
        public final void m41594r(long j11) {
            this.f35608i ^= j11;
            m41595s(this.f35603d);
            this.f35605f = j11 ^ this.f35605f;
        }

        /* renamed from: s */
        public final void m41595s(int i11) {
            for (int i12 = 0; i12 < i11; i12++) {
                long j11 = this.f35605f;
                long j12 = this.f35606g;
                this.f35605f = j11 + j12;
                this.f35607h += this.f35608i;
                this.f35606g = Long.rotateLeft(j12, 13);
                long jRotateLeft = Long.rotateLeft(this.f35608i, 16);
                long j13 = this.f35606g;
                long j14 = this.f35605f;
                this.f35606g = j13 ^ j14;
                this.f35608i = jRotateLeft ^ this.f35607h;
                long jRotateLeft2 = Long.rotateLeft(j14, 32);
                long j15 = this.f35607h;
                long j16 = this.f35606g;
                this.f35607h = j15 + j16;
                this.f35605f = jRotateLeft2 + this.f35608i;
                this.f35606g = Long.rotateLeft(j16, 17);
                long jRotateLeft3 = Long.rotateLeft(this.f35608i, 21);
                long j17 = this.f35606g;
                long j18 = this.f35607h;
                this.f35606g = j17 ^ j18;
                this.f35608i = jRotateLeft3 ^ this.f35605f;
                this.f35607h = Long.rotateLeft(j18, 32);
            }
        }
    }

    public SipHashFunction(int i11, int i12, long j11, long j12) {
        AbstractC11267o.m40605f(i11 > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", i11);
        AbstractC11267o.m40605f(i12 > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i12);
        this.f35599c = i11;
        this.f35600d = i12;
        this.f35601k0 = j11;
        this.f35602k1 = j12;
    }

    public int bits() {
        return 64;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof SipHashFunction) {
            SipHashFunction sipHashFunction = (SipHashFunction) obj;
            if (this.f35599c == sipHashFunction.f35599c && this.f35600d == sipHashFunction.f35600d && this.f35601k0 == sipHashFunction.f35601k0 && this.f35602k1 == sipHashFunction.f35602k1) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (int) ((((SipHashFunction.class.hashCode() ^ this.f35599c) ^ this.f35600d) ^ this.f35601k0) ^ this.f35602k1);
    }

    @Override // com.google.common.hash.InterfaceC11666e
    public InterfaceC11667f newHasher() {
        return new C11659a(this.f35599c, this.f35600d, this.f35601k0, this.f35602k1);
    }

    public String toString() {
        int i11 = this.f35599c;
        int i12 = this.f35600d;
        long j11 = this.f35601k0;
        long j12 = this.f35602k1;
        StringBuilder sb2 = new StringBuilder(81);
        sb2.append("Hashing.sipHash");
        sb2.append(i11);
        sb2.append(i12);
        sb2.append("(");
        sb2.append(j11);
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        sb2.append(j12);
        sb2.append(")");
        return sb2.toString();
    }
}
