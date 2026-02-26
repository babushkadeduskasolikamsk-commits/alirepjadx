package com.alibaba.wireless.security.open.middletier.p066fc.p067ui;

import android.content.Context;

/* loaded from: classes4.dex */
public interface IBXWebview {

    public interface IBXDownloadService {
        long startDownload(String str, String str2);
    }

    void bxDestroy();

    void bxLoadUrl(String str);

    void bxSetUp(Context context, IUrlVerifyCallback iUrlVerifyCallback, IBXDownloadService iBXDownloadService);
}
