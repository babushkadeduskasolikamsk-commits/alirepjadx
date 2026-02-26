package ee;

import androidx.fragment.app.AbstractC2075o0;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Config;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment;
import com.aliexpress.aer.change.p068ui.notAerAccount.NotAerAccountFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange.CredentialsSuccessChangeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange.CredentialsSuccessChangeFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2.EnterEmailV2Fragment;
import com.aliexpress.aer.login.tools.AbstractC5752c;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.event.ProfileSettingsEvents;
import com.aliexpress.aer.login.tools.usecase.C5787b;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import li.InterfaceC18927a;
import li.InterfaceC18928b;
import p649uj.AbstractC22250b;
import p819zk.C23424a;
import tk.AbstractC21890g;

/* renamed from: ee.b */
/* loaded from: classes4.dex */
public final class C14225b implements InterfaceC14224a {

    /* renamed from: a */
    public final InterfaceC18927a f42038a;

    /* renamed from: b */
    public final InterfaceC18928b f42039b;

    /* renamed from: c */
    public String f42040c;

    public C14225b(InterfaceC18927a activityNavigationHost, InterfaceC18928b fragmentNavigationHost) {
        Intrinsics.checkNotNullParameter(activityNavigationHost, "activityNavigationHost");
        Intrinsics.checkNotNullParameter(fragmentNavigationHost, "fragmentNavigationHost");
        this.f42038a = activityNavigationHost;
        this.f42039b = fragmentNavigationHost;
        this.f42040c = "";
    }

    /* renamed from: k */
    private final void m50281k() {
        this.f42039b.mo28744l1().m9776k1(null, 1);
    }

    /* renamed from: l */
    private final CredentialsSuccessChangeConfig m50282l() {
        String string = this.f42038a.getActivity().getString(AbstractC21890g.f65160K);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new CredentialsSuccessChangeConfig(string, null);
    }

    /* renamed from: o */
    private final void m50283o(CredentialsSuccessChangeConfig credentialsSuccessChangeConfig) {
        m50287q();
        m50281k();
        this.f42039b.mo28744l1().m9794r().m10025q(this.f42039b.getFragmentContainerId(), CredentialsSuccessChangeFragment.INSTANCE.m26453a(credentialsSuccessChangeConfig), Reflection.getOrCreateKotlinClass(CredentialsSuccessChangeFragment.class).getQualifiedName()).mo9920i();
    }

    @Override // p040bl.InterfaceC3413b, de.InterfaceC14020h
    /* renamed from: a */
    public void mo15263a() {
        AbstractC2075o0 abstractC2075o0M9794r = this.f42039b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f42039b.getFragmentContainerId(), new NotAerAccountFragment()).mo9920i();
    }

    @Override // p040bl.InterfaceC3419h
    /* renamed from: b */
    public void mo15273b() {
        Nav.m30740h(this.f42038a.getActivity()).m30750D(AbstractC5752c.m23198a("/chat?&_title=Поддержка AliExpress&entry_point=profile&statusBarHeight=105&_currency=RUB&_lang=ru_RU&fromApp=true"));
    }

    @Override // de.InterfaceC14020h
    /* renamed from: c */
    public void mo49612c(String str) {
        Nav.m30740h(this.f42038a.getActivity()).m30750D(str);
    }

    @Override // p040bl.InterfaceC3413b
    /* renamed from: d */
    public void mo15264d(boolean z11, String str) {
        if (z11) {
            m50286p(str);
        } else {
            m50283o(m50282l());
        }
    }

    @Override // ee.InterfaceC14224a
    /* renamed from: e */
    public void mo50280e(ChooseVerificationMethodV2Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ChooseVerificationMethodV2Fragment chooseVerificationMethodV2FragmentM19611a = ChooseVerificationMethodV2Fragment.INSTANCE.m19611a(config);
        AbstractC2075o0 abstractC2075o0M9794r = this.f42039b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f42039b.getFragmentContainerId(), chooseVerificationMethodV2FragmentM19611a).m10022g(Reflection.getOrCreateKotlinClass(chooseVerificationMethodV2FragmentM19611a.getClass()).getQualifiedName()).mo9920i();
    }

    @Override // p040bl.InterfaceC3416e
    /* renamed from: h */
    public void mo15269h() {
        Nav.m30740h(this.f42038a.getActivity()).m30750D("https://m.aliexpress.com/home.htm");
        this.f42038a.getActivity().finish();
    }

    @Override // de.InterfaceC14020h
    /* renamed from: i */
    public void mo49613i(ConfirmCodeFreshFragment.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        m50285n(config);
    }

    @Override // p040bl.InterfaceC3419h
    /* renamed from: j */
    public void mo15274j(C23424a result, String email) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(email, "email");
        m50284m(result.m74144a(), email);
    }

    /* renamed from: m */
    public void m50284m(ConfirmCodeFreshFragment.Config config, String email) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(email, "email");
        this.f42040c = email;
        ConfirmCodeFreshFragment confirmCodeFreshFragmentM26219a = ConfirmCodeFreshFragment.INSTANCE.m26219a(config);
        AbstractC2075o0 abstractC2075o0M9794r = this.f42039b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f42039b.getFragmentContainerId(), confirmCodeFreshFragmentM26219a).m10022g(Reflection.getOrCreateKotlinClass(confirmCodeFreshFragmentM26219a.getClass()).getQualifiedName()).mo9920i();
    }

    /* renamed from: n */
    public void m50285n(ConfirmCodeFreshFragment.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ConfirmCodeFreshFragment confirmCodeFreshFragmentM26219a = ConfirmCodeFreshFragment.INSTANCE.m26219a(config);
        AbstractC2075o0 abstractC2075o0M9794r = this.f42039b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f42039b.getFragmentContainerId(), confirmCodeFreshFragmentM26219a).m10022g(Reflection.getOrCreateKotlinClass(confirmCodeFreshFragmentM26219a.getClass()).getQualifiedName()).mo9920i();
    }

    /* renamed from: p */
    public void m50286p(String str) {
        this.f42039b.mo28744l1().m9794r().m10025q(this.f42039b.getFragmentContainerId(), EnterEmailV2Fragment.INSTANCE.m26550a(new EnterEmailV2Fragment.Config(str, AbstractC21890g.f65194s, null, AbstractC21890g.f65191p, true, null, 32, null)), Reflection.getOrCreateKotlinClass(EnterEmailV2Fragment.class).getQualifiedName()).mo9920i();
    }

    /* renamed from: q */
    public final void m50287q() {
        C5787b.m23340b(C5753d.f19763a.m23206g(), this.f42040c, null, null, null, null, null, 62, null);
        EventCenter.m30730c(ProfileSettingsEvents.NAME, ProfileSettingsEvents.CHANGE_EMAIL.getEventId());
    }
}
