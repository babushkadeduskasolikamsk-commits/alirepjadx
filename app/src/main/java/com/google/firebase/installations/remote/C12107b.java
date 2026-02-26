package com.google.firebase.installations.remote;

import com.google.firebase.installations.remote.TokenResult;

/* renamed from: com.google.firebase.installations.remote.b */
/* loaded from: classes.dex */
public final class C12107b extends TokenResult {

    /* renamed from: a */
    public final String f36517a;

    /* renamed from: b */
    public final long f36518b;

    /* renamed from: c */
    public final TokenResult.ResponseCode f36519c;

    /* renamed from: com.google.firebase.installations.remote.b$b */
    public static final class b extends TokenResult.AbstractC12105a {

        /* renamed from: a */
        public String f36520a;

        /* renamed from: b */
        public Long f36521b;

        /* renamed from: c */
        public TokenResult.ResponseCode f36522c;

        @Override // com.google.firebase.installations.remote.TokenResult.AbstractC12105a
        /* renamed from: a */
        public TokenResult mo43598a() {
            String str = "";
            if (this.f36521b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new C12107b(this.f36520a, this.f36521b.longValue(), this.f36522c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.remote.TokenResult.AbstractC12105a
        /* renamed from: b */
        public TokenResult.AbstractC12105a mo43599b(TokenResult.ResponseCode responseCode) {
            this.f36522c = responseCode;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.AbstractC12105a
        /* renamed from: c */
        public TokenResult.AbstractC12105a mo43600c(String str) {
            this.f36520a = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.AbstractC12105a
        /* renamed from: d */
        public TokenResult.AbstractC12105a mo43601d(long j11) {
            this.f36521b = Long.valueOf(j11);
            return this;
        }
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    /* renamed from: b */
    public TokenResult.ResponseCode mo43595b() {
        return this.f36519c;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    /* renamed from: c */
    public String mo43596c() {
        return this.f36517a;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    /* renamed from: d */
    public long mo43597d() {
        return this.f36518b;
    }

    public boolean equals(Object obj) {
        TokenResult.ResponseCode responseCode;
        if (obj == this) {
            return true;
        }
        if (obj instanceof TokenResult) {
            TokenResult tokenResult = (TokenResult) obj;
            String str = this.f36517a;
            if (str != null ? str.equals(tokenResult.mo43596c()) : tokenResult.mo43596c() == null) {
                if (this.f36518b == tokenResult.mo43597d() && ((responseCode = this.f36519c) != null ? responseCode.equals(tokenResult.mo43595b()) : tokenResult.mo43595b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f36517a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j11 = this.f36518b;
        int i11 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        TokenResult.ResponseCode responseCode = this.f36519c;
        return i11 ^ (responseCode != null ? responseCode.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f36517a + ", tokenExpirationTimestamp=" + this.f36518b + ", responseCode=" + this.f36519c + "}";
    }

    public C12107b(String str, long j11, TokenResult.ResponseCode responseCode) {
        this.f36517a = str;
        this.f36518b = j11;
        this.f36519c = responseCode;
    }
}
