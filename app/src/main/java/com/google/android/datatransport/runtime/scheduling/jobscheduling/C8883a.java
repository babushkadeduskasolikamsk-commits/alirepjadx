package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Map;
import p402lz.InterfaceC19001a;

/* renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.a */
/* loaded from: classes.dex */
public final class C8883a extends SchedulerConfig {

    /* renamed from: a */
    public final InterfaceC19001a f27724a;

    /* renamed from: b */
    public final Map f27725b;

    public C8883a(InterfaceC19001a interfaceC19001a, Map map) {
        if (interfaceC19001a == null) {
            throw new NullPointerException("Null clock");
        }
        this.f27724a = interfaceC19001a;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f27725b = map;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    /* renamed from: e */
    public InterfaceC19001a mo33612e() {
        return this.f27724a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SchedulerConfig) {
            SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
            if (this.f27724a.equals(schedulerConfig.mo33612e()) && this.f27725b.equals(schedulerConfig.mo33614h())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    /* renamed from: h */
    public Map mo33614h() {
        return this.f27725b;
    }

    public int hashCode() {
        return ((this.f27724a.hashCode() ^ 1000003) * 1000003) ^ this.f27725b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f27724a + ", values=" + this.f27725b + "}";
    }
}
