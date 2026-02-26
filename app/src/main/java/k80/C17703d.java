package k80;

import a80.C0151a;
import com.yandex.pay.core.network.interceptor.C13532b;
import com.yandex.pay.core.network.interceptor.C13534d;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;
import okhttp3.C19769x;

/* renamed from: k80.d */
/* loaded from: classes4.dex */
public final class C17703d implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f52550a;

    /* renamed from: b */
    public final InterfaceC15348a f52551b;

    /* renamed from: c */
    public final InterfaceC15348a f52552c;

    public C17703d(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        this.f52550a = interfaceC15348a;
        this.f52551b = interfaceC15348a2;
        this.f52552c = interfaceC15348a3;
    }

    /* renamed from: a */
    public static C17703d m57651a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        return new C17703d(interfaceC15348a, interfaceC15348a2, interfaceC15348a3);
    }

    /* renamed from: c */
    public static C19769x m57652c(C13532b c13532b, C13534d c13534d, C0151a c0151a) {
        return (C19769x) AbstractC13999e.m49569e(InterfaceC17700a.f52545a.m57641c(c13532b, c13534d, c0151a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C19769x get() {
        return m57652c((C13532b) this.f52550a.get(), (C13534d) this.f52551b.get(), (C0151a) this.f52552c.get());
    }
}
