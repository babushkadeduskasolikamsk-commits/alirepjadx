package com.aliexpress.module.cointask.service;

import androidx.annotation.Nullable;
import com.aliexpress.module.cointask.service.pojo.CoinTaskBean;

/* loaded from: classes4.dex */
public abstract class AbstractCoinTaskCallback implements ICoinTaskInterceptCallback {
    @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
    public final boolean handleResponse() {
        return false;
    }

    @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
    public boolean needShowErrorToast() {
        return false;
    }

    @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
    public abstract /* synthetic */ void onFailed(int i11, String str, @Nullable Object obj);

    @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
    public final void onResponse(CoinTaskBean coinTaskBean) {
    }

    @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
    public abstract /* synthetic */ void onSuccess(@Nullable Object obj);
}
