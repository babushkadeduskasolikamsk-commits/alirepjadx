package ie;

import al.InterfaceC0248a;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import dagger.internal.InterfaceC14000f;
import p040bl.InterfaceC3413b;

/* renamed from: ie.b */
/* loaded from: classes4.dex */
public final class C15380b {

    /* renamed from: a */
    public final InterfaceC14000f f45440a;

    /* renamed from: b */
    public final InterfaceC14000f f45441b;

    /* renamed from: c */
    public final InterfaceC14000f f45442c;

    /* renamed from: d */
    public final InterfaceC14000f f45443d;

    public C15380b(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4) {
        this.f45440a = interfaceC14000f;
        this.f45441b = interfaceC14000f2;
        this.f45442c = interfaceC14000f3;
        this.f45443d = interfaceC14000f4;
    }

    /* renamed from: a */
    public static C15380b m53420a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4) {
        return new C15380b(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4);
    }

    /* renamed from: c */
    public static C15379a m53421c(InterfaceC0248a interfaceC0248a, InterfaceC5769n interfaceC5769n, InterfaceC3413b interfaceC3413b, ConfirmCodeAnalytics confirmCodeAnalytics, ConfirmCodeFreshFragment.Config config) {
        return new C15379a(interfaceC0248a, interfaceC5769n, interfaceC3413b, confirmCodeAnalytics, config);
    }

    /* renamed from: b */
    public C15379a m53422b(ConfirmCodeFreshFragment.Config config) {
        return m53421c((InterfaceC0248a) this.f45440a.get(), (InterfaceC5769n) this.f45441b.get(), (InterfaceC3413b) this.f45442c.get(), (ConfirmCodeAnalytics) this.f45443d.get(), config);
    }
}
