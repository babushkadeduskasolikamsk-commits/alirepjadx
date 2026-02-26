package az;

import az.AbstractC3117k;
import java.util.Arrays;

/* renamed from: az.d */
/* loaded from: classes3.dex */
public final class C3110d extends AbstractC3117k {

    /* renamed from: a */
    public final byte[] f11304a;

    /* renamed from: b */
    public final byte[] f11305b;

    /* renamed from: az.d$b */
    public static final class b extends AbstractC3117k.a {

        /* renamed from: a */
        public byte[] f11306a;

        /* renamed from: b */
        public byte[] f11307b;

        @Override // az.AbstractC3117k.a
        /* renamed from: a */
        public AbstractC3117k mo14499a() {
            return new C3110d(this.f11306a, this.f11307b);
        }

        @Override // az.AbstractC3117k.a
        /* renamed from: b */
        public AbstractC3117k.a mo14500b(byte[] bArr) {
            this.f11306a = bArr;
            return this;
        }

        @Override // az.AbstractC3117k.a
        /* renamed from: c */
        public AbstractC3117k.a mo14501c(byte[] bArr) {
            this.f11307b = bArr;
            return this;
        }
    }

    @Override // az.AbstractC3117k
    /* renamed from: b */
    public byte[] mo14497b() {
        return this.f11304a;
    }

    @Override // az.AbstractC3117k
    /* renamed from: c */
    public byte[] mo14498c() {
        return this.f11305b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3117k) {
            AbstractC3117k abstractC3117k = (AbstractC3117k) obj;
            boolean z11 = abstractC3117k instanceof C3110d;
            if (Arrays.equals(this.f11304a, z11 ? ((C3110d) abstractC3117k).f11304a : abstractC3117k.mo14497b())) {
                if (Arrays.equals(this.f11305b, z11 ? ((C3110d) abstractC3117k).f11305b : abstractC3117k.mo14498c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f11304a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f11305b);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f11304a) + ", encryptedBlob=" + Arrays.toString(this.f11305b) + "}";
    }

    public C3110d(byte[] bArr, byte[] bArr2) {
        this.f11304a = bArr;
        this.f11305b = bArr2;
    }
}
