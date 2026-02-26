package com.aliexpress.aer.login.p077ui.social;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import androidx.view.C2141c0;
import androidx.view.LiveData;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.login.data.repositories.InterfaceC5680f0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess;
import com.aliexpress.aer.login.domain.LoginBySnsUseCase;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import fk.C14505a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import mk.C19186a;
import mk.C19187b;
import mk.C19188c;

/* loaded from: classes4.dex */
public final class LoginBySocialViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final InterfaceC5680f0 f21455d;

    /* renamed from: e */
    public final LoginBySnsUseCase f21456e;

    /* renamed from: f */
    public final InterfaceC5698o0 f21457f;

    /* renamed from: g */
    public final C5786a f21458g;

    /* renamed from: h */
    public final SetupAuthorizedUserAdultInfoUseCase f21459h;

    /* renamed from: i */
    public final ExecuteOnAuthSuccess f21460i;

    /* renamed from: j */
    public ProcessStateRequestBody.ProcessType f21461j;

    /* renamed from: k */
    public String f21462k;

    /* renamed from: l */
    public BaseSnsUserInfo f21463l;

    /* renamed from: m */
    public C2141c0 f21464m;

    /* renamed from: n */
    public C2141c0 f21465n;

    /* renamed from: o */
    public C2141c0 f21466o;

    public LoginBySocialViewModel(InterfaceC5680f0 preCheckRepository, LoginBySnsUseCase loginBySnsUseCase, InterfaceC5698o0 userAuthInfoRepository, C5786a saveLocalUserDataUseCase, SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, ExecuteOnAuthSuccess executeOnAuthSuccess) {
        Intrinsics.checkNotNullParameter(preCheckRepository, "preCheckRepository");
        Intrinsics.checkNotNullParameter(loginBySnsUseCase, "loginBySnsUseCase");
        Intrinsics.checkNotNullParameter(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(setupAuthorizedUserAdultInfoUseCase, "setupAuthorizedUserAdultInfoUseCase");
        Intrinsics.checkNotNullParameter(executeOnAuthSuccess, "executeOnAuthSuccess");
        this.f21455d = preCheckRepository;
        this.f21456e = loginBySnsUseCase;
        this.f21457f = userAuthInfoRepository;
        this.f21458g = saveLocalUserDataUseCase;
        this.f21459h = setupAuthorizedUserAdultInfoUseCase;
        this.f21460i = executeOnAuthSuccess;
        this.f21463l = new BaseSnsUserInfo();
        this.f21464m = new C2141c0();
        this.f21465n = new C2141c0();
        this.f21466o = new C2141c0();
    }

    /* renamed from: b0 */
    public static /* synthetic */ void m25819b0(LoginBySocialViewModel loginBySocialViewModel, Integer num, String str, String str2, List list, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = null;
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        if ((i11 & 8) != 0) {
            list = null;
        }
        if ((i11 & 16) != 0) {
            bool = null;
        }
        loginBySocialViewModel.m25824a0(num, str, str2, list, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public final Object m25820c0(LoginBySnsUseCase.AbstractC5715a abstractC5715a, Continuation continuation) {
        if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.g) {
            Object objM25825d0 = m25825d0((LoginBySnsUseCase.AbstractC5715a.g) abstractC5715a, continuation);
            return objM25825d0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM25825d0 : Unit.INSTANCE;
        }
        if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.b.a) {
            LoginBySnsUseCase.AbstractC5715a.b.a aVar = (LoginBySnsUseCase.AbstractC5715a.b.a) abstractC5715a;
            m25819b0(this, Boxing.boxInt(aVar.m23067b()), aVar.mo23066a(), null, null, Boxing.boxBoolean(true), 12, null);
        } else if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.b.C23613b) {
            LoginBySnsUseCase.AbstractC5715a.b.C23613b c23613b = (LoginBySnsUseCase.AbstractC5715a.b.C23613b) abstractC5715a;
            m25819b0(this, Boxing.boxInt(c23613b.m23068b()), c23613b.mo23066a(), null, null, Boxing.boxBoolean(true), 12, null);
        } else if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.b.d) {
            LoginBySnsUseCase.AbstractC5715a.b.d dVar = (LoginBySnsUseCase.AbstractC5715a.b.d) abstractC5715a;
            m25824a0(Boxing.boxInt(1008), dVar.mo23066a(), dVar.m23070c(), dVar.m23069b(), Boxing.boxBoolean(true));
        } else if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.b.e) {
            LoginBySnsUseCase.AbstractC5715a.b.e eVar = (LoginBySnsUseCase.AbstractC5715a.b.e) abstractC5715a;
            m25819b0(this, Boxing.boxInt(eVar.m23071b()), eVar.mo23066a(), null, null, null, 28, null);
        } else if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.f) {
            LoginBySnsUseCase.AbstractC5715a.f fVar = (LoginBySnsUseCase.AbstractC5715a.f) abstractC5715a;
            m25819b0(this, fVar.m23074a(), fVar.m23075b(), null, null, null, 28, null);
        } else if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.a) {
            LoginBySnsUseCase.AbstractC5715a.a aVar2 = (LoginBySnsUseCase.AbstractC5715a.a) abstractC5715a;
            if (aVar2.mo23065a() != null) {
                this.f21465n.mo10283o(aVar2.mo23065a());
            } else {
                m25819b0(this, null, null, null, null, null, 31, null);
            }
        } else if (abstractC5715a instanceof LoginBySnsUseCase.AbstractC5715a.b.c) {
            m25819b0(this, Boxing.boxInt(1009), null, null, null, null, 30, null);
        } else {
            m25819b0(this, null, null, null, null, null, 31, null);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: X */
    public final LiveData m25821X() {
        return this.f21464m;
    }

    /* renamed from: Y */
    public final LiveData m25822Y() {
        return this.f21465n;
    }

    /* renamed from: Z */
    public final LiveData m25823Z() {
        return this.f21466o;
    }

    /* renamed from: a0 */
    public final void m25824a0(Integer num, String str, String str2, List list, Boolean bool) {
        List<SnsAuthInfo> listEmptyList;
        LoginErrorInfo loginErrorInfo = new LoginErrorInfo();
        loginErrorInfo.err_code = num != null ? num.intValue() : 400;
        loginErrorInfo.err_msg = str;
        if (list != null) {
            List<C19186a> list2 = list;
            listEmptyList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (C19186a c19186a : list2) {
                SnsAuthInfo snsAuthInfo = new SnsAuthInfo();
                snsAuthInfo.flowSessionId = str2;
                snsAuthInfo.userId = String.valueOf(c19186a.m61494a());
                BaseSnsUserInfo baseSnsUserInfo = this.f21463l;
                snsAuthInfo.accessToken = baseSnsUserInfo.accessToken;
                snsAuthInfo.snsTokenSecret = baseSnsUserInfo.snsTokenSecret;
                snsAuthInfo.email = c19186a.m61496c();
                C19188c c19188cM61501h = c19186a.m61501h();
                List<String> listM61503b = null;
                snsAuthInfo.countryCode = c19188cM61501h != null ? c19188cM61501h.m61504a() : null;
                C19188c c19188cM61501h2 = c19186a.m61501h();
                snsAuthInfo.number = c19188cM61501h2 != null ? c19188cM61501h2.m61506c() : null;
                C19188c c19188cM61501h3 = c19186a.m61501h();
                snsAuthInfo.formattedPhone = c19188cM61501h3 != null ? c19188cM61501h3.m61505b() : null;
                snsAuthInfo.loginType = c19186a.m61500g();
                snsAuthInfo.firstName = c19186a.m61497d();
                snsAuthInfo.lastName = c19186a.m61498e();
                snsAuthInfo.avatarUrl = c19186a.m61495b();
                C19187b c19187bM61499f = c19186a.m61499f();
                snsAuthInfo.createdAt = c19187bM61499f != null ? c19187bM61499f.m61502a() : null;
                C19187b c19187bM61499f2 = c19186a.m61499f();
                if (c19187bM61499f2 != null) {
                    listM61503b = c19187bM61499f2.m61503b();
                }
                snsAuthInfo.imageUrls = listM61503b;
                listEmptyList.add(snsAuthInfo);
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        loginErrorInfo.snsAuthInfo = listEmptyList;
        this.f21464m.mo10283o(new C14505a(loginErrorInfo, bool));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m25825d0(com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a.g r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel.m25825d0(com.aliexpress.aer.login.domain.LoginBySnsUseCase$a$g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: e0 */
    public final void m25826e0(ProcessStateRequestBody.ProcessType processType, String snsAuthType) {
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(snsAuthType, "snsAuthType");
        this.f21461j = processType;
        this.f21462k = snsAuthType;
    }

    /* renamed from: f0 */
    public final void m25827f0(BaseSnsUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.f21463l = userInfo;
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginBySocialViewModel$onGetSnsAuthInfoSuccess$1(this, userInfo, null), 3, null);
    }

    /* renamed from: g0 */
    public final void m25828g0(String flowSessionId) {
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginBySocialViewModel$register$1(this, flowSessionId, null), 3, null);
    }

    /* renamed from: h0 */
    public final void m25829h0(BaseSnsUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.f21463l = userInfo;
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginBySocialViewModel$verifyBySns$1(this, userInfo, null), 3, null);
    }
}
