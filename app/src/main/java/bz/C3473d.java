package bz;

import bz.AbstractC3485p;
import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* renamed from: bz.d */
/* loaded from: classes.dex */
public final class C3473d extends AbstractC3485p {

    /* renamed from: a */
    public final String f12117a;

    /* renamed from: b */
    public final byte[] f12118b;

    /* renamed from: c */
    public final Priority f12119c;

    /* renamed from: bz.d$b */
    public static final class b extends AbstractC3485p.a {

        /* renamed from: a */
        public String f12120a;

        /* renamed from: b */
        public byte[] f12121b;

        /* renamed from: c */
        public Priority f12122c;

        @Override // bz.AbstractC3485p.a
        /* renamed from: a */
        public AbstractC3485p mo15409a() {
            String str = "";
            if (this.f12120a == null) {
                str = " backendName";
            }
            if (this.f12122c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new C3473d(this.f12120a, this.f12121b, this.f12122c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // bz.AbstractC3485p.a
        /* renamed from: b */
        public AbstractC3485p.a mo15410b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f12120a = str;
            return this;
        }

        @Override // bz.AbstractC3485p.a
        /* renamed from: c */
        public AbstractC3485p.a mo15411c(byte[] bArr) {
            this.f12121b = bArr;
            return this;
        }

        @Override // bz.AbstractC3485p.a
        /* renamed from: d */
        public AbstractC3485p.a mo15412d(Priority priority) {
            if (priority == null) {
                throw new NullPointerException("Null priority");
            }
            this.f12122c = priority;
            return this;
        }
    }

    @Override // bz.AbstractC3485p
    /* renamed from: b */
    public String mo15406b() {
        return this.f12117a;
    }

    @Override // bz.AbstractC3485p
    /* renamed from: c */
    public byte[] mo15407c() {
        return this.f12118b;
    }

    @Override // bz.AbstractC3485p
    /* renamed from: d */
    public Priority mo15408d() {
        return this.f12119c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3485p) {
            AbstractC3485p abstractC3485p = (AbstractC3485p) obj;
            if (this.f12117a.equals(abstractC3485p.mo15406b())) {
                if (Arrays.equals(this.f12118b, abstractC3485p instanceof C3473d ? ((C3473d) abstractC3485p).f12118b : abstractC3485p.mo15407c()) && this.f12119c.equals(abstractC3485p.mo15408d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f12117a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f12118b)) * 1000003) ^ this.f12119c.hashCode();
    }

    public C3473d(String str, byte[] bArr, Priority priority) {
        this.f12117a = str;
        this.f12118b = bArr;
        this.f12119c = priority;
    }
}
