package com.aliexpress.aer.search.image;

import com.aliexpress.aer.search.image.mixer.events.BaseResponse;
import com.aliexpress.aer.search.image.result.InterfaceC7462r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class RecommendationsFragment$handlers$2$3 extends FunctionReferenceImpl implements Function1<BaseResponse, Unit> {
    public RecommendationsFragment$handlers$2$3(Object obj) {
        super(1, obj, InterfaceC7462r.class, "onUploadImageResult", "onUploadImageResult(Lcom/aliexpress/aer/search/image/mixer/events/BaseResponse;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
        invoke2(baseResponse);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BaseResponse p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((InterfaceC7462r) this.receiver).mo28292r0(p02);
    }
}
