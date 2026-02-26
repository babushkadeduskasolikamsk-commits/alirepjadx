package com.aliexpress.aer.login.p077ui.loginByPhone;

import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.core.utils.summer.InterfaceC5308f;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.domain.RequestCodeUseCase;
import com.aliexpress.aer.login.p077ui.AbstractC6527r;
import com.aliexpress.aer.login.p077ui.InterfaceC6457p;
import com.aliexpress.aer.login.tools.EntrySource;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.VerificationChannelKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import p191el.C14269b;
import p301ik.InterfaceC15406a;
import p334ji.AbstractC17521a;

/* loaded from: classes4.dex */
public abstract class BaseLoginByPhoneViewModel extends AbstractC17521a {

    /* renamed from: i */
    public final RequestCodeUseCase f20439i;

    /* renamed from: j */
    public final PhoneInitUseCase f20440j;

    /* renamed from: k */
    public final InterfaceC6097a f20441k;

    /* renamed from: l */
    public final String f20442l;

    /* renamed from: m */
    public final ProcessStateRequestBody.ProcessType f20443m;

    /* renamed from: n */
    public Map f20444n;

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.BaseLoginByPhoneViewModel$a */
    public abstract class AbstractC6094a implements InterfaceC5308f, InterfaceC6457p {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC5308f f20445a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6457p f20446b;

        public AbstractC6094a() {
            this.f20445a = LoadingViewKt.m21584b(BaseLoginByPhoneViewModel.this, false, 1, null);
            this.f20446b = AbstractC6527r.m25380a(BaseLoginByPhoneViewModel.this);
        }

        @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
        public Function1 getExecuteNavigation() {
            return this.f20446b.getExecuteNavigation();
        }

        @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
        /* renamed from: p */
        public boolean mo19547p() {
            return this.f20445a.mo19547p();
        }

        @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
        public void setLoading(boolean z11) {
            this.f20445a.setLoading(z11);
        }
    }

    public BaseLoginByPhoneViewModel(RequestCodeUseCase requestCodeUseCase, PhoneInitUseCase phoneInitUseCase, InterfaceC6097a analytics, String analyticsPage) {
        Intrinsics.checkNotNullParameter(requestCodeUseCase, "requestCodeUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
        this.f20439i = requestCodeUseCase;
        this.f20440j = phoneInitUseCase;
        this.f20441k = analytics;
        this.f20442l = analyticsPage;
        this.f20443m = ProcessStateRequestBody.ProcessType.LOGIN_BY_PHONE;
        this.f20444n = new LinkedHashMap();
        analytics.mo23383i(analyticsPage, "Sign_In_With_Sms_Code_Exposure");
    }

    /* renamed from: l0 */
    private final void m24211l0(PhoneInitUseCase.AbstractC5717a.a aVar) {
        if ((aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.C23615a) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.c) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.b) || (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.e)) {
            mo24222q0(((PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a) aVar).mo23083a());
            return;
        }
        if (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.c) {
            mo24224s0();
        } else if (aVar instanceof PhoneInitUseCase.AbstractC5717a.a.b) {
            mo24223r0();
        } else {
            if (!(aVar instanceof PhoneInitUseCase.AbstractC5717a.a.AbstractC23614a.d)) {
                throw new NoWhenBranchMatchedException();
            }
            ((InterfaceC6457p) mo19562h()).getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseLoginByPhoneViewModel.m24212m0((InterfaceC15406a) obj);
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final Unit m24212m0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: p0 */
    public static final Unit m24213p0(ConfirmCodeParams confirmCodeParams, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53498w(confirmCodeParams);
        return Unit.INSTANCE;
    }

    /* renamed from: f0 */
    public final ConfirmCodeParams m24214f0(PhoneInitUseCase.AbstractC5717a.b bVar, Credential.Phone phone) {
        return new ConfirmCodeParams(phone, bVar.m23088e(), bVar.m23089f(), VerificationChannelKt.mapToLoginVerificationChannel(bVar.m23087d()), bVar.m23086c(), EntrySource.LOGIN, bVar.m23084a(), null, null, 384, null);
    }

    /* renamed from: g0 */
    public final void m24215g0(PhoneInitUseCase.AbstractC5717a abstractC5717a) {
        if (abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.b) {
            m24220n0((PhoneInitUseCase.AbstractC5717a.b) abstractC5717a);
        } else {
            if (!(abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            m24211l0((PhoneInitUseCase.AbstractC5717a.a) abstractC5717a);
        }
    }

    /* renamed from: h0 */
    public final void m24216h0() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BaseLoginByPhoneViewModel$executeRequestCode$1(this, null), 3, null);
    }

    /* renamed from: i0 */
    public final String m24217i0() {
        return this.f20442l;
    }

    /* renamed from: j0 */
    public abstract Credential.Phone mo24218j0();

    /* renamed from: k0 */
    public abstract ProcessStateRequestBody.ProcessType mo24219k0();

    /* renamed from: n0 */
    public final void m24220n0(PhoneInitUseCase.AbstractC5717a.b bVar) {
        this.f20441k.mo24234M(this.f20442l, bVar.m23085b().getVerificationChannel(), Boolean.TRUE);
        C14269b.f42110a.m50358c(mo24218j0().getPhoneInfo().getPhoneNumber(), bVar.m23086c());
        this.f20444n.put(mo24218j0().getPhoneInfo().getPhoneNumber(), bVar);
        m24221o0(m24214f0(bVar, mo24218j0()));
    }

    /* renamed from: o0 */
    public final void m24221o0(final ConfirmCodeParams confirmCodeParams) {
        ((InterfaceC6457p) mo19562h()).getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseLoginByPhoneViewModel.m24213p0(confirmCodeParams, (InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: q0 */
    public abstract void mo24222q0(String str);

    /* renamed from: r0 */
    public abstract void mo24223r0();

    /* renamed from: s0 */
    public abstract void mo24224s0();

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m24225t0(com.aliexpress.aer.login.tools.dto.Credential.Phone r8, com.aliexpress.aer.login.domain.PhoneInitUseCase r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneViewModel$tryToRequestCode$1
            if (r0 == 0) goto L14
            r0 = r10
            com.aliexpress.aer.login.ui.loginByPhone.BaseLoginByPhoneViewModel$tryToRequestCode$1 r0 = (com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneViewModel$tryToRequestCode$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.aliexpress.aer.login.ui.loginByPhone.BaseLoginByPhoneViewModel$tryToRequestCode$1 r0 = new com.aliexpress.aer.login.ui.loginByPhone.BaseLoginByPhoneViewModel$tryToRequestCode$1
            r0.<init>(r7, r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r10)
            goto L83
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.Map r10 = r7.f20444n
            com.aliexpress.aer.login.tools.dto.Credential$Phone$PhoneInfo r1 = r8.getPhoneInfo()
            java.lang.String r1 = r1.getPhoneNumber()
            java.lang.Object r10 = r10.get(r1)
            com.aliexpress.aer.login.domain.PhoneInitUseCase$a$b r10 = (com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a.b) r10
            if (r10 == 0) goto L62
            el.b r1 = p191el.C14269b.f42110a
            com.aliexpress.aer.login.tools.dto.Credential$Phone$PhoneInfo r3 = r8.getPhoneInfo()
            java.lang.String r3 = r3.getPhoneNumber()
            boolean r1 = r1.m50357b(r3)
            if (r1 == 0) goto L62
            com.aliexpress.aer.login.data.models.ConfirmCodeParams r8 = r7.m24214f0(r10, r8)
            r7.m24221o0(r8)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L62:
            r10 = 1
            com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessType r2 = r7.mo24219k0()
            com.aliexpress.aer.login.tools.dto.Credential$Phone$PhoneInfo r1 = r8.getPhoneInfo()
            java.lang.String r3 = r1.getCountryCode()
            com.aliexpress.aer.login.tools.dto.Credential$Phone$PhoneInfo r8 = r8.getPhoneInfo()
            java.lang.String r4 = r8.getPhoneNumber()
            com.aliexpress.aer.login.tools.EntrySource r5 = com.aliexpress.aer.login.tools.EntrySource.LOGIN
            r6.label = r10
            r1 = r9
            java.lang.Object r10 = r1.m23081b(r2, r3, r4, r5, r6)
            if (r10 != r0) goto L83
            return r0
        L83:
            com.aliexpress.aer.login.domain.PhoneInitUseCase$a r10 = (com.aliexpress.aer.login.domain.PhoneInitUseCase.AbstractC5717a) r10
            r7.m24215g0(r10)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneViewModel.m24225t0(com.aliexpress.aer.login.tools.dto.Credential$Phone, com.aliexpress.aer.login.domain.PhoneInitUseCase, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
