package p217fe;

import androidx.fragment.app.AbstractC2075o0;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Config;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment;
import com.aliexpress.aer.change.p068ui.notAerAccount.NotAerAccountFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange.CredentialsSuccessChangeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange.CredentialsSuccessChangeFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.EnterPhoneV2Fragment;
import com.aliexpress.aer.login.tools.AbstractC5752c;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.dto.Credential;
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

/* renamed from: fe.b */
/* loaded from: classes4.dex */
public final class C14473b implements InterfaceC14472a {

    /* renamed from: a */
    public final InterfaceC18927a f42820a;

    /* renamed from: b */
    public final InterfaceC18928b f42821b;

    /* renamed from: c */
    public Credential.Phone f42822c;

    public C14473b(InterfaceC18927a activityNavigationHost, InterfaceC18928b fragmentNavigationHost) {
        Intrinsics.checkNotNullParameter(activityNavigationHost, "activityNavigationHost");
        Intrinsics.checkNotNullParameter(fragmentNavigationHost, "fragmentNavigationHost");
        this.f42820a = activityNavigationHost;
        this.f42821b = fragmentNavigationHost;
    }

    /* renamed from: k */
    private final void m50949k() {
        this.f42821b.mo28744l1().m9776k1(null, 1);
    }

    /* renamed from: l */
    private final CredentialsSuccessChangeConfig m50950l() {
        String string = this.f42820a.getActivity().getString(AbstractC21890g.f65161L);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new CredentialsSuccessChangeConfig(string, null);
    }

    /* renamed from: p */
    private final void m50951p() {
        Credential.Phone phone = this.f42822c;
        if (phone != null) {
            C5787b.m23340b(C5753d.f19763a.m23206g(), null, phone.getPhoneInfo().getPhoneNumber(), phone.getPhoneInfo().getCountryCode(), null, null, null, 57, null);
        }
        EventCenter.m30730c(ProfileSettingsEvents.NAME, ProfileSettingsEvents.CHANGE_PHONE.getEventId());
    }

    @Override // p040bl.InterfaceC3413b, de.InterfaceC14020h
    /* renamed from: a */
    public void mo15263a() {
        AbstractC2075o0 abstractC2075o0M9794r = this.f42821b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f42821b.getFragmentContainerId(), new NotAerAccountFragment()).mo9920i();
    }

    @Override // p040bl.InterfaceC3422k
    /* renamed from: b */
    public void mo15278b() {
        Nav.m30740h(this.f42820a.getActivity()).m30750D(AbstractC5752c.m23198a("/chat?&_title=Поддержка AliExpress&entry_point=profile&statusBarHeight=105&_currency=RUB&_lang=ru_RU&fromApp=true"));
    }

    @Override // de.InterfaceC14020h
    /* renamed from: c */
    public void mo49612c(String str) {
        Nav.m30740h(this.f42820a.getActivity()).m30750D(str);
    }

    @Override // p040bl.InterfaceC3413b
    /* renamed from: d */
    public void mo15264d(boolean z11, String str) {
        if (z11) {
            m50952f(str);
        } else {
            m50955o(m50950l());
        }
    }

    @Override // p217fe.InterfaceC14472a
    /* renamed from: e */
    public void mo50948e(ChooseVerificationMethodV2Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ChooseVerificationMethodV2Fragment chooseVerificationMethodV2FragmentM19611a = ChooseVerificationMethodV2Fragment.INSTANCE.m19611a(config);
        AbstractC2075o0 abstractC2075o0M9794r = this.f42821b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f42821b.getFragmentContainerId(), chooseVerificationMethodV2FragmentM19611a).m10022g(Reflection.getOrCreateKotlinClass(chooseVerificationMethodV2FragmentM19611a.getClass()).getQualifiedName()).mo9920i();
    }

    /* renamed from: f */
    public void m50952f(String str) {
        this.f42821b.mo28744l1().m9794r().m10025q(this.f42821b.getFragmentContainerId(), EnterPhoneV2Fragment.INSTANCE.m26695a(new EnterPhoneV2Fragment.Config(str, AbstractC21890g.f65200y, Integer.valueOf(AbstractC21890g.f65152C), AbstractC21890g.f65151B, true)), Reflection.getOrCreateKotlinClass(EnterPhoneV2Fragment.class).getQualifiedName()).mo9920i();
    }

    @Override // p040bl.InterfaceC3416e
    /* renamed from: h */
    public void mo15269h() {
        Nav.m30740h(this.f42820a.getActivity()).m30750D("https://m.aliexpress.com/home.htm");
        this.f42820a.getActivity().finish();
    }

    @Override // de.InterfaceC14020h
    /* renamed from: i */
    public void mo49613i(ConfirmCodeFreshFragment.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        m50954n(config);
    }

    @Override // p040bl.InterfaceC3422k
    /* renamed from: j */
    public void mo15279j(C23424a result, Credential.Phone phone) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(phone, "phone");
        m50953m(result.m74144a(), phone);
    }

    /* renamed from: m */
    public void m50953m(ConfirmCodeFreshFragment.Config config, Credential.Phone phone) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(phone, "phone");
        this.f42822c = phone;
        ConfirmCodeFreshFragment confirmCodeFreshFragmentM26219a = ConfirmCodeFreshFragment.INSTANCE.m26219a(config);
        AbstractC2075o0 abstractC2075o0M9794r = this.f42821b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f42821b.getFragmentContainerId(), confirmCodeFreshFragmentM26219a).m10022g(Reflection.getOrCreateKotlinClass(confirmCodeFreshFragmentM26219a.getClass()).getQualifiedName()).mo9920i();
    }

    /* renamed from: n */
    public void m50954n(ConfirmCodeFreshFragment.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ConfirmCodeFreshFragment confirmCodeFreshFragmentM26219a = ConfirmCodeFreshFragment.INSTANCE.m26219a(config);
        AbstractC2075o0 abstractC2075o0M9794r = this.f42821b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f42821b.getFragmentContainerId(), confirmCodeFreshFragmentM26219a).m10022g(Reflection.getOrCreateKotlinClass(confirmCodeFreshFragmentM26219a.getClass()).getQualifiedName()).mo9920i();
    }

    /* renamed from: o */
    public final void m50955o(CredentialsSuccessChangeConfig credentialsSuccessChangeConfig) {
        m50951p();
        m50949k();
        this.f42821b.mo28744l1().m9794r().m10025q(this.f42821b.getFragmentContainerId(), CredentialsSuccessChangeFragment.INSTANCE.m26453a(credentialsSuccessChangeConfig), Reflection.getOrCreateKotlinClass(CredentialsSuccessChangeFragment.class).getQualifiedName()).mo9920i();
    }
}
