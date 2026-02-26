package com.google.firebase.installations.local;

import com.google.firebase.installations.local.AbstractC12103b;
import com.google.firebase.installations.local.PersistedInstallation;

/* renamed from: com.google.firebase.installations.local.a */
/* loaded from: classes.dex */
public final class C12102a extends AbstractC12103b {

    /* renamed from: b */
    public final String f36490b;

    /* renamed from: c */
    public final PersistedInstallation.RegistrationStatus f36491c;

    /* renamed from: d */
    public final String f36492d;

    /* renamed from: e */
    public final String f36493e;

    /* renamed from: f */
    public final long f36494f;

    /* renamed from: g */
    public final long f36495g;

    /* renamed from: h */
    public final String f36496h;

    /* renamed from: com.google.firebase.installations.local.a$b */
    public static final class b extends AbstractC12103b.a {

        /* renamed from: a */
        public String f36497a;

        /* renamed from: b */
        public PersistedInstallation.RegistrationStatus f36498b;

        /* renamed from: c */
        public String f36499c;

        /* renamed from: d */
        public String f36500d;

        /* renamed from: e */
        public Long f36501e;

        /* renamed from: f */
        public Long f36502f;

        /* renamed from: g */
        public String f36503g;

        @Override // com.google.firebase.installations.local.AbstractC12103b.a
        /* renamed from: a */
        public AbstractC12103b mo43562a() {
            String str = "";
            if (this.f36498b == null) {
                str = " registrationStatus";
            }
            if (this.f36501e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f36502f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new C12102a(this.f36497a, this.f36498b, this.f36499c, this.f36500d, this.f36501e.longValue(), this.f36502f.longValue(), this.f36503g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.local.AbstractC12103b.a
        /* renamed from: b */
        public AbstractC12103b.a mo43563b(String str) {
            this.f36499c = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.AbstractC12103b.a
        /* renamed from: c */
        public AbstractC12103b.a mo43564c(long j11) {
            this.f36501e = Long.valueOf(j11);
            return this;
        }

        @Override // com.google.firebase.installations.local.AbstractC12103b.a
        /* renamed from: d */
        public AbstractC12103b.a mo43565d(String str) {
            this.f36497a = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.AbstractC12103b.a
        /* renamed from: e */
        public AbstractC12103b.a mo43566e(String str) {
            this.f36503g = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.AbstractC12103b.a
        /* renamed from: f */
        public AbstractC12103b.a mo43567f(String str) {
            this.f36500d = str;
            return this;
        }

        @Override // com.google.firebase.installations.local.AbstractC12103b.a
        /* renamed from: g */
        public AbstractC12103b.a mo43568g(PersistedInstallation.RegistrationStatus registrationStatus) {
            if (registrationStatus == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f36498b = registrationStatus;
            return this;
        }

        @Override // com.google.firebase.installations.local.AbstractC12103b.a
        /* renamed from: h */
        public AbstractC12103b.a mo43569h(long j11) {
            this.f36502f = Long.valueOf(j11);
            return this;
        }

        public b() {
        }

        public b(AbstractC12103b abstractC12103b) {
            this.f36497a = abstractC12103b.mo43556d();
            this.f36498b = abstractC12103b.mo43559g();
            this.f36499c = abstractC12103b.mo43554b();
            this.f36500d = abstractC12103b.mo43558f();
            this.f36501e = Long.valueOf(abstractC12103b.mo43555c());
            this.f36502f = Long.valueOf(abstractC12103b.mo43560h());
            this.f36503g = abstractC12103b.mo43557e();
        }
    }

    @Override // com.google.firebase.installations.local.AbstractC12103b
    /* renamed from: b */
    public String mo43554b() {
        return this.f36492d;
    }

    @Override // com.google.firebase.installations.local.AbstractC12103b
    /* renamed from: c */
    public long mo43555c() {
        return this.f36494f;
    }

    @Override // com.google.firebase.installations.local.AbstractC12103b
    /* renamed from: d */
    public String mo43556d() {
        return this.f36490b;
    }

    @Override // com.google.firebase.installations.local.AbstractC12103b
    /* renamed from: e */
    public String mo43557e() {
        return this.f36496h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC12103b) {
            AbstractC12103b abstractC12103b = (AbstractC12103b) obj;
            String str4 = this.f36490b;
            if (str4 != null ? str4.equals(abstractC12103b.mo43556d()) : abstractC12103b.mo43556d() == null) {
                if (this.f36491c.equals(abstractC12103b.mo43559g()) && ((str = this.f36492d) != null ? str.equals(abstractC12103b.mo43554b()) : abstractC12103b.mo43554b() == null) && ((str2 = this.f36493e) != null ? str2.equals(abstractC12103b.mo43558f()) : abstractC12103b.mo43558f() == null) && this.f36494f == abstractC12103b.mo43555c() && this.f36495g == abstractC12103b.mo43560h() && ((str3 = this.f36496h) != null ? str3.equals(abstractC12103b.mo43557e()) : abstractC12103b.mo43557e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.installations.local.AbstractC12103b
    /* renamed from: f */
    public String mo43558f() {
        return this.f36493e;
    }

    @Override // com.google.firebase.installations.local.AbstractC12103b
    /* renamed from: g */
    public PersistedInstallation.RegistrationStatus mo43559g() {
        return this.f36491c;
    }

    @Override // com.google.firebase.installations.local.AbstractC12103b
    /* renamed from: h */
    public long mo43560h() {
        return this.f36495g;
    }

    public int hashCode() {
        String str = this.f36490b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f36491c.hashCode()) * 1000003;
        String str2 = this.f36492d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f36493e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j11 = this.f36494f;
        int i11 = (iHashCode3 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f36495g;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        String str4 = this.f36496h;
        return i12 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.google.firebase.installations.local.AbstractC12103b
    /* renamed from: n */
    public AbstractC12103b.a mo43561n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f36490b + ", registrationStatus=" + this.f36491c + ", authToken=" + this.f36492d + ", refreshToken=" + this.f36493e + ", expiresInSecs=" + this.f36494f + ", tokenCreationEpochInSecs=" + this.f36495g + ", fisError=" + this.f36496h + "}";
    }

    public C12102a(String str, PersistedInstallation.RegistrationStatus registrationStatus, String str2, String str3, long j11, long j12, String str4) {
        this.f36490b = str;
        this.f36491c = registrationStatus;
        this.f36492d = str2;
        this.f36493e = str3;
        this.f36494f = j11;
        this.f36495g = j12;
        this.f36496h = str4;
    }
}
