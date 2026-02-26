package p282hz;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import dz.AbstractC14099d;
import dz.InterfaceC14097b;
import ia0.InterfaceC15348a;
import p402lz.InterfaceC19001a;

/* renamed from: hz.g */
/* loaded from: classes.dex */
public final class C15229g implements InterfaceC14097b {

    /* renamed from: a */
    public final InterfaceC15348a f45109a;

    public C15229g(InterfaceC15348a interfaceC15348a) {
        this.f45109a = interfaceC15348a;
    }

    /* renamed from: a */
    public static SchedulerConfig m53083a(InterfaceC19001a interfaceC19001a) {
        return (SchedulerConfig) AbstractC14099d.m49804d(AbstractC15228f.m53082a(interfaceC19001a));
    }

    /* renamed from: b */
    public static C15229g m53084b(InterfaceC15348a interfaceC15348a) {
        return new C15229g(interfaceC15348a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public SchedulerConfig get() {
        return m53083a((InterfaceC19001a) this.f45109a.get());
    }
}
