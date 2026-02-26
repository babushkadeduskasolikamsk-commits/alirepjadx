package com.yandex.pay.domain.usecases;

import com.yandex.pay.core.mvi.usecases.UseCase;
import com.yandex.pay.core.network.polling.C13679a;
import com.yandex.pay.core.network.polling.PollingStep;
import com.yandex.pay.data.network.pay.PayApi;
import com.yandex.pay.data.network.pay.models.redirect.CreateRedirectIdDto;
import com.yandex.pay.data.network.pay.models.redirect.CreateRedirectIdResponseDto;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.flow.AbstractC18300f;

/* loaded from: classes4.dex */
public final class CreateRedirectIdUseCase extends UseCase {

    /* renamed from: c */
    public static final C13739a f40987c = new C13739a(null);

    /* renamed from: d */
    public static final C13679a f40988d;

    /* renamed from: b */
    public final PayApi f40989b;

    /* renamed from: com.yandex.pay.domain.usecases.CreateRedirectIdUseCase$a */
    public static final class C13739a {
        public /* synthetic */ C13739a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C13679a m48870a() {
            return CreateRedirectIdUseCase.f40988d;
        }

        public C13739a() {
        }
    }

    static {
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        f40988d = new C13679a(DurationKt.toDuration(1, durationUnit), DurationKt.toDuration(10, durationUnit), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateRedirectIdUseCase(PayApi api) {
        super(C18527z0.m59437b());
        Intrinsics.checkNotNullParameter(api, "api");
        this.f40989b = api;
    }

    /* renamed from: h */
    public final PollingStep m48867h(CreateRedirectIdResponseDto createRedirectIdResponseDto) {
        return createRedirectIdResponseDto == null ? PollingStep.Retry : PollingStep.Done;
    }

    /* renamed from: i */
    public final Object m48868i(String str, Continuation continuation) {
        return this.f40989b.m48805l(new CreateRedirectIdDto(str), continuation);
    }

    @Override // com.yandex.pay.core.mvi.usecases.UseCase
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object mo48015c(String str, Continuation continuation) {
        return AbstractC18300f.m58786J(new CreateRedirectIdUseCase$run$2(this, str, null));
    }
}
