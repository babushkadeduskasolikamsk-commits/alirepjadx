package td;

import androidx.fragment.app.AbstractC2075o0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange.CredentialsSuccessChangeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange.CredentialsSuccessChangeFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2.EnterEmailV2Fragment;
import com.aliexpress.aer.login.tools.AbstractC5752c;
import com.aliexpress.aer.login.tools.event.ProfileSettingsEvents;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import li.InterfaceC18927a;
import li.InterfaceC18928b;
import p363kd.InterfaceC17741a;
import p649uj.AbstractC22250b;
import p819zk.C23424a;
import tk.AbstractC21890g;

/* renamed from: td.b */
/* loaded from: classes4.dex */
public final class C21844b implements InterfaceC17741a {

    /* renamed from: a */
    public final InterfaceC18927a f64898a;

    /* renamed from: b */
    public final InterfaceC18928b f64899b;

    /* renamed from: c */
    public String f64900c;

    public C21844b(InterfaceC18927a activityNavigationHost, InterfaceC18928b fragmentNavigationHost) {
        Intrinsics.checkNotNullParameter(activityNavigationHost, "activityNavigationHost");
        Intrinsics.checkNotNullParameter(fragmentNavigationHost, "fragmentNavigationHost");
        this.f64898a = activityNavigationHost;
        this.f64899b = fragmentNavigationHost;
        this.f64900c = "";
    }

    /* renamed from: a */
    private final void m69816a() {
        this.f64899b.mo28744l1().m9776k1(null, 1);
    }

    /* renamed from: c */
    private final CredentialsSuccessChangeConfig m69817c() {
        String string = this.f64898a.getActivity().getString(AbstractC21890g.f65157H);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new CredentialsSuccessChangeConfig(string, this.f64898a.getActivity().getString(AbstractC21890g.f65156G));
    }

    /* renamed from: k */
    private final void m69818k() {
        EventCenter.m30730c(ProfileSettingsEvents.NAME, ProfileSettingsEvents.BIND_EMAIL.getEventId());
    }

    @Override // p040bl.InterfaceC3419h
    /* renamed from: b */
    public void mo15273b() {
        Nav.m30740h(this.f64898a.getActivity()).m30750D(AbstractC5752c.m23198a("/chat?&_title=Поддержка AliExpress&entry_point=profile&statusBarHeight=105&_currency=RUB&_lang=ru_RU&fromApp=true"));
    }

    @Override // p040bl.InterfaceC3412a
    /* renamed from: d */
    public void mo15261d(boolean z11, String str) {
        m69818k();
        m69816a();
        this.f64899b.mo28744l1().m9794r().m10025q(this.f64899b.getFragmentContainerId(), CredentialsSuccessChangeFragment.INSTANCE.m26453a(m69817c()), Reflection.getOrCreateKotlinClass(CredentialsSuccessChangeFragment.class).getQualifiedName()).mo9920i();
    }

    @Override // p363kd.InterfaceC17741a
    /* renamed from: g */
    public void mo57751g(String str, String str2) {
        this.f64899b.mo28744l1().m9794r().m10025q(this.f64899b.getFragmentContainerId(), EnterEmailV2Fragment.INSTANCE.m26550a(new EnterEmailV2Fragment.Config(null, str2 == null ? AbstractC21890g.f65193r : AbstractC21890g.f65195t, Integer.valueOf(AbstractC21890g.f65192q), AbstractC21890g.f65190o, false, str2)), Reflection.getOrCreateKotlinClass(EnterEmailV2Fragment.class).getQualifiedName()).m10022g(Reflection.getOrCreateKotlinClass(EnterEmailV2Fragment.class).getQualifiedName()).mo9920i();
    }

    @Override // p040bl.InterfaceC3416e
    /* renamed from: h */
    public void mo15269h() {
        Nav.m30740h(this.f64898a.getActivity()).m30750D("https://m.aliexpress.com/home.htm");
        this.f64898a.getActivity().finish();
    }

    @Override // p040bl.InterfaceC3412a
    /* renamed from: i */
    public void mo15262i(ConfirmCodeFreshFragment.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ConfirmCodeFreshFragment confirmCodeFreshFragmentM26219a = ConfirmCodeFreshFragment.INSTANCE.m26219a(config);
        AbstractC2075o0 abstractC2075o0M9794r = this.f64899b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f64899b.getFragmentContainerId(), confirmCodeFreshFragmentM26219a).mo9920i();
    }

    @Override // p040bl.InterfaceC3419h
    /* renamed from: j */
    public void mo15274j(C23424a result, String email) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(email, "email");
        this.f64900c = email;
        ConfirmCodeFreshFragment confirmCodeFreshFragmentM26219a = ConfirmCodeFreshFragment.INSTANCE.m26219a(result.m74144a());
        AbstractC2075o0 abstractC2075o0M9794r = this.f64899b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f64899b.getFragmentContainerId(), confirmCodeFreshFragmentM26219a).m10022g(Reflection.getOrCreateKotlinClass(confirmCodeFreshFragmentM26219a.getClass()).getQualifiedName()).mo9920i();
    }
}
