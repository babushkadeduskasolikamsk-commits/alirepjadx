package com.aliexpress.module.share.service;

import android.content.Context;
import android.text.TextUtils;
import com.aliexpress.common.p085io.net.akita.exception.AkException;
import com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a;
import com.aliexpress.module.share.service.pojo.GetShortUrlResult;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.accs.AccsClientConfig;
import java.lang.ref.WeakReference;
import p548r9.AbstractC20694c;

/* loaded from: classes4.dex */
public abstract class ShareShortUrlTask extends AbstractAsyncTaskC7945a {
    private String bizType;
    private String[] contents;
    private WeakReference<Context> ctxWeakreference;
    private final String genShort;
    private String originalUrl;
    private String snsName;

    public ShareShortUrlTask(String str, String str2, Context context, String... strArr) {
        this.ctxWeakreference = new WeakReference<>(context);
        this.originalUrl = str;
        this.contents = strArr;
        this.genShort = str2;
        this.snsName = "sns_none";
        this.bizType = AccsClientConfig.DEFAULT_CONFIGTAG;
    }

    public void generateFailed(String str) {
        Context context = this.ctxWeakreference.get();
        if (context != null) {
            try {
                sendShareIntent(this.originalUrl, context, this.contents);
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
    }

    @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
    public void onHandleException(Exception exc) {
        super.onHandleException(exc);
        generateFailed(this.originalUrl);
    }

    @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
    public void onUIBefore() throws Exception {
    }

    public abstract void sendShareIntent(String str, Context context, String... strArr);

    @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
    public String onDoAsync() throws Exception {
        Context context = this.ctxWeakreference.get();
        if (!TextUtils.isEmpty(this.genShort)) {
            return this.originalUrl;
        }
        if (context != null) {
            String str = this.originalUrl;
            String cachedShortUrl = ((IShareService) AbstractC20694c.getServiceInstance(IShareService.class)).getCachedShortUrl(str);
            if (!AbstractC8194m.m30885f(cachedShortUrl)) {
                AbstractC8190i.m30865c(ShareLog.TAG, "get short url from cache = " + cachedShortUrl, new Object[0]);
                return cachedShortUrl;
            }
            IShareService iShareService = (IShareService) AbstractC20694c.getServiceInstance(IShareService.class);
            if (iShareService != null) {
                GetShortUrlResult getShortUrlResultSyncRequestShortUrl = iShareService.syncRequestShortUrl(this.originalUrl, this.snsName, this.bizType);
                if (getShortUrlResultSyncRequestShortUrl == null || !getShortUrlResultSyncRequestShortUrl.success) {
                    AbstractC8190i.m30865c(ShareLog.TAG, "request short url fail", new Object[0]);
                } else if (!TextUtils.isEmpty(getShortUrlResultSyncRequestShortUrl.target)) {
                    String str2 = getShortUrlResultSyncRequestShortUrl.target;
                    ((IShareService) AbstractC20694c.getServiceInstance(IShareService.class)).cacheShortUrl(str, str2);
                    AbstractC8190i.m30865c(ShareLog.TAG, "request short url = " + cachedShortUrl, new Object[0]);
                    return str2;
                }
            }
        }
        return null;
    }

    @Override // com.aliexpress.framework.module.common.async.AbstractAsyncTaskC7945a
    public void onUIAfter(String str) throws AkException {
        Context context = this.ctxWeakreference.get();
        if (context != null) {
            if (AbstractC8194m.m30885f(str)) {
                str = this.originalUrl;
            }
            try {
                sendShareIntent(str, context, this.contents);
            } catch (Exception e11) {
                AbstractC8190i.m30866d("ShareShortUrlTask", e11, new Object[0]);
            }
        }
    }

    public ShareShortUrlTask(String str, String str2, String str3, String str4, Context context, String... strArr) {
        this.ctxWeakreference = new WeakReference<>(context);
        this.originalUrl = str;
        this.contents = strArr;
        this.genShort = str2;
        this.snsName = str3;
        this.bizType = str4;
    }
}
