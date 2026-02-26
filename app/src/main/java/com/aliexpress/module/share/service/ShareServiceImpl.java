package com.aliexpress.module.share.service;

import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import androidx.view.ComponentActivity;
import bt.AbstractC3449a;
import com.aliexpress.module.share.service.pojo.GetShortUrlResult;
import com.aliexpress.module.share.service.pojo.ShareParamsExternal;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import java.util.List;
import p140ct.C13840g;
import p163dq.C14074a;
import p342jt.AbstractC17543g;

/* loaded from: classes4.dex */
public class ShareServiceImpl extends IShareService {
    private static final int SHORT_URL_CACHE_VERSION = 100;
    private C13840g mShareUnitFactory;

    @Override // com.aliexpress.module.share.service.IShareService
    public void cacheShortUrl(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        C14074a.m49734c().put(str, str2, 100);
    }

    @Override // com.aliexpress.module.share.service.IShareService
    public void checkAeCode() {
    }

    @Override // com.aliexpress.module.share.service.IShareService
    public void copyText(String str, String str2) {
        AbstractC3449a.m15337a(str, str2, false);
    }

    @Override // com.aliexpress.module.share.service.IShareService
    public String getCachedShortUrl(String str) {
        return C14074a.m49734c().get(str, 100);
    }

    @Override // com.aliexpress.module.share.service.IShareService
    public void getShareChannelList() {
        AbstractC17543g.m57293c();
    }

    @Override // com.aliexpress.module.share.service.IShareService
    public void getShareIcon(IShareIconCallback iShareIconCallback, String str, String str2, String str3) {
        AbstractC17543g.m57294d(iShareIconCallback, str, str2, str3);
    }

    @Override // com.aliexpress.module.share.service.IShareService
    public IShareUnitFactory getShareUnitFactory() {
        return this.mShareUnitFactory;
    }

    @Override // p548r9.AbstractC20694c
    public void init(Application application) {
        this.mShareUnitFactory = new C13840g();
    }

    @Override // com.aliexpress.module.share.service.IShareService
    public void share(Activity activity, List<IShareUnit> list, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        ShareServiceHelperInner.startShareIntent(activity, list, shareMessage, shareContext, iShareCallback);
    }

    @Override // com.aliexpress.module.share.service.IShareService
    public GetShortUrlResult syncRequestShortUrl(String str, String str2, String str3) {
        return ShortUrlHelper.syncRequestShortUrl(str, str2, str3);
    }

    @Override // com.aliexpress.module.share.service.IShareService
    public void share(ComponentActivity componentActivity, ShareParamsExternal shareParamsExternal, IShareCallback iShareCallback, boolean z11) {
        ShareServiceHelperInner.share(componentActivity, shareParamsExternal, iShareCallback, z11);
    }
}
