package com.yandex.pay.domain.usecases;

import com.yandex.pay.core.mvi.usecases.UseCase;
import com.yandex.pay.core.network.polling.C13679a;
import com.yandex.pay.core.network.polling.PollingStep;
import com.yandex.pay.data.network.pay.PayApi;
import com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoDto;
import com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoResponseDto;
import com.yandex.pay.data.network.pay.models.redirect.SimplifiedPaymentStatus;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.flow.AbstractC18300f;

/* loaded from: classes4.dex */
public final class PollPaymentUrlMetaInfoUseCase extends UseCase {

    /* renamed from: c */
    public static final C13740a f40992c = new C13740a(null);

    /* renamed from: d */
    public static final C13679a f40993d;

    /* renamed from: b */
    public final PayApi f40994b;

    /* renamed from: com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase$a */
    public static final class C13740a {
        public /* synthetic */ C13740a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C13679a m48881a() {
            return PollPaymentUrlMetaInfoUseCase.f40993d;
        }

        public C13740a() {
        }
    }

    static {
        Duration.Companion companion = Duration.INSTANCE;
        f40993d = new C13679a(DurationKt.toDuration(1, DurationUnit.SECONDS), DurationKt.toDuration(30, DurationUnit.MINUTES), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollPaymentUrlMetaInfoUseCase(PayApi api) {
        super(C18527z0.m59437b());
        Intrinsics.checkNotNullParameter(api, "api");
        this.f40994b = api;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public final Object m48878i(String str, Continuation continuation) {
        return this.f40994b.m48806m(new PaymentUrlMetaInfoDto(str), continuation);
    }

    /* renamed from: h */
    public final PollingStep m48879h(PaymentUrlMetaInfoResponseDto paymentUrlMetaInfoResponseDto) {
        return (paymentUrlMetaInfoResponseDto == null || paymentUrlMetaInfoResponseDto.getLastTransactionStatus() == SimplifiedPaymentStatus.PENDING || paymentUrlMetaInfoResponseDto.getLastTransactionStatus() == null) ? PollingStep.Retry : PollingStep.Done;
    }

    @Override // com.yandex.pay.core.mvi.usecases.UseCase
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object mo48015c(String str, Continuation continuation) {
        return AbstractC18300f.m58786J(new PollPaymentUrlMetaInfoUseCase$run$2(this, str, null));
    }
}
