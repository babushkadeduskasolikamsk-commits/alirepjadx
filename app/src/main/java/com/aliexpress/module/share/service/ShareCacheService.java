package com.aliexpress.module.share.service;

import android.content.Context;
import com.aliexpress.service.app.AbstractC8160a;
import p343ju.AbstractC17547c;

/* loaded from: classes4.dex */
public class ShareCacheService extends AbstractC17547c {
    private static final long CACHE_TIME = 86400;
    private static final String GROUP_SHARE_CACHE = "GROUP_SHARE_CACHE";
    private static ShareCacheService instance;

    private ShareCacheService(Context context) {
        super(context);
    }

    public static ShareCacheService getInstance() {
        if (instance == null) {
            ShareCacheService shareCacheService = new ShareCacheService(AbstractC8160a.m30717b());
            instance = shareCacheService;
            shareCacheService.getConfiguration().m57318b(GROUP_SHARE_CACHE, CACHE_TIME, true);
        }
        return instance;
    }
}
