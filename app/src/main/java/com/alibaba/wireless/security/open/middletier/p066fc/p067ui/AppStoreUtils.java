package com.alibaba.wireless.security.open.middletier.p066fc.p067ui;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes4.dex */
public class AppStoreUtils {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.CharSequence] */
    public static HashMap<String, String> getInstalledMarketPackageName(Context context) throws Resources.NotFoundException {
        String str;
        String str2;
        HashMap<String, String> map = new HashMap<>();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse("market://details?id="));
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities != null && listQueryIntentActivities.size() != 0) {
            int size = listQueryIntentActivities.size();
            for (int i11 = 0; i11 < size; i11++) {
                try {
                    ActivityInfo activityInfo = listQueryIntentActivities.get(i11).activityInfo;
                    str = activityInfo.packageName;
                    try {
                        ?? LoadLabel = activityInfo.loadLabel(context.getPackageManager());
                        try {
                            context.getResources().getString(context.getPackageManager().getPackageInfo(str, 0).applicationInfo.labelRes);
                            str2 = LoadLabel;
                        } catch (Exception unused) {
                            str2 = LoadLabel;
                        }
                    } catch (Exception unused2) {
                        str2 = "";
                    }
                } catch (Exception unused3) {
                    String str3 = "";
                    str = str3;
                    str2 = str3;
                }
                if (!TextUtils.isEmpty(str)) {
                    map.put(str2.toString(), str);
                }
            }
        }
        return map;
    }

    public static boolean toMarket(Context context, String str, String str2) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str));
        intent.addFlags(268435456);
        if (str2 != null) {
            intent.setPackage(str2);
        }
        try {
            context.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
