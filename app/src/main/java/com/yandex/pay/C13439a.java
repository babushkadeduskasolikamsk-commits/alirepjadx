package com.yandex.pay;

import android.content.Context;
import android.content.Intent;
import com.yandex.pay.PaymentData;
import com.yandex.pay.core.models.ShortPersonalizationToken;
import com.yandex.pay.domain.usecases.UpgradeAndSavePersonalizationTokenUseCase;
import e80.InterfaceC14185b;
import f80.C14455b;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import m80.InterfaceC19056a;
import o80.AbstractC19602a;
import o80.C19605d;
import p350k0.AbstractC17618a;
import t80.C21807a;

/* renamed from: com.yandex.pay.a */
/* loaded from: classes3.dex */
public final class C13439a extends AbstractC17618a {

    /* renamed from: a */
    public final Lazy f40144a;

    /* renamed from: b */
    public UpgradeAndSavePersonalizationTokenUseCase f40145b;

    /* renamed from: com.yandex.pay.a$a */
    /* loaded from: classes4.dex */
    public static final class a implements Function1 {
        public a() {
        }

        /* renamed from: a */
        public final void m47923a(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            UpgradeAndSavePersonalizationTokenUseCase upgradeAndSavePersonalizationTokenUseCase = C13439a.this.f40145b;
            if (upgradeAndSavePersonalizationTokenUseCase != null) {
                upgradeAndSavePersonalizationTokenUseCase.m48884c(token);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m47923a(((ShortPersonalizationToken) obj).getValue());
            return Unit.INSTANCE;
        }
    }

    public C13439a(Lazy lazyHolder) {
        Intrinsics.checkNotNullParameter(lazyHolder, "lazyHolder");
        this.f40144a = lazyHolder;
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Intent mo1228a(Context context, C13781r input) {
        PayContractEventsReporter payContractEventsReporterM47919f;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        m47920g().mo48999K(input);
        PaymentData paymentDataM49001a = input.m49001a();
        if ((paymentDataM49001a instanceof PaymentData.PaymentUrlFlowData) && (payContractEventsReporterM47919f = m47919f()) != null) {
            payContractEventsReporterM47919f.m47875c(((PaymentData.PaymentUrlFlowData) paymentDataM49001a).getPaymentUrl());
        }
        C13781r params = m47920g().getParams();
        InterfaceC13752i interfaceC13752iM49002b = params != null ? params.m49002b() : null;
        AbstractC19602a abstractC19602aM47921h = m47921h(context, input, interfaceC13752iM49002b instanceof InterfaceC14185b ? (InterfaceC14185b) interfaceC13752iM49002b : null);
        PayContractEventsReporter payContractEventsReporterM47919f2 = m47919f();
        if (payContractEventsReporterM47919f2 != null) {
            payContractEventsReporterM47919f2.m47878f(abstractC19602aM47921h);
        }
        try {
            return abstractC19602aM47921h.mo62606a(context, input);
        } catch (Exception unused) {
            return new C21807a().mo62606a(context, input);
        }
    }

    /* renamed from: f */
    public final PayContractEventsReporter m47919f() {
        InterfaceC13752i interfaceC13752iM49002b;
        InterfaceC19056a interfaceC19056aM48907a;
        C13781r params = m47920g().getParams();
        if (params == null || (interfaceC13752iM49002b = params.m49002b()) == null || (interfaceC19056aM48907a = AbstractC13751h.m48907a(interfaceC13752iM49002b)) == null) {
            return null;
        }
        return interfaceC19056aM48907a.mo60737g();
    }

    /* renamed from: g */
    public final InterfaceC13780q m47920g() {
        return (InterfaceC13780q) this.f40144a.getValue();
    }

    /* renamed from: h */
    public final AbstractC19602a m47921h(Context context, C13781r c13781r, InterfaceC14185b interfaceC14185b) {
        InterfaceC13752i interfaceC13752iM49002b;
        InterfaceC19056a interfaceC19056aM48907a;
        UpgradeAndSavePersonalizationTokenUseCase.InterfaceC13741a interfaceC13741aMo60736f;
        PayContractEventsReporter payContractEventsReporterM47919f;
        UpgradeAndSavePersonalizationTokenUseCase upgradeAndSavePersonalizationTokenUseCaseMo48885a = null;
        C14455b c14455bMo48904b = interfaceC14185b != null ? interfaceC14185b.mo48904b() : null;
        if (c14455bMo48904b == null && (payContractEventsReporterM47919f = m47919f()) != null) {
            payContractEventsReporterM47919f.m47876d();
        }
        C13781r params = m47920g().getParams();
        if (params != null && (interfaceC13752iM49002b = params.m49002b()) != null && (interfaceC19056aM48907a = AbstractC13751h.m48907a(interfaceC13752iM49002b)) != null && (interfaceC13741aMo60736f = interfaceC19056aM48907a.mo60736f()) != null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            upgradeAndSavePersonalizationTokenUseCaseMo48885a = interfaceC13741aMo60736f.mo48885a(applicationContext);
        }
        this.f40145b = upgradeAndSavePersonalizationTokenUseCaseMo48885a;
        return new C19605d(context, c14455bMo48904b).m62616c(c13781r);
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public YPayResult mo1229c(int i11, Intent intent) {
        YPayResult yPayResultM62608a = AbstractC19602a.f57520a.m62608a(i11, intent, new a());
        PayContractEventsReporter payContractEventsReporterM47919f = m47919f();
        if (payContractEventsReporterM47919f != null) {
            payContractEventsReporterM47919f.m47877e(yPayResultM62608a);
        }
        m47920g().mo49000f();
        return yPayResultM62608a;
    }
}
