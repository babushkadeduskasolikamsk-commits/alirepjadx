package com.google.common.hash;

import com.google.common.base.AbstractC11267o;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
final class MessageDigestHashFunction extends AbstractC11663b implements Serializable {
    private final int bytes;
    private final MessageDigest prototype;
    private final boolean supportsClone;
    private final String toString;

    public static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final String algorithmName;
        private final int bytes;
        private final String toString;

        private Object readResolve() {
            return new MessageDigestHashFunction(this.algorithmName, this.bytes, this.toString);
        }

        private SerializedForm(String str, int i11, String str2) {
            this.algorithmName = str;
            this.bytes = i11;
            this.toString = str2;
        }
    }

    /* renamed from: com.google.common.hash.MessageDigestHashFunction$b */
    public static final class C11656b extends AbstractC11662a {

        /* renamed from: b */
        public final MessageDigest f35586b;

        /* renamed from: c */
        public final int f35587c;

        /* renamed from: d */
        public boolean f35588d;

        @Override // com.google.common.hash.InterfaceC11667f
        /* renamed from: a */
        public HashCode mo41566a() {
            m41578q();
            this.f35588d = true;
            return this.f35587c == this.f35586b.getDigestLength() ? HashCode.fromBytesNoCopy(this.f35586b.digest()) : HashCode.fromBytesNoCopy(Arrays.copyOf(this.f35586b.digest(), this.f35587c));
        }

        @Override // com.google.common.hash.AbstractC11662a
        /* renamed from: m */
        public void mo41567m(byte b11) {
            m41578q();
            this.f35586b.update(b11);
        }

        @Override // com.google.common.hash.AbstractC11662a
        /* renamed from: n */
        public void mo41577n(ByteBuffer byteBuffer) {
            m41578q();
            this.f35586b.update(byteBuffer);
        }

        @Override // com.google.common.hash.AbstractC11662a
        /* renamed from: p */
        public void mo41568p(byte[] bArr, int i11, int i12) {
            m41578q();
            this.f35586b.update(bArr, i11, i12);
        }

        /* renamed from: q */
        public final void m41578q() {
            AbstractC11267o.m40621v(!this.f35588d, "Cannot re-use a Hasher after calling hash() on it");
        }

        public C11656b(MessageDigest messageDigest, int i11) {
            this.f35586b = messageDigest;
            this.f35587c = i11;
        }
    }

    public MessageDigestHashFunction(String str, String str2) {
        MessageDigest messageDigest = getMessageDigest(str);
        this.prototype = messageDigest;
        this.bytes = messageDigest.getDigestLength();
        this.toString = (String) AbstractC11267o.m40615p(str2);
        this.supportsClone = supportsClone(messageDigest);
    }

    private static MessageDigest getMessageDigest(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e11) {
            throw new AssertionError(e11);
        }
    }

    private static boolean supportsClone(MessageDigest messageDigest) throws CloneNotSupportedException {
        try {
            messageDigest.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    public int bits() {
        return this.bytes * 8;
    }

    @Override // com.google.common.hash.InterfaceC11666e
    public InterfaceC11667f newHasher() {
        if (this.supportsClone) {
            try {
                return new C11656b((MessageDigest) this.prototype.clone(), this.bytes);
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new C11656b(getMessageDigest(this.prototype.getAlgorithm()), this.bytes);
    }

    public String toString() {
        return this.toString;
    }

    public Object writeReplace() {
        return new SerializedForm(this.prototype.getAlgorithm(), this.bytes, this.toString);
    }

    public MessageDigestHashFunction(String str, int i11, String str2) {
        this.toString = (String) AbstractC11267o.m40615p(str2);
        MessageDigest messageDigest = getMessageDigest(str);
        this.prototype = messageDigest;
        int digestLength = messageDigest.getDigestLength();
        AbstractC11267o.m40606g(i11 >= 4 && i11 <= digestLength, "bytes (%s) must be >= 4 and < %s", i11, digestLength);
        this.bytes = i11;
        this.supportsClone = supportsClone(messageDigest);
    }
}
