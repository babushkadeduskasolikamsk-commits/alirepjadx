package com.aliexpress.aer.core.mediapicker;

import com.aliexpress.aer.core.mediapicker.model.MediaResult;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.mediapicker.p */
/* loaded from: classes4.dex */
public final class C4903p implements InterfaceC4902o {

    /* renamed from: a */
    public final Function0 f17423a;

    public C4903p(Function0 delegateProvider) {
        Intrinsics.checkNotNullParameter(delegateProvider, "delegateProvider");
        this.f17423a = delegateProvider;
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4902o
    /* renamed from: u */
    public void mo20381u(MediaResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        ((InterfaceC4902o) this.f17423a.invoke()).mo20381u(result);
    }
}
