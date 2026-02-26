package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.C8884b;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p402lz.InterfaceC19001a;

/* loaded from: classes.dex */
public abstract class SchedulerConfig {

    public enum Flag {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    /* renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$a */
    public static class C8881a {

        /* renamed from: a */
        public InterfaceC19001a f27722a;

        /* renamed from: b */
        public Map f27723b = new HashMap();

        /* renamed from: a */
        public C8881a m33616a(Priority priority, AbstractC8882b abstractC8882b) {
            this.f27723b.put(priority, abstractC8882b);
            return this;
        }

        /* renamed from: b */
        public SchedulerConfig m33617b() {
            if (this.f27722a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f27723b.keySet().size() < Priority.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map map = this.f27723b;
            this.f27723b = new HashMap();
            return SchedulerConfig.m33607d(this.f27722a, map);
        }

        /* renamed from: c */
        public C8881a m33618c(InterfaceC19001a interfaceC19001a) {
            this.f27722a = interfaceC19001a;
            return this;
        }
    }

    /* renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$b */
    public static abstract class AbstractC8882b {

        /* renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$b$a */
        public static abstract class a {
            /* renamed from: a */
            public abstract AbstractC8882b mo33623a();

            /* renamed from: b */
            public abstract a mo33624b(long j11);

            /* renamed from: c */
            public abstract a mo33625c(Set set);

            /* renamed from: d */
            public abstract a mo33626d(long j11);
        }

        /* renamed from: a */
        public static a m33619a() {
            return new C8884b.b().mo33625c(Collections.EMPTY_SET);
        }

        /* renamed from: b */
        public abstract long mo33620b();

        /* renamed from: c */
        public abstract Set mo33621c();

        /* renamed from: d */
        public abstract long mo33622d();
    }

    /* renamed from: b */
    public static C8881a m33606b() {
        return new C8881a();
    }

    /* renamed from: d */
    public static SchedulerConfig m33607d(InterfaceC19001a interfaceC19001a, Map map) {
        return new C8883a(interfaceC19001a, map);
    }

    /* renamed from: f */
    public static SchedulerConfig m33608f(InterfaceC19001a interfaceC19001a) {
        return m33606b().m33616a(Priority.DEFAULT, AbstractC8882b.m33619a().mo33624b(30000L).mo33626d(86400000L).mo33623a()).m33616a(Priority.HIGHEST, AbstractC8882b.m33619a().mo33624b(1000L).mo33626d(86400000L).mo33623a()).m33616a(Priority.VERY_LOW, AbstractC8882b.m33619a().mo33624b(86400000L).mo33626d(86400000L).mo33625c(m33609i(Flag.DEVICE_IDLE)).mo33623a()).m33618c(interfaceC19001a).m33617b();
    }

    /* renamed from: i */
    public static Set m33609i(Object... objArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(objArr)));
    }

    /* renamed from: a */
    public final long m33610a(int i11, long j11) {
        return (long) (Math.pow(3.0d, i11 - 1) * j11 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j11 > 1 ? j11 : 2L) * r7)));
    }

    /* renamed from: c */
    public JobInfo.Builder m33611c(JobInfo.Builder builder, Priority priority, long j11, int i11) {
        builder.setMinimumLatency(m33613g(priority, j11, i11));
        m33615j(builder, ((AbstractC8882b) mo33614h().get(priority)).mo33621c());
        return builder;
    }

    /* renamed from: e */
    public abstract InterfaceC19001a mo33612e();

    /* renamed from: g */
    public long m33613g(Priority priority, long j11, int i11) {
        long jMo60954a = j11 - mo33612e().mo60954a();
        AbstractC8882b abstractC8882b = (AbstractC8882b) mo33614h().get(priority);
        return Math.min(Math.max(m33610a(i11, abstractC8882b.mo33620b()), jMo60954a), abstractC8882b.mo33622d());
    }

    /* renamed from: h */
    public abstract Map mo33614h();

    /* renamed from: j */
    public final void m33615j(JobInfo.Builder builder, Set set) {
        if (set.contains(Flag.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(Flag.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(Flag.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }
}
