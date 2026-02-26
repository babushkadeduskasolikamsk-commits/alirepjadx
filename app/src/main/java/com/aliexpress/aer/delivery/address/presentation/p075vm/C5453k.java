package com.aliexpress.aer.delivery.address.presentation.p075vm;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.k */
/* loaded from: classes4.dex */
public final class C5453k {

    /* renamed from: a */
    public final Function0 f18716a;

    /* renamed from: b */
    public final Function0 f18717b;

    public C5453k(Function0 onSuccessSave, Function0 onFailSave) {
        Intrinsics.checkNotNullParameter(onSuccessSave, "onSuccessSave");
        Intrinsics.checkNotNullParameter(onFailSave, "onFailSave");
        this.f18716a = onSuccessSave;
        this.f18717b = onFailSave;
    }
}
