package cz;

import cz.AbstractC13859e;
import java.util.Arrays;

/* renamed from: cz.a */
/* loaded from: classes.dex */
public final class C13855a extends AbstractC13859e {

    /* renamed from: a */
    public final Iterable f41193a;

    /* renamed from: b */
    public final byte[] f41194b;

    /* renamed from: cz.a$b */
    public static final class b extends AbstractC13859e.a {

        /* renamed from: a */
        public Iterable f41195a;

        /* renamed from: b */
        public byte[] f41196b;

        @Override // cz.AbstractC13859e.a
        /* renamed from: a */
        public AbstractC13859e mo49152a() {
            String str = "";
            if (this.f41195a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new C13855a(this.f41195a, this.f41196b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // cz.AbstractC13859e.a
        /* renamed from: b */
        public AbstractC13859e.a mo49153b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f41195a = iterable;
            return this;
        }

        @Override // cz.AbstractC13859e.a
        /* renamed from: c */
        public AbstractC13859e.a mo49154c(byte[] bArr) {
            this.f41196b = bArr;
            return this;
        }
    }

    @Override // cz.AbstractC13859e
    /* renamed from: b */
    public Iterable mo49150b() {
        return this.f41193a;
    }

    @Override // cz.AbstractC13859e
    /* renamed from: c */
    public byte[] mo49151c() {
        return this.f41194b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC13859e) {
            AbstractC13859e abstractC13859e = (AbstractC13859e) obj;
            if (this.f41193a.equals(abstractC13859e.mo49150b())) {
                if (Arrays.equals(this.f41194b, abstractC13859e instanceof C13855a ? ((C13855a) abstractC13859e).f41194b : abstractC13859e.mo49151c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f41193a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f41194b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f41193a + ", extras=" + Arrays.toString(this.f41194b) + "}";
    }

    public C13855a(Iterable iterable, byte[] bArr) {
        this.f41193a = iterable;
        this.f41194b = bArr;
    }
}
