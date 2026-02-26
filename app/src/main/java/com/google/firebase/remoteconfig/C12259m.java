package com.google.firebase.remoteconfig;

import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;

/* renamed from: com.google.firebase.remoteconfig.m */
/* loaded from: classes5.dex */
public class C12259m {

    /* renamed from: a */
    public final long f36856a;

    /* renamed from: b */
    public final long f36857b;

    /* renamed from: com.google.firebase.remoteconfig.m$b */
    public static class b {

        /* renamed from: a */
        public long f36858a = 60;

        /* renamed from: b */
        public long f36859b = ConfigFetchHandler.f36750j;

        /* renamed from: c */
        public C12259m m44305c() {
            return new C12259m(this);
        }

        /* renamed from: d */
        public b m44306d(long j11) {
            if (j11 < 0) {
                throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j11)));
            }
            this.f36858a = j11;
            return this;
        }

        /* renamed from: e */
        public b m44307e(long j11) {
            if (j11 >= 0) {
                this.f36859b = j11;
                return this;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j11 + " is an invalid argument");
        }
    }

    public C12259m(b bVar) {
        this.f36856a = bVar.f36858a;
        this.f36857b = bVar.f36859b;
    }
}
