package com.aliexpress.module.cointask.service;

import androidx.annotation.Nullable;

/* loaded from: classes4.dex */
public abstract class AbstractInterceptCoinTaskCallback implements ICoinTaskInterceptCallback {
    @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
    public final boolean handleResponse() {
        return true;
    }

    @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
    public final boolean needShowErrorToast() {
        return false;
    }

    @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
    public abstract /* synthetic */ void onFailed(int i11, String str, @Nullable Object obj);

    @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
    public final void onSuccess(Object obj) {
    }
}
