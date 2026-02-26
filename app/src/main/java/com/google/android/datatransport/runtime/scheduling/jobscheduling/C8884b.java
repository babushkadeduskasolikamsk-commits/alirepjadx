package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.util.Set;

/* renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.b */
/* loaded from: classes.dex */
public final class C8884b extends SchedulerConfig.AbstractC8882b {

    /* renamed from: a */
    public final long f27726a;

    /* renamed from: b */
    public final long f27727b;

    /* renamed from: c */
    public final Set f27728c;

    /* renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.b$b */
    public static final class b extends SchedulerConfig.AbstractC8882b.a {

        /* renamed from: a */
        public Long f27729a;

        /* renamed from: b */
        public Long f27730b;

        /* renamed from: c */
        public Set f27731c;

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.AbstractC8882b.a
        /* renamed from: a */
        public SchedulerConfig.AbstractC8882b mo33623a() {
            String str = "";
            if (this.f27729a == null) {
                str = " delta";
            }
            if (this.f27730b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f27731c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new C8884b(this.f27729a.longValue(), this.f27730b.longValue(), this.f27731c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.AbstractC8882b.a
        /* renamed from: b */
        public SchedulerConfig.AbstractC8882b.a mo33624b(long j11) {
            this.f27729a = Long.valueOf(j11);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.AbstractC8882b.a
        /* renamed from: c */
        public SchedulerConfig.AbstractC8882b.a mo33625c(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f27731c = set;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.AbstractC8882b.a
        /* renamed from: d */
        public SchedulerConfig.AbstractC8882b.a mo33626d(long j11) {
            this.f27730b = Long.valueOf(j11);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.AbstractC8882b
    /* renamed from: b */
    public long mo33620b() {
        return this.f27726a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.AbstractC8882b
    /* renamed from: c */
    public Set mo33621c() {
        return this.f27728c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.AbstractC8882b
    /* renamed from: d */
    public long mo33622d() {
        return this.f27727b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SchedulerConfig.AbstractC8882b) {
            SchedulerConfig.AbstractC8882b abstractC8882b = (SchedulerConfig.AbstractC8882b) obj;
            if (this.f27726a == abstractC8882b.mo33620b() && this.f27727b == abstractC8882b.mo33622d() && this.f27728c.equals(abstractC8882b.mo33621c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j11 = this.f27726a;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003;
        long j12 = this.f27727b;
        return this.f27728c.hashCode() ^ ((i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f27726a + ", maxAllowedDelay=" + this.f27727b + ", flags=" + this.f27728c + "}";
    }

    public C8884b(long j11, long j12, Set set) {
        this.f27726a = j11;
        this.f27727b = j12;
        this.f27728c = set;
    }
}
