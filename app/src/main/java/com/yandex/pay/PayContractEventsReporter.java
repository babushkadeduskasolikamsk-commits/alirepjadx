package com.yandex.pay;

import com.yandex.pay.core.network.metrica.Metrica;
import com.yandex.pay.data.network.pay.PayApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import o80.AbstractC19602a;
import q70.InterfaceC20394b;
import x80.AbstractC22939a;

/* loaded from: classes4.dex */
public final class PayContractEventsReporter {

    /* renamed from: a */
    public final PayApi f40114a;

    /* renamed from: b */
    public final Metrica f40115b;

    /* renamed from: c */
    public final InterfaceC20394b f40116c;

    public PayContractEventsReporter(PayApi payApi, Metrica metrica, InterfaceC20394b scopes) {
        Intrinsics.checkNotNullParameter(payApi, "payApi");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        this.f40114a = payApi;
        this.f40115b = metrica;
        this.f40116c = scopes;
    }

    /* renamed from: c */
    public final void m47875c(String paymentUrl) {
        Intrinsics.checkNotNullParameter(paymentUrl, "paymentUrl");
        AbstractC18431j.m59116d(this.f40116c.mo65289a(), null, null, new PayContractEventsReporter$reportOrderToken$1(this, paymentUrl, null), 3, null);
    }

    /* renamed from: d */
    public final void m47876d() {
        Metrica metrica = this.f40115b;
        if (metrica != null) {
            metrica.m48050b("RedirectionConfigLoadFailure");
        }
    }

    /* renamed from: e */
    public final void m47877e(YPayResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Metrica metrica = this.f40115b;
        if (metrica != null) {
            metrica.mo48052d(AbstractC22939a.m72756a(result));
        }
    }

    /* renamed from: f */
    public final void m47878f(AbstractC19602a strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Metrica metrica = this.f40115b;
        if (metrica != null) {
            metrica.mo48052d(strategy.mo62607b());
        }
    }
}
