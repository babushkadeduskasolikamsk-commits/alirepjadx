package com.aliexpress.module.share.service.unit;

import android.app.Activity;
import androidx.view.ComponentActivity;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;

/* loaded from: classes4.dex */
public interface IShareUnit {
    String getShareKey();

    UnitInfo getUnitInfo();

    boolean isSupported(Activity activity, ShareMessage shareMessage);

    void share(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback);
}
