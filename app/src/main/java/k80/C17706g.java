package k80;

import com.yandex.pay.InternalSessionDependencies;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import f70.C14451a;
import h80.C15064c;
import ia0.InterfaceC15348a;

/* renamed from: k80.g */
/* loaded from: classes4.dex */
public final class C17706g implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f52556a;

    /* renamed from: b */
    public final InterfaceC15348a f52557b;

    public C17706g(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        this.f52556a = interfaceC15348a;
        this.f52557b = interfaceC15348a2;
    }

    /* renamed from: a */
    public static C17706g m57660a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        return new C17706g(interfaceC15348a, interfaceC15348a2);
    }

    /* renamed from: c */
    public static C14451a m57661c(InternalSessionDependencies internalSessionDependencies, C15064c c15064c) {
        return (C14451a) AbstractC13999e.m49569e(InterfaceC17700a.f52545a.m57644h(internalSessionDependencies, c15064c));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C14451a get() {
        return m57661c((InternalSessionDependencies) this.f52556a.get(), (C15064c) this.f52557b.get());
    }
}
