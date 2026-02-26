package p674vd;

import androidx.fragment.app.AbstractC2075o0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange.CredentialsSuccessChangeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange.CredentialsSuccessChangeFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmailV2.EnterEmailV2Fragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.EnterPhoneV2Fragment;
import com.aliexpress.aer.login.tools.AbstractC5752c;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.event.ProfileSettingsEvents;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import li.InterfaceC18927a;
import li.InterfaceC18928b;
import p388ld.InterfaceC18914b;
import p649uj.AbstractC22250b;
import p819zk.C23424a;
import tk.AbstractC21890g;

/* renamed from: vd.b */
/* loaded from: classes4.dex */
public final class C22489b implements InterfaceC18914b {

    /* renamed from: a */
    public final InterfaceC18927a f66812a;

    /* renamed from: b */
    public final InterfaceC18928b f66813b;

    /* renamed from: c */
    public Credential.Phone f66814c;

    public C22489b(InterfaceC18927a activityNavigationHost, InterfaceC18928b fragmentNavigationHost) {
        Intrinsics.checkNotNullParameter(activityNavigationHost, "activityNavigationHost");
        Intrinsics.checkNotNullParameter(fragmentNavigationHost, "fragmentNavigationHost");
        this.f66812a = activityNavigationHost;
        this.f66813b = fragmentNavigationHost;
    }

    /* renamed from: a */
    public final void m71772a() {
        this.f66813b.mo28744l1().m9776k1(null, 1);
    }

    @Override // p040bl.InterfaceC3422k
    /* renamed from: b */
    public void mo15278b() {
        Nav.m30740h(this.f66812a.getActivity()).m30750D(AbstractC5752c.m23198a("/chat?&_title=Поддержка AliExpress&entry_point=profile&statusBarHeight=105&_currency=RUB&_lang=ru_RU&fromApp=true"));
    }

    /* renamed from: c */
    public final CredentialsSuccessChangeConfig m71773c() {
        String string = this.f66812a.getActivity().getString(AbstractC21890g.f65159J);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new CredentialsSuccessChangeConfig(string, this.f66812a.getActivity().getString(AbstractC21890g.f65158I));
    }

    @Override // p040bl.InterfaceC3412a
    /* renamed from: d */
    public void mo15261d(boolean z11, String str) {
        m71774k();
        m71772a();
        this.f66813b.mo28744l1().m9794r().m10025q(this.f66813b.getFragmentContainerId(), CredentialsSuccessChangeFragment.INSTANCE.m26453a(m71773c()), Reflection.getOrCreateKotlinClass(CredentialsSuccessChangeFragment.class).getQualifiedName()).mo9920i();
    }

    @Override // p388ld.InterfaceC18914b
    /* renamed from: f */
    public void mo60814f(String str) {
        this.f66813b.mo28744l1().m9794r().m10025q(this.f66813b.getFragmentContainerId(), EnterPhoneV2Fragment.INSTANCE.m26695a(new EnterPhoneV2Fragment.Config(str, AbstractC21890g.f65199x, Integer.valueOf(AbstractC21890g.f65152C), AbstractC21890g.f65151B, false)), Reflection.getOrCreateKotlinClass(EnterEmailV2Fragment.class).getQualifiedName()).m10022g(Reflection.getOrCreateKotlinClass(EnterEmailV2Fragment.class).getQualifiedName()).mo9920i();
    }

    @Override // p040bl.InterfaceC3416e
    /* renamed from: h */
    public void mo15269h() {
        Nav.m30740h(this.f66812a.getActivity()).m30750D("https://m.aliexpress.com/home.htm");
        this.f66812a.getActivity().finish();
    }

    @Override // p040bl.InterfaceC3412a
    /* renamed from: i */
    public void mo15262i(ConfirmCodeFreshFragment.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ConfirmCodeFreshFragment confirmCodeFreshFragmentM26219a = ConfirmCodeFreshFragment.INSTANCE.m26219a(config);
        AbstractC2075o0 abstractC2075o0M9794r = this.f66813b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f66813b.getFragmentContainerId(), confirmCodeFreshFragmentM26219a).mo9920i();
    }

    @Override // p040bl.InterfaceC3422k
    /* renamed from: j */
    public void mo15279j(C23424a result, Credential.Phone phone) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(phone, "phone");
        this.f66814c = phone;
        ConfirmCodeFreshFragment confirmCodeFreshFragmentM26219a = ConfirmCodeFreshFragment.INSTANCE.m26219a(result.m74144a());
        AbstractC2075o0 abstractC2075o0M9794r = this.f66813b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f66813b.getFragmentContainerId(), confirmCodeFreshFragmentM26219a).m10022g(Reflection.getOrCreateKotlinClass(confirmCodeFreshFragmentM26219a.getClass()).getQualifiedName()).mo9920i();
    }

    /* renamed from: k */
    public final void m71774k() {
        EventCenter.m30730c(ProfileSettingsEvents.NAME, ProfileSettingsEvents.BIND_PHONE.getEventId());
    }
}
