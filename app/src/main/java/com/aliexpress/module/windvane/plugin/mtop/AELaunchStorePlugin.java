package com.aliexpress.module.windvane.plugin.mtop;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import p745xh.C22991a;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¨\u0006\u0014"}, m57991d2 = {"Lcom/aliexpress/module/windvane/plugin/mtop/AELaunchStorePlugin;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", "execute", "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "gotoMarket", "", "context", "Landroid/content/Context;", "getUri", "Landroid/net/Uri;", "getLink", "featureFlag", "defaultLink", "module-windvane_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class AELaunchStorePlugin extends WVApiPlugin {
    private final String getLink(String featureFlag, String defaultLink) {
        JSONObject jSONObjectM72853l = C22991a.f68269m.m72853l("launch_store_feature");
        if (jSONObjectM72853l != null) {
            try {
                String string = jSONObjectM72853l.getString(featureFlag);
                if (string != null) {
                    return string;
                }
            } catch (JSONException unused) {
            }
        }
        return defaultLink;
    }

    private final Uri getUri(Context context) {
        Uri uri = Uri.parse(AbstractC8182a.m30842u(context) ? getLink("android_play_store_link", "https://play.google.com/store/apps/details?id=ru.aliexpress.buyer") : getLink("android_others_store_link", "market://details?id=ru.aliexpress.buyer"));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    private final void gotoMarket(Context context) {
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", getUri(context)));
        } catch (Exception e11) {
            AbstractC8190i.m30866d("AELaunchStorePlugin", e11, new Object[0]);
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (!Intrinsics.areEqual(action, "launchStore")) {
            return false;
        }
        Context mContext = this.mContext;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        gotoMarket(mContext);
        return true;
    }
}
