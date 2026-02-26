package h80;

import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;
import m80.InterfaceC19056a;

/* renamed from: h80.b */
/* loaded from: classes4.dex */
public final class C15063b implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f44589a;

    public C15063b(InterfaceC15348a interfaceC15348a) {
        this.f44589a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C15063b m52618a(InterfaceC15348a interfaceC15348a) {
        return new C15063b(interfaceC15348a);
    }

    /* renamed from: c */
    public static C15062a m52619c(InterfaceC19056a.a aVar) {
        return new C15062a(aVar);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C15062a get() {
        return m52619c((InterfaceC19056a.a) this.f44589a.get());
    }
}
