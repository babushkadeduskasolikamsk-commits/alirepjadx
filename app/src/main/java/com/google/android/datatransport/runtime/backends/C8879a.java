package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.backends.BackendResponse;

/* renamed from: com.google.android.datatransport.runtime.backends.a */
/* loaded from: classes.dex */
public final class C8879a extends BackendResponse {

    /* renamed from: a */
    public final BackendResponse.Status f27715a;

    /* renamed from: b */
    public final long f27716b;

    public C8879a(BackendResponse.Status status, long j11) {
        if (status == null) {
            throw new NullPointerException("Null status");
        }
        this.f27715a = status;
        this.f27716b = j11;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    /* renamed from: b */
    public long mo33596b() {
        return this.f27716b;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    /* renamed from: c */
    public BackendResponse.Status mo33597c() {
        return this.f27715a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BackendResponse) {
            BackendResponse backendResponse = (BackendResponse) obj;
            if (this.f27715a.equals(backendResponse.mo33597c()) && this.f27716b == backendResponse.mo33596b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f27715a.hashCode() ^ 1000003) * 1000003;
        long j11 = this.f27716b;
        return iHashCode ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f27715a + ", nextRequestWaitMillis=" + this.f27716b + "}";
    }
}
