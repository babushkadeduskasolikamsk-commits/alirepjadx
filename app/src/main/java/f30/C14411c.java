package f30;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.security.GeneralSecurityException;
import p315j$.util.Objects;

/* renamed from: f30.c */
/* loaded from: classes.dex */
public final class C14411c extends AbstractC14420l {

    /* renamed from: a */
    public final int f42650a;

    /* renamed from: b */
    public final a f42651b;

    /* renamed from: f30.c$a */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: b */
        public static final a f42652b = new a("TINK");

        /* renamed from: c */
        public static final a f42653c = new a("CRUNCHY");

        /* renamed from: d */
        public static final a f42654d = new a("LEGACY");

        /* renamed from: e */
        public static final a f42655e = new a("NO_PREFIX");

        /* renamed from: a */
        public final String f42656a;

        public a(String str) {
            this.f42656a = str;
        }

        public String toString() {
            return this.f42656a;
        }
    }

    public C14411c(int i11, a aVar) {
        this.f42650a = i11;
        this.f42651b = aVar;
    }

    /* renamed from: a */
    public static C14411c m50794a(int i11, a aVar) throws GeneralSecurityException {
        if (i11 >= 10 && 16 >= i11) {
            return new C14411c(i11, aVar);
        }
        throw new GeneralSecurityException("Invalid tag size for AesCmacParameters: " + i11);
    }

    /* renamed from: b */
    public int m50795b() {
        return this.f42650a;
    }

    /* renamed from: c */
    public int m50796c() {
        a aVar = this.f42651b;
        if (aVar == a.f42655e) {
            return m50795b();
        }
        if (aVar != a.f42652b && aVar != a.f42653c && aVar != a.f42654d) {
            throw new IllegalStateException("Unknown variant");
        }
        int iM50795b = m50795b();
        return iM50795b + 5;
    }

    /* renamed from: d */
    public a m50797d() {
        return this.f42651b;
    }

    /* renamed from: e */
    public boolean m50798e() {
        return this.f42651b != a.f42655e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C14411c)) {
            return false;
        }
        C14411c c14411c = (C14411c) obj;
        return c14411c.m50796c() == m50796c() && c14411c.m50797d() == m50797d();
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f42650a), this.f42651b);
    }

    public String toString() {
        return "AES-CMAC Parameters (variant: " + this.f42651b + AVFSCacheConstants.COMMA_SEP + this.f42650a + "-byte tags)";
    }
}
