package p282hz;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import dz.AbstractC14099d;
import dz.InterfaceC14097b;
import ia0.InterfaceC15348a;
import p313iz.InterfaceC16905u;
import p348jz.InterfaceC17574d;
import p402lz.InterfaceC19001a;

/* renamed from: hz.i */
/* loaded from: classes.dex */
public final class C15231i implements InterfaceC14097b {

    /* renamed from: a */
    public final InterfaceC15348a f45110a;

    /* renamed from: b */
    public final InterfaceC15348a f45111b;

    /* renamed from: c */
    public final InterfaceC15348a f45112c;

    /* renamed from: d */
    public final InterfaceC15348a f45113d;

    public C15231i(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4) {
        this.f45110a = interfaceC15348a;
        this.f45111b = interfaceC15348a2;
        this.f45112c = interfaceC15348a3;
        this.f45113d = interfaceC15348a4;
    }

    /* renamed from: a */
    public static C15231i m53087a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4) {
        return new C15231i(interfaceC15348a, interfaceC15348a2, interfaceC15348a3, interfaceC15348a4);
    }

    /* renamed from: c */
    public static InterfaceC16905u m53088c(Context context, InterfaceC17574d interfaceC17574d, SchedulerConfig schedulerConfig, InterfaceC19001a interfaceC19001a) {
        return (InterfaceC16905u) AbstractC14099d.m49804d(AbstractC15230h.m53086a(context, interfaceC17574d, schedulerConfig, interfaceC19001a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC16905u get() {
        return m53088c((Context) this.f45110a.get(), (InterfaceC17574d) this.f45111b.get(), (SchedulerConfig) this.f45112c.get(), (InterfaceC19001a) this.f45113d.get());
    }
}
