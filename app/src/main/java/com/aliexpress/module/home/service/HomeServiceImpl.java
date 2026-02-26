package com.aliexpress.module.home.service;

import android.app.Application;
import com.alibaba.aliexpresshd.home.p059ui.RealMainActivity;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/module/home/service/HomeServiceImpl;", "Lcom/aliexpress/module/home/service/IHomeService;", "<init>", "()V", UCCore.LEGACY_EVENT_INIT, "", "application", "Landroid/app/Application;", "isMainOpened", "", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class HomeServiceImpl extends IHomeService {
    @Override // p548r9.AbstractC20694c
    public void init(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.aliexpress.module.home.service.IHomeService
    public boolean isMainOpened() {
        return RealMainActivity.INSTANCE.m17730a();
    }
}
