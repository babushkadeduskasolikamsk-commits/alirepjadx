package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.BasePendingResult;

/* renamed from: com.google.android.gms.common.api.i */
/* loaded from: classes5.dex */
public final class C8915i extends BasePendingResult {

    /* renamed from: n */
    public final InterfaceC8914h f28183n;

    public C8915i(AbstractC8910d abstractC8910d, InterfaceC8914h interfaceC8914h) {
        super(abstractC8910d);
        this.f28183n = interfaceC8914h;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    /* renamed from: e */
    public final InterfaceC8914h mo14833e(Status status) {
        return this.f28183n;
    }
}
