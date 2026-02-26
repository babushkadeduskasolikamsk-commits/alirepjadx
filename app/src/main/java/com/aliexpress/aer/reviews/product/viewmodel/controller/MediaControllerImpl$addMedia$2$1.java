package com.aliexpress.aer.reviews.product.viewmodel.controller;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class MediaControllerImpl$addMedia$2$1 extends FunctionReferenceImpl implements Function0<Integer> {
    public MediaControllerImpl$addMedia$2$1(Object obj) {
        super(0, obj, MediaControllerImpl.class, "getAvailableSlots", "getAvailableSlots()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(((MediaControllerImpl) this.receiver).m27985p());
    }
}
