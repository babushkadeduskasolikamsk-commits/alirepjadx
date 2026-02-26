package com.aliexpress.aer.login.p077ui.loginUnified;

import androidx.view.AbstractC2167p0;
import cl.AbstractC3707a;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.p077ui.AbstractC6455n;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6763j;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6767n;
import com.aliexpress.aer.login.tools.AbstractC5751b;
import com.aliexpress.aer.login.tools.EntrySource;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.data.models.LoginConfig;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannelKt;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.dto.VerificationChannelKt;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import fk.C14505a;
import fk.C14506b;
import gl.AbstractC14918a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import p191el.C14269b;
import p301ik.InterfaceC15406a;
import p334ji.AbstractC17521a;
import pk.AbstractC20239j;
import pk.AbstractC20241l;
import pk.AbstractC20244o;

/* loaded from: classes4.dex */
public final class LoginUnifiedViewModel extends AbstractC17521a implements InterfaceC6767n {

    /* renamed from: i */
    public final InterfaceC5757b f20935i;

    /* renamed from: j */
    public final InterfaceC5759d f20936j;

    /* renamed from: k */
    public final PhoneInitUseCase f20937k;

    /* renamed from: l */
    public final InterfaceC5688j0 f20938l;

    /* renamed from: m */
    public final InterfaceC5703r f20939m;

    /* renamed from: n */
    public final InterfaceC6366a f20940n;

    /* renamed from: o */
    public final LoginUnifiedView f20941o;

    /* renamed from: p */
    public final String f20942p;

    /* renamed from: q */
    public List f20943q;

    /* renamed from: r */
    public AbstractC20244o f20944r;

    /* renamed from: s */
    public String f20945s;

    /* renamed from: t */
    public final Map f20946t;

    /* renamed from: u */
    public C5674c0 f20947u;

    /* renamed from: v */
    public LoginConfig f20948v;

    /* renamed from: w */
    public List f20949w;

    /* renamed from: com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedViewModel$a */
    public interface InterfaceC6366a extends InterfaceC6763j {
        /* renamed from: H */
        void mo25056H(AbstractC6455n abstractC6455n, VerificationChannel verificationChannel, Boolean bool);

        /* renamed from: O */
        void mo25057O();

        /* renamed from: b */
        void mo25058b();

        /* renamed from: g */
        void mo25059g();

        /* renamed from: p */
        void mo25060p();

        /* renamed from: t */
        void mo25061t();

        /* renamed from: x */
        void mo25062x();
    }

    public LoginUnifiedViewModel(InterfaceC5757b getPhoneMasksRepository, InterfaceC5759d loginConfigRepository, PhoneInitUseCase phoneInitUseCase, InterfaceC5688j0 socialLocalRepository, InterfaceC5703r layoutRepository, InterfaceC6366a analytics) {
        Intrinsics.checkNotNullParameter(getPhoneMasksRepository, "getPhoneMasksRepository");
        Intrinsics.checkNotNullParameter(loginConfigRepository, "loginConfigRepository");
        Intrinsics.checkNotNullParameter(phoneInitUseCase, "phoneInitUseCase");
        Intrinsics.checkNotNullParameter(socialLocalRepository, "socialLocalRepository");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20935i = getPhoneMasksRepository;
        this.f20936j = loginConfigRepository;
        this.f20937k = phoneInitUseCase;
        this.f20938l = socialLocalRepository;
        this.f20939m = layoutRepository;
        this.f20940n = analytics;
        this.f20941o = new LoginUnifiedViewModel$viewProxy$1(this);
        this.f20942p = "Page_Login";
        this.f20943q = CollectionsKt.emptyList();
        this.f20944r = new AbstractC20244o.a(null, 1, null);
        this.f20945s = "";
        this.f20946t = new LinkedHashMap();
        this.f20949w = CollectionsKt.emptyList();
        analytics.mo25059g();
        m25037H0();
    }

    /* renamed from: A0 */
    private final ConfirmCodeParams m24995A0(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        return new ConfirmCodeParams(phone, bVar.m23088e(), bVar.m23089f(), VerificationChannelKt.mapToLoginVerificationChannel(bVar.m23087d()), bVar.m23086c(), EntrySource.LOGIN, bVar.m23084a(), null, null, 384, null);
    }

    /* renamed from: B0 */
    private final void m24996B0(Credential.Phone phone) {
        mo19562h().mo24983d0(LoginUnifiedView.ScreenContentState.LOADING);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginUnifiedViewModel$executePhoneInit$1(this, phone, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E0 */
    public final void m24997E0(PhoneInitUseCase.AbstractC5717a.a aVar) {
        if ((aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.C23615a) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.c) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.c)) {
            mo19562h().getShowToastError().invoke(new LoginUnifiedView.AbstractC6365a.a(aVar.mo23083a()));
            return;
        }
        if (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.b) {
            mo19562h().getShowNoNetwork().invoke();
            return;
        }
        if ((aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.b) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.e)) {
            mo19562h().getSetInputError().invoke(new AbstractC3707a.b(((PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a) aVar).mo23083a()));
        } else {
            if (!(aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.d)) {
                throw new NoWhenBranchMatchedException();
            }
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.e0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginUnifiedViewModel.m24998F0((InterfaceC15406a) obj);
                }
            });
        }
    }

    /* renamed from: F0 */
    public static final Unit m24998F0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G0 */
    public final void m24999G0(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        this.f20946t.put(phone.getPhoneInfo().getPhoneNumber(), bVar);
        C14269b.f42110a.m50358c(phone.getPhoneInfo().getPhoneNumber(), bVar.m23086c());
        m25000K0(m24995A0(bVar, phone));
    }

    /* renamed from: K0 */
    private final void m25000K0(final ConfirmCodeParams confirmCodeParams) {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.c0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel.m25001L0(confirmCodeParams, (InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: L0 */
    public static final Unit m25001L0(ConfirmCodeParams confirmCodeParams, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53498w(confirmCodeParams);
        return Unit.INSTANCE;
    }

    /* renamed from: M0 */
    public static final Unit m25002M0(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53500z(str);
        return Unit.INSTANCE;
    }

    /* renamed from: Q0 */
    public static final Unit m25003Q0(AbstractC20244o abstractC20244o, LoginUnifiedViewModel loginUnifiedViewModel, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        InterfaceC15406a.a.m53501a(navigator, new Credential.Email(((AbstractC20244o.a) abstractC20244o).m64796b(), loginUnifiedViewModel.f20945s), false, 2, null);
        return Unit.INSTANCE;
    }

    /* renamed from: S0 */
    public static final Unit m25004S0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53479A();
        return Unit.INSTANCE;
    }

    /* renamed from: W0 */
    public static final Unit m25005W0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53499x();
        return Unit.INSTANCE;
    }

    /* renamed from: Y0 */
    public static final Unit m25006Y0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53485H();
        return Unit.INSTANCE;
    }

    /* renamed from: Z0 */
    public static final Unit m25007Z0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: a1 */
    public static final Unit m25008a1(List list, LoginMethod.Social social, C14505a c14505a, InterfaceC15406a navigator) {
        String str;
        List listEmptyList;
        LoginErrorInfo loginErrorInfoM51050a;
        List<SnsAuthInfo> list2;
        String str2;
        Iterator it;
        String str3;
        AccountUiModel.Phone phone;
        SnsAuthInfo snsAuthInfo;
        SnsAuthInfo snsAuthInfo2;
        SnsAuthInfo snsAuthInfo3;
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        String str4 = (list == null || (snsAuthInfo3 = (SnsAuthInfo) CollectionsKt.getOrNull(list, 0)) == null) ? null : snsAuthInfo3.flowSessionId;
        String str5 = (list == null || (snsAuthInfo2 = (SnsAuthInfo) CollectionsKt.getOrNull(list, 0)) == null) ? null : snsAuthInfo2.accessToken;
        String str6 = (list == null || (snsAuthInfo = (SnsAuthInfo) CollectionsKt.getOrNull(list, 0)) == null) ? null : snsAuthInfo.snsTokenSecret;
        if (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null || (list2 = loginErrorInfoM51050a.snsAuthInfo) == null) {
            str = str4;
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<SnsAuthInfo> list3 = list2;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                SnsAuthInfo snsAuthInfo4 = (SnsAuthInfo) it2.next();
                String userId = snsAuthInfo4.userId;
                Intrinsics.checkNotNullExpressionValue(userId, "userId");
                String firstName = snsAuthInfo4.firstName;
                Intrinsics.checkNotNullExpressionValue(firstName, "firstName");
                String lastName = snsAuthInfo4.lastName;
                Intrinsics.checkNotNullExpressionValue(lastName, "lastName");
                String str7 = snsAuthInfo4.avatarUrl;
                if (str7 == null) {
                    str7 = "";
                    str2 = str7;
                } else {
                    str2 = "";
                }
                String str8 = snsAuthInfo4.email;
                if (snsAuthInfo4.formattedPhone != null) {
                    String str9 = snsAuthInfo4.countryCode;
                    it = it2;
                    String str10 = snsAuthInfo4.number;
                    String formattedPhone = snsAuthInfo4.formattedPhone;
                    str3 = str4;
                    Intrinsics.checkNotNullExpressionValue(formattedPhone, "formattedPhone");
                    phone = new AccountUiModel.Phone(str9, str10, formattedPhone);
                } else {
                    it = it2;
                    str3 = str4;
                    phone = null;
                }
                String str11 = snsAuthInfo4.loginType;
                if (str11 == null) {
                    str11 = str2;
                }
                String str12 = snsAuthInfo4.createdAt;
                if (str12 != null) {
                    str2 = str12;
                }
                List<String> listEmptyList2 = snsAuthInfo4.imageUrls;
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                listEmptyList.add(new AccountUiModel(userId, firstName, lastName, str7, str8, phone, str11, new AccountUiModel.LastOrderUiModel(str2, listEmptyList2)));
                it2 = it;
                str4 = str3;
            }
            str = str4;
        }
        InterfaceC15406a.a.m53502b(navigator, null, str, social, str5, str6, listEmptyList, 1, null);
        return Unit.INSTANCE;
    }

    /* renamed from: b1 */
    public static final Unit m25010b1(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: f1 */
    public static final Unit m25015f1(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53486d();
        return Unit.INSTANCE;
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public LoginUnifiedView mo19562h() {
        return this.f20941o;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: D */
    public void mo24029D(final String restoreLink, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(restoreLink, "restoreLink");
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20940n.mo24629l("", method, null, "Account blocked");
        mo19562h().mo24983d0(LoginUnifiedView.ScreenContentState.SUCCESS);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel.m25002M0(restoreLink, (InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: F */
    public void mo24030F(final C14505a c14505a, final LoginMethod.Social method) {
        LoginErrorInfo loginErrorInfoM51050a;
        Intrinsics.checkNotNullParameter(method, "method");
        mo19562h().mo24983d0(LoginUnifiedView.ScreenContentState.SUCCESS);
        final List<SnsAuthInfo> list = (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a.snsAuthInfo;
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel.m25008a1(list, method, c14505a, (InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: H0 */
    public final void m25037H0() {
        mo19562h().mo24983d0(LoginUnifiedView.ScreenContentState.LOADING);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginUnifiedViewModel$loadData$1(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: I0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25038I0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel$loadLoginConfig$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedViewModel$loadLoginConfig$1 r0 = (com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel$loadLoginConfig$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedViewModel$loadLoginConfig$1 r0 = new com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedViewModel$loadLoginConfig$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.aliexpress.aer.login.tools.data.repositories.d r5 = r4.f20936j
            r0.label = r3
            java.lang.Object r5 = r5.mo23223a(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.aliexpress.aer.login.tools.data.repositories.d$a r5 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d.a) r5
            boolean r0 = r5 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d.a.b
            if (r0 == 0) goto L4c
            com.aliexpress.aer.login.tools.data.repositories.d$a$b r5 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d.a.b) r5
            com.aliexpress.aer.login.tools.data.models.LoginConfig r5 = r5.m23242a()
            return r5
        L4c:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel.m25038I0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: J0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25039J0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel$loadPhoneMasks$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedViewModel$loadPhoneMasks$1 r0 = (com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel$loadPhoneMasks$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedViewModel$loadPhoneMasks$1 r0 = new com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedViewModel$loadPhoneMasks$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.aliexpress.aer.login.tools.data.repositories.b r5 = r4.f20935i
            r0.label = r3
            java.lang.Object r5 = r5.mo23222a(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.aliexpress.aer.login.tools.data.repositories.b$a r5 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a) r5
            boolean r0 = r5 instanceof com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a.b
            if (r0 == 0) goto L4c
            com.aliexpress.aer.login.tools.data.repositories.b$a$b r5 = (com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a.b) r5
            java.util.List r5 = r5.m23238a()
            return r5
        L4c:
            com.aliexpress.aer.login.tools.data.repositories.b$a$a r0 = com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a.C23631a.f19781a
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r5 == 0) goto L59
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            return r5
        L59:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel.m25039J0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: N0 */
    public final void m25040N0() {
        this.f20940n.mo25062x();
    }

    /* renamed from: O0 */
    public final void m25041O0() {
        this.f20940n.mo25061t();
    }

    /* renamed from: P0 */
    public final void m25042P0() {
        final AbstractC20244o abstractC20244o = this.f20944r;
        if (m25055k1(abstractC20244o)) {
            if (abstractC20244o instanceof AbstractC20244o.b) {
                m25054j1((AbstractC20244o.b) abstractC20244o);
            } else {
                if (!(abstractC20244o instanceof AbstractC20244o.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.f20940n.mo25056H(AbstractC6455n.a.f21074b, VerificationChannel.EMAIL, null);
                mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.m0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginUnifiedViewModel.m25003Q0(abstractC20244o, this, (InterfaceC15406a) obj);
                    }
                });
            }
        }
    }

    /* renamed from: R0 */
    public final void m25043R0() {
        this.f20940n.mo25057O();
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel.m25004S0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: T0 */
    public final void m25044T0(AbstractC20244o credentialInput) {
        Intrinsics.checkNotNullParameter(credentialInput, "credentialInput");
        this.f20944r = credentialInput;
        mo19562h().getSetInputError().invoke(null);
        if (credentialInput instanceof AbstractC20244o.a) {
            mo19562h().mo24987n(AbstractC14918a.m52280a(((AbstractC20244o.a) credentialInput).m64796b(), this.f20943q));
        }
    }

    /* renamed from: U0 */
    public final void m25045U0() {
        this.f20940n.mo25060p();
    }

    /* renamed from: V0 */
    public final void m25046V0() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel.m25005W0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: X0 */
    public final void m25047X0() {
        this.f20940n.mo25058b();
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel.m25006Y0((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: a */
    public void mo24037a() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel.m25010b1((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: b */
    public void mo24038b() {
        mo19562h().mo24983d0(LoginUnifiedView.ScreenContentState.LOADING);
    }

    /* renamed from: c1 */
    public final void m25048c1(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        if (this.f20944r instanceof AbstractC20244o.a) {
            this.f20945s = password;
        }
    }

    /* renamed from: d1 */
    public final void m25049d1() {
        m25037H0();
    }

    /* renamed from: e1 */
    public final void m25050e1() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel.m25015f1((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: g1 */
    public final void m25051g1(List list) {
        if (Intrinsics.areEqual(this.f20949w, list)) {
            return;
        }
        this.f20949w = list;
        mo19562h().getApplyPhoneMasks().invoke(list);
    }

    /* renamed from: h1 */
    public final void m25052h1(LoginConfig loginConfig, C5674c0 c5674c0, List list) {
        if (loginConfig != null) {
            mo19562h().getApplySnsList().invoke(loginConfig.getSnsConfig());
            this.f20943q = loginConfig.getPopularEmailDomains();
        }
        if (c5674c0 != null) {
            mo19562h().getApplyLayout().invoke(c5674c0);
        }
        mo19562h().mo24983d0((loginConfig == null || c5674c0 == null || list.isEmpty()) ? LoginUnifiedView.ScreenContentState.ERROR : LoginUnifiedView.ScreenContentState.SUCCESS);
    }

    /* renamed from: i1 */
    public final void m25053i1(PhoneInitUseCase.AbstractC5717a abstractC5717a) {
        if (!(abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.b)) {
            if (!(abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f20940n.mo25056H(AbstractC6455n.b.f21075b, null, null);
        } else {
            InterfaceC6366a interfaceC6366a = this.f20940n;
            AbstractC6455n.b bVar = AbstractC6455n.b.f21075b;
            LoginVerificationChannel verificationChannel = ((PhoneInitUseCase.AbstractC5717a.b) abstractC5717a).m23085b().getVerificationChannel();
            interfaceC6366a.mo25056H(bVar, verificationChannel != null ? LoginVerificationChannelKt.toVerificationChannel(verificationChannel) : null, Boolean.TRUE);
        }
    }

    /* renamed from: j1 */
    public final void m25054j1(AbstractC20244o.b bVar) {
        PhoneMask phoneMaskM64779a;
        Pair pairM64791a = AbstractC20241l.m64791a(bVar.m64798c(), bVar.m64797b());
        String str = (String) pairM64791a.component1();
        String str2 = (String) pairM64791a.component2();
        if (str == null || (phoneMaskM64779a = AbstractC20239j.m64779a(this.f20949w, str)) == null) {
            return;
        }
        Credential.Phone.PhoneInfo phoneInfo = new Credential.Phone.PhoneInfo(str, str2);
        Credential.Phone phone = new Credential.Phone(phoneInfo, phoneMaskM64779a.m23298a(phoneInfo.getPhoneNumber()));
        PhoneInitUseCase.AbstractC5717a.b bVar2 = (PhoneInitUseCase.AbstractC5717a.b) this.f20946t.get(phoneInfo.getPhoneNumber());
        if (bVar2 == null || !C14269b.f42110a.m50357b(phoneInfo.getPhoneNumber())) {
            m24996B0(phone);
        } else {
            m25000K0(m24995A0(bVar2, phone));
        }
    }

    /* renamed from: k1 */
    public final boolean m25055k1(AbstractC20244o abstractC20244o) {
        if (StringsKt.isBlank(abstractC20244o.m64795a())) {
            mo19562h().getSetInputError().invoke(AbstractC3707a.a.f12635a);
            return false;
        }
        AbstractC3707a abstractC3707a = null;
        if (abstractC20244o instanceof AbstractC20244o.a) {
            if (!AbstractC5751b.m23197a(((AbstractC20244o.a) abstractC20244o).m64796b())) {
                abstractC3707a = AbstractC3707a.c.f12637a;
            }
        } else {
            if (!(abstractC20244o instanceof AbstractC20244o.b)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC20244o.b bVar = (AbstractC20244o.b) abstractC20244o;
            if (bVar.m64797b().m23301d(bVar.m64798c())) {
                abstractC3707a = AbstractC3707a.a.f12635a;
            } else if (!bVar.m64797b().m23302e(bVar.m64798c())) {
                abstractC3707a = AbstractC3707a.c.f12637a;
            }
        }
        mo19562h().getSetInputError().invoke(abstractC3707a);
        return abstractC3707a == null;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: n */
    public void mo24046n(LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20940n.mo24629l("", method, null, "User cancelled sns flow");
        mo19562h().mo24983d0(LoginUnifiedView.ScreenContentState.SUCCESS);
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: p */
    public void mo24050p(C14505a c14505a, LoginMethod.Social method) {
        LoginErrorInfo loginErrorInfoM51050a;
        LoginErrorInfo loginErrorInfoM51050a2;
        Intrinsics.checkNotNullParameter(method, "method");
        String str = null;
        this.f20940n.mo24629l("", method, c14505a != null ? c14505a.m51051b() : null, (c14505a == null || (loginErrorInfoM51050a2 = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a2.err_msg);
        mo19562h().mo24983d0(LoginUnifiedView.ScreenContentState.SUCCESS);
        Function1 function1Mo24982d = mo19562h().getShowToastError();
        if (c14505a != null && (loginErrorInfoM51050a = c14505a.m51050a()) != null) {
            str = loginErrorInfoM51050a.err_msg;
        }
        function1Mo24982d.invoke(new LoginUnifiedView.AbstractC6365a.a(str));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: q */
    public void mo24051q(C14506b c14506b, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20938l.mo22944a(method);
        this.f20940n.mo25081F("", method, c14506b != null ? c14506b.m51053b() : null);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel.m25007Z0((InterfaceC15406a) obj);
            }
        });
        mo19562h().mo24983d0(LoginUnifiedView.ScreenContentState.SUCCESS);
    }
}
