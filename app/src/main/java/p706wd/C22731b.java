package p706wd;

import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import dagger.internal.InterfaceC14000f;
import p040bl.InterfaceC3412a;
import uk.InterfaceC22256a;
import uk.InterfaceC22257b;

/* renamed from: wd.b */
/* loaded from: classes4.dex */
public final class C22731b {

    /* renamed from: a */
    public final InterfaceC14000f f67532a;

    /* renamed from: b */
    public final InterfaceC14000f f67533b;

    /* renamed from: c */
    public final InterfaceC14000f f67534c;

    /* renamed from: d */
    public final InterfaceC14000f f67535d;

    /* renamed from: e */
    public final InterfaceC14000f f67536e;

    public C22731b(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5) {
        this.f67532a = interfaceC14000f;
        this.f67533b = interfaceC14000f2;
        this.f67534c = interfaceC14000f3;
        this.f67535d = interfaceC14000f4;
        this.f67536e = interfaceC14000f5;
    }

    /* renamed from: a */
    public static C22731b m72352a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5) {
        return new C22731b(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5);
    }

    /* renamed from: c */
    public static C22730a m72353c(InterfaceC22256a interfaceC22256a, InterfaceC22257b interfaceC22257b, InterfaceC5769n interfaceC5769n, InterfaceC3412a interfaceC3412a, ConfirmCodeAnalytics confirmCodeAnalytics, ConfirmCodeFreshFragment.Config config) {
        return new C22730a(interfaceC22256a, interfaceC22257b, interfaceC5769n, interfaceC3412a, confirmCodeAnalytics, config);
    }

    /* renamed from: b */
    public C22730a m72354b(ConfirmCodeFreshFragment.Config config) {
        return m72353c((InterfaceC22256a) this.f67532a.get(), (InterfaceC22257b) this.f67533b.get(), (InterfaceC5769n) this.f67534c.get(), (InterfaceC3412a) this.f67535d.get(), (ConfirmCodeAnalytics) this.f67536e.get(), config);
    }
}
