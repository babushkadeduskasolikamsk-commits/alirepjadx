package com.google.common.hash;

import com.google.common.base.AbstractC11267o;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.util.zip.Checksum;

@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
final class ChecksumHashFunction extends AbstractC11663b implements Serializable {
    private static final long serialVersionUID = 0;
    private final int bits;
    private final InterfaceC11668g checksumSupplier;
    private final String toString;

    /* renamed from: com.google.common.hash.ChecksumHashFunction$b */
    public final class C11645b extends AbstractC11662a {

        /* renamed from: b */
        public final Checksum f35582b;

        @Override // com.google.common.hash.InterfaceC11667f
        /* renamed from: a */
        public HashCode mo41566a() {
            long value = this.f35582b.getValue();
            return ChecksumHashFunction.this.bits == 32 ? HashCode.fromInt((int) value) : HashCode.fromLong(value);
        }

        @Override // com.google.common.hash.AbstractC11662a
        /* renamed from: m */
        public void mo41567m(byte b11) {
            this.f35582b.update(b11);
        }

        @Override // com.google.common.hash.AbstractC11662a
        /* renamed from: p */
        public void mo41568p(byte[] bArr, int i11, int i12) {
            this.f35582b.update(bArr, i11, i12);
        }

        public C11645b(Checksum checksum) {
            this.f35582b = (Checksum) AbstractC11267o.m40615p(checksum);
        }
    }

    public ChecksumHashFunction(InterfaceC11668g interfaceC11668g, int i11, String str) {
        this.checksumSupplier = (InterfaceC11668g) AbstractC11267o.m40615p(interfaceC11668g);
        AbstractC11267o.m40605f(i11 == 32 || i11 == 64, "bits (%s) must be either 32 or 64", i11);
        this.bits = i11;
        this.toString = (String) AbstractC11267o.m40615p(str);
    }

    public int bits() {
        return this.bits;
    }

    @Override // com.google.common.hash.InterfaceC11666e
    public InterfaceC11667f newHasher() {
        return new C11645b((Checksum) this.checksumSupplier.get());
    }

    public String toString() {
        return this.toString;
    }
}
