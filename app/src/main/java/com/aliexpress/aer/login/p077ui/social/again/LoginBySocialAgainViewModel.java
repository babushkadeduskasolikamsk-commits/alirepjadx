package com.aliexpress.aer.login.p077ui.social.again;

import android.content.Context;
import androidx.view.AbstractC2167p0;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6767n;
import com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0;
import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import fk.C14505a;
import fk.C14506b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import p301ik.InterfaceC15406a;
import p334ji.AbstractC17521a;

/* loaded from: classes4.dex */
public final class LoginBySocialAgainViewModel extends AbstractC17521a implements InterfaceC6767n {

    /* renamed from: i */
    public final InterfaceC5688j0 f21511i;

    /* renamed from: j */
    public final InterfaceC5703r f21512j;

    /* renamed from: k */
    public final InterfaceC6714a f21513k;

    /* renamed from: l */
    public final InterfaceC6721d0 f21514l;

    /* renamed from: m */
    public final String f21515m;

    /* renamed from: n */
    public LoginMethod.Social f21516n;

    /* renamed from: o */
    public String f21517o;

    /* renamed from: p */
    public String f21518p;

    public LoginBySocialAgainViewModel(InterfaceC5688j0 socialLocalRepository, InterfaceC5703r layoutRepository, InterfaceC6714a analytics) {
        Intrinsics.checkNotNullParameter(socialLocalRepository, "socialLocalRepository");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f21511i = socialLocalRepository;
        this.f21512j = layoutRepository;
        this.f21513k = analytics;
        this.f21514l = new LoginBySocialAgainViewModel$viewProxy$1(this);
        this.f21515m = "Relogin";
        this.f21516n = LoginMethod.Social.C5748Vk.f19761a;
        this.f21517o = "";
        analytics.mo23383i("Relogin", "Sign_In_With_Sns_Exposure");
    }

    /* renamed from: m0 */
    private final void m25928m0() {
        mo19562h().mo25854O0(InterfaceC6721d0.a.b.f21536a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginBySocialAgainViewModel$loadLayout$1(this, null), 3, null);
    }

    /* renamed from: n0 */
    public static final Unit m25929n0(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53500z(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p0 */
    public static final Unit m25930p0(InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53479A();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r0 */
    public static final Unit m25931r0(InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53482D();
        return Unit.INSTANCE;
    }

    /* renamed from: s0 */
    public static final Unit m25932s0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: u0 */
    public static final Unit m25933u0(List list, LoginMethod.Social social, C14505a c14505a, InterfaceC15406a navigator) {
        LoginErrorInfo loginErrorInfoM51050a;
        List<SnsAuthInfo> list2;
        SnsAuthInfo snsAuthInfo;
        SnsAuthInfo snsAuthInfo2;
        SnsAuthInfo snsAuthInfo3;
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        ArrayList arrayList = null;
        String str = (list == null || (snsAuthInfo3 = (SnsAuthInfo) CollectionsKt.getOrNull(list, 0)) == null) ? null : snsAuthInfo3.flowSessionId;
        String str2 = (list == null || (snsAuthInfo2 = (SnsAuthInfo) CollectionsKt.getOrNull(list, 0)) == null) ? null : snsAuthInfo2.accessToken;
        String str3 = (list == null || (snsAuthInfo = (SnsAuthInfo) CollectionsKt.getOrNull(list, 0)) == null) ? null : snsAuthInfo.snsTokenSecret;
        if (c14505a != null && (loginErrorInfoM51050a = c14505a.m51050a()) != null && (list2 = loginErrorInfoM51050a.snsAuthInfo) != null) {
            List<SnsAuthInfo> list3 = list2;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                SnsAuthInfo snsAuthInfo4 = (SnsAuthInfo) it.next();
                String userId = snsAuthInfo4.userId;
                Intrinsics.checkNotNullExpressionValue(userId, "userId");
                String firstName = snsAuthInfo4.firstName;
                Intrinsics.checkNotNullExpressionValue(firstName, "firstName");
                String lastName = snsAuthInfo4.lastName;
                Intrinsics.checkNotNullExpressionValue(lastName, "lastName");
                String str4 = snsAuthInfo4.avatarUrl;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = snsAuthInfo4.email;
                String str6 = snsAuthInfo4.loginType;
                String str7 = str6 == null ? "" : str6;
                Iterator it2 = it;
                String str8 = snsAuthInfo4.createdAt;
                String str9 = str8 != null ? str8 : "";
                List<String> listEmptyList = snsAuthInfo4.imageUrls;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                arrayList.add(new AccountUiModel(userId, firstName, lastName, str4, str5, null, str7, new AccountUiModel.LastOrderUiModel(str9, listEmptyList)));
                it = it2;
            }
        }
        InterfaceC15406a.a.m53502b(navigator, null, str, social, str2, str3, arrayList, 1, null);
        return Unit.INSTANCE;
    }

    /* renamed from: v0 */
    public static final Unit m25934v0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: D */
    public void mo24029D(final String restoreLink, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(restoreLink, "restoreLink");
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21513k.mo24629l("", method, null, "Account blocked");
        mo19562h().setLoading(false);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainViewModel.m25929n0(restoreLink, (InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: F */
    public void mo24030F(final C14505a c14505a, final LoginMethod.Social method) {
        LoginErrorInfo loginErrorInfoM51050a;
        Intrinsics.checkNotNullParameter(method, "method");
        mo19562h().setLoading(false);
        final List<SnsAuthInfo> list = (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a.snsAuthInfo;
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainViewModel.m25933u0(list, method, c14505a, (InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: a */
    public void mo24037a() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainViewModel.m25934v0((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: b */
    public void mo24038b() {
        mo19562h().setLoading(true);
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public InterfaceC6721d0 mo19562h() {
        return this.f21514l;
    }

    /* renamed from: l0 */
    public final void m25936l0(LoginMethod.Social socialLoginMethod, String str, String str2, String analyticsPage, Context context) {
        Intrinsics.checkNotNullParameter(socialLoginMethod, "socialLoginMethod");
        Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f21516n = socialLoginMethod;
        if (str == null) {
            str = "";
        }
        this.f21517o = str;
        this.f21518p = str2;
        mo19562h().mo25856f(str2);
        this.f21513k.mo25950k(analyticsPage, context);
        m25928m0();
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: n */
    public void mo24046n(LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21513k.mo24629l("", method, null, "User cancelled sns flow");
        mo19562h().setLoading(false);
    }

    /* renamed from: o0 */
    public final void m25937o0() {
        this.f21513k.mo25949a();
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainViewModel.m25930p0((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: p */
    public void mo24050p(C14505a c14505a, LoginMethod.Social method) {
        LoginErrorInfo loginErrorInfoM51050a;
        Intrinsics.checkNotNullParameter(method, "method");
        InterfaceC6714a interfaceC6714a = this.f21513k;
        String str = null;
        Boolean boolM51051b = c14505a != null ? c14505a.m51051b() : null;
        if (c14505a != null && (loginErrorInfoM51050a = c14505a.m51050a()) != null) {
            str = loginErrorInfoM51050a.err_msg;
        }
        interfaceC6714a.mo24629l("", method, boolM51051b, str);
        mo19562h().setLoading(false);
        mo19562h().mo25858m().invoke();
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: q */
    public void mo24051q(C14506b c14506b, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f21513k.mo25081F("", method, c14506b != null ? c14506b.m51053b() : null);
        this.f21511i.mo22944a(method);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainViewModel.m25932s0((InterfaceC15406a) obj);
            }
        });
        mo19562h().setLoading(false);
    }

    /* renamed from: q0 */
    public final void m25938q0(LoginFlow flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.f21513k.mo23425C(this.f21515m, flow);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainViewModel.m25931r0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: t0 */
    public final void m25939t0() {
        mo19562h().setLoading(true);
        this.f21513k.mo25951v(AbstractC5773e.m23273d(this.f21516n), null);
        mo19562h().mo23992K0().invoke(this.f21516n, null, Boolean.FALSE);
    }

    /* renamed from: w0 */
    public final void m25940w0() {
        m25928m0();
    }
}
