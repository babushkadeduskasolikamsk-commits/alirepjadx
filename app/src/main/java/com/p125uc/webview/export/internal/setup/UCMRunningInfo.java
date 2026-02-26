package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.internal.interfaces.UCMobileWebKit;

@Api
/* loaded from: classes5.dex */
public class UCMRunningInfo {
    public final Context appCtx;
    public final ClassLoader classLoader;
    public final int coreType;
    public final boolean isFirstTimeOdex;
    public final boolean isOldExtraKernel;
    public final boolean isShareCore;
    public final int loadType;
    public final ClassLoader shellClassLoader;
    public final UCMobileWebKit ucMobileWebKit;
    public final C13194bt ucmPackageInfo;

    public UCMRunningInfo(Context context, C13194bt c13194bt, ClassLoader classLoader, ClassLoader classLoader2, boolean z11, boolean z12, UCMobileWebKit uCMobileWebKit, int i11, boolean z13, int i12) {
        this.appCtx = context.getApplicationContext();
        this.ucmPackageInfo = c13194bt;
        this.classLoader = classLoader;
        this.ucMobileWebKit = uCMobileWebKit;
        this.coreType = i11;
        this.isOldExtraKernel = z11;
        this.shellClassLoader = classLoader2;
        this.isFirstTimeOdex = z12;
        this.isShareCore = z13;
        this.loadType = i12;
    }
}
