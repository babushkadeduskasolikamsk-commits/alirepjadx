package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.jg */
/* loaded from: classes6.dex */
public final class C16359jg implements RemoteConfigMetaInfo {

    /* renamed from: a */
    public final long f47995a;

    /* renamed from: b */
    public final long f47996b;

    public C16359jg(long j11, long j12) {
        this.f47995a = j11;
        this.f47996b = j12;
    }

    @NotNull
    /* renamed from: a */
    public final C16359jg m55024a(long j11, long j12) {
        return new C16359jg(j11, j12);
    }

    /* renamed from: b */
    public final long m55025b() {
        return this.f47996b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16359jg)) {
            return false;
        }
        C16359jg c16359jg = (C16359jg) obj;
        return this.f47995a == c16359jg.f47995a && this.f47996b == c16359jg.f47996b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo
    public final long getFirstSendTime() {
        return this.f47995a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo
    public final long getLastUpdateTime() {
        return this.f47996b;
    }

    public final int hashCode() {
        long j11 = this.f47995a;
        int i11 = ((int) (j11 ^ (j11 >>> 32))) * 31;
        long j12 = this.f47996b;
        return i11 + ((int) (j12 ^ (j12 >>> 32)));
    }

    @NotNull
    public final String toString() {
        return "RemoteConfigMetaInfoModel(firstSendTime=" + this.f47995a + ", lastUpdateTime=" + this.f47996b + ')';
    }

    /* renamed from: a */
    public final long m55023a() {
        return this.f47995a;
    }

    /* renamed from: a */
    public static C16359jg m55022a(C16359jg c16359jg, long j11, long j12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = c16359jg.f47995a;
        }
        if ((i11 & 2) != 0) {
            j12 = c16359jg.f47996b;
        }
        c16359jg.getClass();
        return new C16359jg(j11, j12);
    }
}
