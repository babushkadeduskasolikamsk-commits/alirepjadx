package com.aliexpress.module.cointask.service;

import androidx.annotation.Nullable;
import com.aliexpress.module.cointask.service.pojo.CoinTaskBean;
import p640u8.InterfaceC22055a;

/* loaded from: classes4.dex */
public interface ICoinTaskInterceptCallback extends InterfaceC22055a {
    boolean handleResponse();

    /* synthetic */ boolean needShowErrorToast();

    /* synthetic */ void onFailed(int i11, String str, @Nullable Object obj);

    void onResponse(CoinTaskBean coinTaskBean);

    /* synthetic */ void onSuccess(@Nullable Object obj);
}
