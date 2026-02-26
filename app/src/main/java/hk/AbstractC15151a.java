package hk;

import com.aliexpress.aer.login.data.repositories.C5671b;
import com.aliexpress.aer.login.data.repositories.C5672b0;
import com.aliexpress.aer.login.data.repositories.C5675d;
import com.aliexpress.aer.login.data.repositories.C5678e0;
import com.aliexpress.aer.login.data.repositories.C5679f;
import com.aliexpress.aer.login.data.repositories.C5682g0;
import com.aliexpress.aer.login.data.repositories.C5683h;
import com.aliexpress.aer.login.data.repositories.C5686i0;
import com.aliexpress.aer.login.data.repositories.C5687j;
import com.aliexpress.aer.login.data.repositories.C5691l;
import com.aliexpress.aer.login.data.repositories.C5692l0;
import com.aliexpress.aer.login.data.repositories.C5695n;
import com.aliexpress.aer.login.data.repositories.C5696n0;
import com.aliexpress.aer.login.data.repositories.C5699p;
import com.aliexpress.aer.login.data.repositories.C5702q0;
import com.aliexpress.aer.login.data.repositories.C5704s;
import com.aliexpress.aer.login.data.repositories.C5707v;
import com.aliexpress.aer.login.data.repositories.C5711z;
import com.aliexpress.aer.login.domain.C5724b;
import com.aliexpress.aer.login.domain.C5727e;
import com.aliexpress.aer.login.domain.C5731i;
import com.aliexpress.aer.login.domain.C5736n;
import com.aliexpress.aer.login.domain.C5738p;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC6069p0;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC6093z0;
import com.aliexpress.aer.login.p077ui.loginByEmail.C5961f1;
import com.aliexpress.aer.login.p077ui.loginByEmail.C6079s1;
import com.aliexpress.aer.login.p077ui.loginByEmail.C6090y;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFragment;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFreshFragment;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFreshViewModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordViewModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.again.AbstractC5910g0;
import com.aliexpress.aer.login.p077ui.loginByEmail.again.C5901c;
import com.aliexpress.aer.login.p077ui.loginByEmail.again.C5918k0;
import com.aliexpress.aer.login.p077ui.loginByEmail.again.LoginByEmailAgainFreshFragment;
import com.aliexpress.aer.login.p077ui.loginByEmail.again.LoginByEmailAgainFreshViewModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.C6001f;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh.AbstractC6022n;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh.C6031w;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh.MergeSocialFreshFragment;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh.MergeSocialFreshViewModel;
import com.aliexpress.aer.login.p077ui.loginByPhone.again.AbstractC6139w;
import com.aliexpress.aer.login.p077ui.loginByPhone.again.C6112c;
import com.aliexpress.aer.login.p077ui.loginByPhone.again.C6142z;
import com.aliexpress.aer.login.p077ui.loginByPhone.again.LoginByPhoneAgainFreshFragment;
import com.aliexpress.aer.login.p077ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.AbstractC6202h0;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.AbstractC6234p1;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.AbstractC6252v1;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithEmailFreshViewModel;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithSnsFragment;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithSnsFreshFragment;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithSnsFreshViewModel;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithSnsViewModel;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.C6176a2;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.C6183c1;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.C6189e;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.C6218l0;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.C6228n2;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.AbstractC6302e0;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.C6298d;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.C6333p0;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmFreshFragment;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmFreshViewModel;
import com.aliexpress.aer.login.p077ui.loginUnified.AbstractC6371b0;
import com.aliexpress.aer.login.p077ui.loginUnified.C6370b;
import com.aliexpress.aer.login.p077ui.loginUnified.C6450w0;
import com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedFragment;
import com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel;
import com.aliexpress.aer.login.p077ui.loginUnified.fresh.AbstractC6407q;
import com.aliexpress.aer.login.p077ui.loginUnified.fresh.C6393c0;
import com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshFragment;
import com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshViewModel;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.AbstractC6488f0;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.AbstractC6513s;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.C6498k0;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.C6522w0;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFragment;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFreshFragment;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel;
import com.aliexpress.aer.login.p077ui.registration.AbstractC6577j0;
import com.aliexpress.aer.login.p077ui.registration.AbstractC6607w;
import com.aliexpress.aer.login.p077ui.registration.C6552b;
import com.aliexpress.aer.login.p077ui.registration.C6590n1;
import com.aliexpress.aer.login.p077ui.registration.C6604u0;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFragment;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFreshFragment;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFreshViewModel;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.AbstractC6660n;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.AbstractC6667u;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.C6637a0;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.C6638b;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.C6657k0;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionFragment;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionFreshFragment;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionFreshViewModel;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionViewModel;
import com.aliexpress.aer.login.p077ui.social.AbstractC6762i;
import com.aliexpress.aer.login.p077ui.social.C6769p;
import com.aliexpress.aer.login.p077ui.social.LoginBySocialActivity;
import com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel;
import com.aliexpress.aer.login.p077ui.social.again.AbstractC6742o;
import com.aliexpress.aer.login.p077ui.social.again.AbstractC6750v;
import com.aliexpress.aer.login.p077ui.social.again.C6718c;
import com.aliexpress.aer.login.p077ui.social.again.C6719c0;
import com.aliexpress.aer.login.p077ui.social.again.C6743o0;
import com.aliexpress.aer.login.p077ui.social.again.LoginBySocialAgainFragment;
import com.aliexpress.aer.login.p077ui.social.again.LoginBySocialAgainFreshFragment;
import com.aliexpress.aer.login.p077ui.social.again.LoginBySocialAgainFreshViewModel;
import com.aliexpress.aer.login.p077ui.social.again.LoginBySocialAgainViewModel;
import com.aliexpress.aer.login.tools.C5777h;
import com.aliexpress.aer.login.tools.C5778i;
import com.aliexpress.aer.login.tools.data.repositories.C5758c;
import com.aliexpress.aer.login.tools.data.repositories.C5760e;
import com.aliexpress.aer.login.tools.data.repositories.C5763h;
import com.aliexpress.aer.login.tools.data.repositories.C5768m;
import com.aliexpress.aer.login.tools.data.repositories.C5770o;
import com.google.common.collect.ImmutableMap;
import dagger.internal.InterfaceC14000f;
import hk.InterfaceC15153c;
import java.util.Map;
import p394ll.C18951i;

/* renamed from: hk.a */
/* loaded from: classes4.dex */
public abstract class AbstractC15151a {

    /* renamed from: hk.a$a */
    public static final class a implements InterfaceC15153c.a {
        @Override // hk.InterfaceC15153c.a
        /* renamed from: a */
        public InterfaceC15153c mo52887a() {
            return new b(new C15154d());
        }

        public a() {
        }
    }

    /* renamed from: hk.a$b */
    public static final class b implements InterfaceC15153c {

        /* renamed from: A */
        public InterfaceC14000f f44784A;

        /* renamed from: B */
        public InterfaceC14000f f44785B;

        /* renamed from: C */
        public InterfaceC14000f f44786C;

        /* renamed from: D */
        public InterfaceC14000f f44787D;

        /* renamed from: E */
        public InterfaceC14000f f44788E;

        /* renamed from: F */
        public InterfaceC14000f f44789F;

        /* renamed from: G */
        public InterfaceC14000f f44790G;

        /* renamed from: H */
        public InterfaceC14000f f44791H;

        /* renamed from: I */
        public InterfaceC14000f f44792I;

        /* renamed from: J */
        public InterfaceC14000f f44793J;

        /* renamed from: K */
        public InterfaceC14000f f44794K;

        /* renamed from: L */
        public InterfaceC14000f f44795L;

        /* renamed from: M */
        public InterfaceC14000f f44796M;

        /* renamed from: N */
        public InterfaceC14000f f44797N;

        /* renamed from: O */
        public InterfaceC14000f f44798O;

        /* renamed from: P */
        public InterfaceC14000f f44799P;

        /* renamed from: Q */
        public InterfaceC14000f f44800Q;

        /* renamed from: R */
        public InterfaceC14000f f44801R;

        /* renamed from: S */
        public InterfaceC14000f f44802S;

        /* renamed from: T */
        public InterfaceC14000f f44803T;

        /* renamed from: U */
        public InterfaceC14000f f44804U;

        /* renamed from: V */
        public InterfaceC14000f f44805V;

        /* renamed from: W */
        public InterfaceC14000f f44806W;

        /* renamed from: X */
        public InterfaceC14000f f44807X;

        /* renamed from: Y */
        public InterfaceC14000f f44808Y;

        /* renamed from: Z */
        public InterfaceC14000f f44809Z;

        /* renamed from: a */
        public final C15154d f44810a;

        /* renamed from: a0 */
        public InterfaceC14000f f44811a0;

        /* renamed from: b */
        public final b f44812b = this;

        /* renamed from: b0 */
        public InterfaceC14000f f44813b0;

        /* renamed from: c */
        public InterfaceC14000f f44814c;

        /* renamed from: c0 */
        public InterfaceC14000f f44815c0;

        /* renamed from: d */
        public InterfaceC14000f f44816d;

        /* renamed from: d0 */
        public InterfaceC14000f f44817d0;

        /* renamed from: e */
        public InterfaceC14000f f44818e;

        /* renamed from: e0 */
        public InterfaceC14000f f44819e0;

        /* renamed from: f */
        public InterfaceC14000f f44820f;

        /* renamed from: f0 */
        public InterfaceC14000f f44821f0;

        /* renamed from: g */
        public InterfaceC14000f f44822g;

        /* renamed from: h */
        public InterfaceC14000f f44823h;

        /* renamed from: i */
        public InterfaceC14000f f44824i;

        /* renamed from: j */
        public InterfaceC14000f f44825j;

        /* renamed from: k */
        public InterfaceC14000f f44826k;

        /* renamed from: l */
        public InterfaceC14000f f44827l;

        /* renamed from: m */
        public InterfaceC14000f f44828m;

        /* renamed from: n */
        public InterfaceC14000f f44829n;

        /* renamed from: o */
        public InterfaceC14000f f44830o;

        /* renamed from: p */
        public InterfaceC14000f f44831p;

        /* renamed from: q */
        public InterfaceC14000f f44832q;

        /* renamed from: r */
        public InterfaceC14000f f44833r;

        /* renamed from: s */
        public InterfaceC14000f f44834s;

        /* renamed from: t */
        public InterfaceC14000f f44835t;

        /* renamed from: u */
        public InterfaceC14000f f44836u;

        /* renamed from: v */
        public InterfaceC14000f f44837v;

        /* renamed from: w */
        public InterfaceC14000f f44838w;

        /* renamed from: x */
        public InterfaceC14000f f44839x;

        /* renamed from: y */
        public InterfaceC14000f f44840y;

        /* renamed from: z */
        public InterfaceC14000f f44841z;

        public b(C15154d c15154d) {
            this.f44810a = c15154d;
            m52928u(c15154d);
            m52929v(c15154d);
            m52930w(c15154d);
        }

        /* renamed from: A */
        public final LoginByEmailAgainFreshFragment m52888A(LoginByEmailAgainFreshFragment loginByEmailAgainFreshFragment) {
            AbstractC5910g0.m23878a(loginByEmailAgainFreshFragment, m52907T());
            return loginByEmailAgainFreshFragment;
        }

        /* renamed from: B */
        public final LoginByPhoneAgainFreshFragment m52889B(LoginByPhoneAgainFreshFragment loginByPhoneAgainFreshFragment) {
            AbstractC6139w.m24345a(loginByPhoneAgainFreshFragment, m52907T());
            return loginByPhoneAgainFreshFragment;
        }

        /* renamed from: C */
        public final LoginByPhoneConfirmFreshFragment m52890C(LoginByPhoneConfirmFreshFragment loginByPhoneConfirmFreshFragment) {
            AbstractC6302e0.m24908b(loginByPhoneConfirmFreshFragment, m52907T());
            AbstractC6302e0.m24907a(loginByPhoneConfirmFreshFragment, m52906S());
            return loginByPhoneConfirmFreshFragment;
        }

        /* renamed from: D */
        public final LoginBySocialActivity m52891D(LoginBySocialActivity loginBySocialActivity) {
            AbstractC6762i.m25963a(loginBySocialActivity, m52907T());
            return loginBySocialActivity;
        }

        /* renamed from: E */
        public final LoginBySocialAgainFragment m52892E(LoginBySocialAgainFragment loginBySocialAgainFragment) {
            AbstractC6742o.m25958a(loginBySocialAgainFragment, m52907T());
            return loginBySocialAgainFragment;
        }

        /* renamed from: F */
        public final LoginBySocialAgainFreshFragment m52893F(LoginBySocialAgainFreshFragment loginBySocialAgainFreshFragment) {
            AbstractC6750v.m25962a(loginBySocialAgainFreshFragment, m52907T());
            return loginBySocialAgainFreshFragment;
        }

        /* renamed from: G */
        public final LoginEnterPasswordFragment m52894G(LoginEnterPasswordFragment loginEnterPasswordFragment) {
            AbstractC6069p0.m24169a(loginEnterPasswordFragment, m52907T());
            return loginEnterPasswordFragment;
        }

        /* renamed from: H */
        public final LoginEnterPasswordFreshFragment m52895H(LoginEnterPasswordFreshFragment loginEnterPasswordFreshFragment) {
            AbstractC6093z0.m24187a(loginEnterPasswordFreshFragment, m52907T());
            return loginEnterPasswordFreshFragment;
        }

        /* renamed from: I */
        public final LoginUnifiedFragment m52896I(LoginUnifiedFragment loginUnifiedFragment) {
            AbstractC6371b0.m25086a(loginUnifiedFragment, m52907T());
            return loginUnifiedFragment;
        }

        /* renamed from: J */
        public final LoginUnifiedFreshFragment m52897J(LoginUnifiedFreshFragment loginUnifiedFreshFragment) {
            AbstractC6407q.m25202a(loginUnifiedFreshFragment, m52907T());
            return loginUnifiedFreshFragment;
        }

        /* renamed from: K */
        public final MergeSocialFreshFragment m52898K(MergeSocialFreshFragment mergeSocialFreshFragment) {
            AbstractC6022n.m24165a(mergeSocialFreshFragment, m52907T());
            return mergeSocialFreshFragment;
        }

        /* renamed from: L */
        public final PasswordRecoveryFragment m52899L(PasswordRecoveryFragment passwordRecoveryFragment) {
            AbstractC6513s.m25376a(passwordRecoveryFragment, m52907T());
            return passwordRecoveryFragment;
        }

        /* renamed from: M */
        public final PasswordRecoveryFreshFragment m52900M(PasswordRecoveryFreshFragment passwordRecoveryFreshFragment) {
            AbstractC6488f0.m25371a(passwordRecoveryFreshFragment, m52907T());
            return passwordRecoveryFreshFragment;
        }

        /* renamed from: N */
        public final RegistrationByPhoneFragment m52901N(RegistrationByPhoneFragment registrationByPhoneFragment) {
            AbstractC6607w.m25626a(registrationByPhoneFragment, m52907T());
            return registrationByPhoneFragment;
        }

        /* renamed from: O */
        public final RegistrationByPhoneFreshFragment m52902O(RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment) {
            AbstractC6577j0.m25619a(registrationByPhoneFreshFragment, m52907T());
            return registrationByPhoneFreshFragment;
        }

        /* renamed from: P */
        public final RegistrationSuggestionFragment m52903P(RegistrationSuggestionFragment registrationSuggestionFragment) {
            AbstractC6660n.m25748a(registrationSuggestionFragment, m52907T());
            return registrationSuggestionFragment;
        }

        /* renamed from: Q */
        public final RegistrationSuggestionFreshFragment m52904Q(RegistrationSuggestionFreshFragment registrationSuggestionFreshFragment) {
            AbstractC6667u.m25749a(registrationSuggestionFreshFragment, m52907T());
            return registrationSuggestionFreshFragment;
        }

        /* renamed from: R */
        public Map m52905R() {
            return ImmutableMap.builderWithExpectedSize(20).mo40863d(LoginEnterPasswordViewModel.class, this.f44832q).mo40863d(LoginEnterPasswordFreshViewModel.class, this.f44833r).mo40863d(LoginByPhoneConfirmFreshViewModel.class, this.f44785B).mo40863d(BindPhoneWithSnsViewModel.class, this.f44791H).mo40863d(LoginUnifiedViewModel.class, this.f44797N).mo40863d(LoginUnifiedFreshViewModel.class, this.f44798O).mo40863d(PasswordRecoveryViewModel.class, this.f44800Q).mo40863d(PasswordRecoveryFreshViewModel.class, this.f44801R).mo40863d(RegistrationByPhoneViewModel.class, this.f44802S).mo40863d(RegistrationByPhoneFreshViewModel.class, this.f44803T).mo40863d(RegistrationSuggestionViewModel.class, this.f44805V).mo40863d(RegistrationSuggestionFreshViewModel.class, this.f44806W).mo40863d(LoginBySocialAgainViewModel.class, this.f44807X).mo40863d(LoginBySocialViewModel.class, this.f44809Z).mo40863d(MergeSocialFreshViewModel.class, this.f44811a0).mo40863d(BindPhoneWithEmailFreshViewModel.class, this.f44813b0).mo40863d(BindPhoneWithSnsFreshViewModel.class, this.f44815c0).mo40863d(LoginByEmailAgainFreshViewModel.class, this.f44817d0).mo40863d(LoginByPhoneAgainFreshViewModel.class, this.f44819e0).mo40863d(LoginBySocialAgainFreshViewModel.class, this.f44821f0).mo40861a();
        }

        /* renamed from: S */
        public C5777h m52906S() {
            return new C5777h(C15158h.m52952c(this.f44810a));
        }

        /* renamed from: T */
        public C18951i m52907T() {
            return new C18951i(m52905R());
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: a */
        public void mo52908a(LoginUnifiedFreshFragment loginUnifiedFreshFragment) {
            m52897J(loginUnifiedFreshFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: b */
        public void mo52909b(MergeSocialFreshFragment mergeSocialFreshFragment) {
            m52898K(mergeSocialFreshFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: c */
        public void mo52910c(RegistrationSuggestionFragment registrationSuggestionFragment) {
            m52903P(registrationSuggestionFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: d */
        public void mo52911d(LoginBySocialAgainFragment loginBySocialAgainFragment) {
            m52892E(loginBySocialAgainFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: e */
        public void mo52912e(PasswordRecoveryFreshFragment passwordRecoveryFreshFragment) {
            m52900M(passwordRecoveryFreshFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: f */
        public void mo52913f(LoginEnterPasswordFragment loginEnterPasswordFragment) {
            m52894G(loginEnterPasswordFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: g */
        public void mo52914g(LoginByPhoneAgainFreshFragment loginByPhoneAgainFreshFragment) {
            m52889B(loginByPhoneAgainFreshFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: h */
        public void mo52915h(BindPhoneWithSnsFreshFragment bindPhoneWithSnsFreshFragment) {
            m52933z(bindPhoneWithSnsFreshFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: i */
        public void mo52916i(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment) {
            m52931x(bindPhoneWithEmailFreshFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: j */
        public void mo52917j(LoginBySocialActivity loginBySocialActivity) {
            m52891D(loginBySocialActivity);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: k */
        public void mo52918k(BindPhoneWithSnsFragment bindPhoneWithSnsFragment) {
            m52932y(bindPhoneWithSnsFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: l */
        public void mo52919l(RegistrationSuggestionFreshFragment registrationSuggestionFreshFragment) {
            m52904Q(registrationSuggestionFreshFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: m */
        public void mo52920m(RegistrationByPhoneFragment registrationByPhoneFragment) {
            m52901N(registrationByPhoneFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: n */
        public void mo52921n(RegistrationByPhoneFreshFragment registrationByPhoneFreshFragment) {
            m52902O(registrationByPhoneFreshFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: o */
        public void mo52922o(PasswordRecoveryFragment passwordRecoveryFragment) {
            m52899L(passwordRecoveryFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: p */
        public void mo52923p(LoginEnterPasswordFreshFragment loginEnterPasswordFreshFragment) {
            m52895H(loginEnterPasswordFreshFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: q */
        public void mo52924q(LoginByPhoneConfirmFreshFragment loginByPhoneConfirmFreshFragment) {
            m52890C(loginByPhoneConfirmFreshFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: r */
        public void mo52925r(LoginBySocialAgainFreshFragment loginBySocialAgainFreshFragment) {
            m52893F(loginBySocialAgainFreshFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: s */
        public void mo52926s(LoginUnifiedFragment loginUnifiedFragment) {
            m52896I(loginUnifiedFragment);
        }

        @Override // hk.InterfaceC15153c
        /* renamed from: t */
        public void mo52927t(LoginByEmailAgainFreshFragment loginByEmailAgainFreshFragment) {
            m52888A(loginByEmailAgainFreshFragment);
        }

        /* renamed from: u */
        public final void m52928u(C15154d c15154d) {
            this.f44814c = C15161k.m52960a(c15154d);
            C15157g c15157gM52948a = C15157g.m52948a(c15154d);
            this.f44816d = c15157gM52948a;
            this.f44818e = C5763h.m23249a(c15157gM52948a);
            C15158h c15158hM52951a = C15158h.m52951a(c15154d);
            this.f44820f = c15158hM52951a;
            this.f44822g = C5672b0.m22885a(c15158hM52951a, this.f44816d);
            this.f44823h = C5711z.m23030a(this.f44820f, this.f44816d);
            this.f44824i = C5768m.m23258a(this.f44816d);
            this.f44825j = C5678e0.m22915a(this.f44816d);
            this.f44826k = C15162l.m52963a(c15154d);
            this.f44827l = C15159i.m52954a(c15154d);
            this.f44828m = C5736n.m23161a(this.f44814c, C5702q0.m22993a(), this.f44818e, this.f44822g, this.f44823h, this.f44824i, this.f44825j, this.f44826k, this.f44827l);
            this.f44829n = C5704s.m22997a(this.f44816d);
            C5707v c5707vM23006a = C5707v.m23006a(this.f44820f, this.f44816d);
            this.f44830o = c5707vM23006a;
            C5724b c5724bM23152a = C5724b.m23152a(c5707vM23006a, C5702q0.m22993a(), this.f44818e, this.f44822g, this.f44824i, this.f44825j, this.f44823h, this.f44814c, this.f44828m, this.f44826k, this.f44827l);
            this.f44831p = c5724bM23152a;
            this.f44832q = C6079s1.m24173a(this.f44828m, this.f44829n, c5724bM23152a, this.f44814c, C6090y.m24184a());
            this.f44833r = C5961f1.m23923a(this.f44828m, this.f44829n, this.f44831p, this.f44814c, C6090y.m24184a());
            this.f44834s = C5699p.m22989a(this.f44816d);
            this.f44835t = C5691l.m22954a(this.f44816d);
            C5683h c5683hM22927a = C5683h.m22927a(this.f44816d);
            this.f44836u = c5683hM22927a;
            this.f44837v = C5731i.m23158a(this.f44834s, this.f44835t, c5683hM22927a, C5702q0.m22993a(), this.f44814c, this.f44828m, this.f44826k, this.f44827l);
            this.f44838w = C5770o.m23263a(this.f44816d);
            this.f44839x = C5686i0.m22938a(this.f44816d);
            C5695n c5695nM22969a = C5695n.m22969a(this.f44816d);
            this.f44840y = c5695nM22969a;
            this.f44841z = C5738p.m23164a(c5695nM22969a, C5702q0.m22993a(), this.f44814c, this.f44827l, this.f44828m, this.f44826k);
            this.f44784A = C5778i.m23295a(this.f44820f);
        }

        /* renamed from: v */
        public final void m52929v(C15154d c15154d) {
            this.f44785B = C6333p0.m24915a(this.f44837v, this.f44838w, this.f44839x, this.f44841z, C6298d.m24904a(), this.f44814c, this.f44784A);
            this.f44786C = C5692l0.m22957a(this.f44820f);
            C5675d c5675dM22905a = C5675d.m22905a(this.f44816d);
            this.f44787D = c5675dM22905a;
            this.f44788E = C15156f.m52945a(c15154d, c5675dM22905a);
            C5679f c5679fM22918a = C5679f.m22918a(this.f44816d);
            this.f44789F = c5679fM22918a;
            C15155e c15155eM52942a = C15155e.m52942a(c15154d, c5679fM22918a);
            this.f44790G = c15155eM52942a;
            this.f44791H = C6228n2.m24644a(this.f44786C, this.f44788E, c15155eM52942a, C6183c1.m24632a());
            this.f44792I = C5758c.m23239a(this.f44816d);
            this.f44793J = C5760e.m23243a(this.f44816d);
            this.f44794K = C5682g0.m22924a(this.f44816d);
            C5687j c5687jM22941a = C5687j.m22941a(this.f44820f, this.f44816d);
            this.f44795L = c5687jM22941a;
            C15160j c15160jM52957a = C15160j.m52957a(c15154d, this.f44794K, c5687jM22941a, this.f44828m);
            this.f44796M = c15160jM52957a;
            this.f44797N = C6450w0.m25203a(this.f44792I, this.f44793J, c15160jM52957a, this.f44786C, this.f44829n, C6370b.m25083a());
            this.f44798O = C6393c0.m25199a(this.f44792I, this.f44793J, this.f44796M, this.f44786C, this.f44829n, C6370b.m25083a());
            C5671b c5671bM22882a = C5671b.m22882a(this.f44816d);
            this.f44799P = c5671bM22882a;
            this.f44800Q = C6522w0.m25377a(c5671bM22882a, this.f44793J, this.f44829n);
            this.f44801R = C6498k0.m25372a(this.f44799P, this.f44793J, this.f44829n);
            this.f44802S = C6590n1.m25620a(this.f44792I, this.f44793J, this.f44786C, this.f44829n, this.f44796M, C6552b.m25615a());
            this.f44803T = C6604u0.m25623a(this.f44792I, this.f44793J, this.f44786C, this.f44829n, this.f44796M, C6552b.m25615a());
            C5696n0 c5696n0M22972a = C5696n0.m22972a(this.f44816d);
            this.f44804U = c5696n0M22972a;
            this.f44805V = C6657k0.m25745a(c5696n0M22972a, this.f44829n, this.f44828m, this.f44841z, this.f44814c, C6638b.m25742a());
            this.f44806W = C6637a0.m25739a(this.f44804U, this.f44829n, this.f44828m, this.f44841z, this.f44814c, C6638b.m25742a());
            this.f44807X = C6743o0.m25959a(this.f44786C, this.f44829n, C6718c.m25952a());
            C5727e c5727eM23155a = C5727e.m23155a(this.f44823h, this.f44818e, this.f44822g, this.f44824i, this.f44825j, this.f44804U, this.f44828m);
            this.f44808Y = c5727eM23155a;
            this.f44809Z = C6769p.m25969a(this.f44794K, c5727eM23155a, C5702q0.m22993a(), this.f44814c, this.f44826k, this.f44827l);
        }

        /* renamed from: w */
        public final void m52930w(C15154d c15154d) {
            this.f44811a0 = C6031w.m24166a(this.f44829n, this.f44839x, this.f44786C, this.f44808Y, this.f44831p, this.f44814c, this.f44796M, this.f44828m, C5702q0.m22993a(), this.f44826k, this.f44827l, C6001f.m24079a());
            this.f44813b0 = C6218l0.m24641a(this.f44828m, this.f44831p, this.f44790G, this.f44814c, C6189e.m24637a());
            this.f44815c0 = C6176a2.m24619a(this.f44786C, this.f44788E, C6183c1.m24632a());
            this.f44817d0 = C5918k0.m23879a(this.f44828m, this.f44831p, this.f44814c, this.f44829n, C5901c.m23875a());
            this.f44819e0 = C6142z.m24346a(this.f44796M, C6112c.m24342a(), this.f44792I, this.f44829n);
            this.f44821f0 = C6719c0.m25955a(this.f44786C, this.f44829n, C6718c.m25952a());
        }

        /* renamed from: x */
        public final BindPhoneWithEmailFreshFragment m52931x(BindPhoneWithEmailFreshFragment bindPhoneWithEmailFreshFragment) {
            AbstractC6202h0.m24640a(bindPhoneWithEmailFreshFragment, m52907T());
            return bindPhoneWithEmailFreshFragment;
        }

        /* renamed from: y */
        public final BindPhoneWithSnsFragment m52932y(BindPhoneWithSnsFragment bindPhoneWithSnsFragment) {
            AbstractC6234p1.m24647a(bindPhoneWithSnsFragment, m52907T());
            return bindPhoneWithSnsFragment;
        }

        /* renamed from: z */
        public final BindPhoneWithSnsFreshFragment m52933z(BindPhoneWithSnsFreshFragment bindPhoneWithSnsFreshFragment) {
            AbstractC6252v1.m24648a(bindPhoneWithSnsFreshFragment, m52907T());
            return bindPhoneWithSnsFreshFragment;
        }
    }

    /* renamed from: a */
    public static InterfaceC15153c.a m52886a() {
        return new a();
    }
}
