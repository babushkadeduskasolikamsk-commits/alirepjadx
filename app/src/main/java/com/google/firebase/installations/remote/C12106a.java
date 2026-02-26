package com.google.firebase.installations.remote;

import com.google.firebase.installations.remote.InstallationResponse;

/* renamed from: com.google.firebase.installations.remote.a */
/* loaded from: classes.dex */
public final class C12106a extends InstallationResponse {

    /* renamed from: a */
    public final String f36507a;

    /* renamed from: b */
    public final String f36508b;

    /* renamed from: c */
    public final String f36509c;

    /* renamed from: d */
    public final TokenResult f36510d;

    /* renamed from: e */
    public final InstallationResponse.ResponseCode f36511e;

    /* renamed from: com.google.firebase.installations.remote.a$b */
    public static final class b extends InstallationResponse.AbstractC12104a {

        /* renamed from: a */
        public String f36512a;

        /* renamed from: b */
        public String f36513b;

        /* renamed from: c */
        public String f36514c;

        /* renamed from: d */
        public TokenResult f36515d;

        /* renamed from: e */
        public InstallationResponse.ResponseCode f36516e;

        @Override // com.google.firebase.installations.remote.InstallationResponse.AbstractC12104a
        /* renamed from: a */
        public InstallationResponse mo43588a() {
            return new C12106a(this.f36512a, this.f36513b, this.f36514c, this.f36515d, this.f36516e);
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.AbstractC12104a
        /* renamed from: b */
        public InstallationResponse.AbstractC12104a mo43589b(TokenResult tokenResult) {
            this.f36515d = tokenResult;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.AbstractC12104a
        /* renamed from: c */
        public InstallationResponse.AbstractC12104a mo43590c(String str) {
            this.f36513b = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.AbstractC12104a
        /* renamed from: d */
        public InstallationResponse.AbstractC12104a mo43591d(String str) {
            this.f36514c = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.AbstractC12104a
        /* renamed from: e */
        public InstallationResponse.AbstractC12104a mo43592e(InstallationResponse.ResponseCode responseCode) {
            this.f36516e = responseCode;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.AbstractC12104a
        /* renamed from: f */
        public InstallationResponse.AbstractC12104a mo43593f(String str) {
            this.f36512a = str;
            return this;
        }
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    /* renamed from: b */
    public TokenResult mo43583b() {
        return this.f36510d;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    /* renamed from: c */
    public String mo43584c() {
        return this.f36508b;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    /* renamed from: d */
    public String mo43585d() {
        return this.f36509c;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    /* renamed from: e */
    public InstallationResponse.ResponseCode mo43586e() {
        return this.f36511e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InstallationResponse) {
            InstallationResponse installationResponse = (InstallationResponse) obj;
            String str = this.f36507a;
            if (str != null ? str.equals(installationResponse.mo43587f()) : installationResponse.mo43587f() == null) {
                String str2 = this.f36508b;
                if (str2 != null ? str2.equals(installationResponse.mo43584c()) : installationResponse.mo43584c() == null) {
                    String str3 = this.f36509c;
                    if (str3 != null ? str3.equals(installationResponse.mo43585d()) : installationResponse.mo43585d() == null) {
                        TokenResult tokenResult = this.f36510d;
                        if (tokenResult != null ? tokenResult.equals(installationResponse.mo43583b()) : installationResponse.mo43583b() == null) {
                            InstallationResponse.ResponseCode responseCode = this.f36511e;
                            if (responseCode != null ? responseCode.equals(installationResponse.mo43586e()) : installationResponse.mo43586e() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    /* renamed from: f */
    public String mo43587f() {
        return this.f36507a;
    }

    public int hashCode() {
        String str = this.f36507a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f36508b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f36509c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        TokenResult tokenResult = this.f36510d;
        int iHashCode4 = (iHashCode3 ^ (tokenResult == null ? 0 : tokenResult.hashCode())) * 1000003;
        InstallationResponse.ResponseCode responseCode = this.f36511e;
        return iHashCode4 ^ (responseCode != null ? responseCode.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f36507a + ", fid=" + this.f36508b + ", refreshToken=" + this.f36509c + ", authToken=" + this.f36510d + ", responseCode=" + this.f36511e + "}";
    }

    public C12106a(String str, String str2, String str3, TokenResult tokenResult, InstallationResponse.ResponseCode responseCode) {
        this.f36507a = str;
        this.f36508b = str2;
        this.f36509c = str3;
        this.f36510d = tokenResult;
        this.f36511e = responseCode;
    }
}
