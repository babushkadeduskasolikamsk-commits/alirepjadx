package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;

/* renamed from: io.appmetrica.analytics.impl.t3 */
/* loaded from: classes6.dex */
public final class C16596t3 implements IBinaryDataHelper {

    /* renamed from: a */
    public final IBinaryDataHelper f48606a;

    public C16596t3(IBinaryDataHelper iBinaryDataHelper) {
        this.f48606a = iBinaryDataHelper;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    public final byte[] get(String str) {
        return this.f48606a.get(str);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    public final void insert(String str, byte[] bArr) {
        this.f48606a.insert(str, bArr);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    public final void remove(String str) {
        this.f48606a.remove(str);
    }
}
