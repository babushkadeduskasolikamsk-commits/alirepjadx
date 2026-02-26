package com.huawei.hms.ads.identifier;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import com.huawei.hms.ads.identifier.AbstractC12631d;
import com.huawei.hms.ads.identifier.AdvertisingIdClient;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.Closeable;

/* renamed from: com.huawei.hms.ads.identifier.b */
/* loaded from: classes.dex */
public class C12629b {

    /* renamed from: a */
    private static final Uri f37814a = new Uri.Builder().scheme("content").authority("com.huawei.hwid.pps.apiprovider").path("/oaid_scp/get").build();

    /* renamed from: b */
    private static final Uri f37815b = new Uri.Builder().scheme("content").authority("com.huawei.hwid.pps.apiprovider").path("/oaid/query").build();

    /* renamed from: a */
    public static AdvertisingIdClient.Info m45832a(final Context context) {
        if (context == null || !m45833a(context, f37814a)) {
            return null;
        }
        String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid_c");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        final AbstractC12631d.a aVarM45873a = AbstractC12631d.a.m45873a(context);
        String strM45874a = aVarM45873a.m45874a();
        if (TextUtils.isEmpty(strM45874a)) {
            AbstractC12632e.f37835a.execute(new Runnable() { // from class: com.huawei.hms.ads.identifier.b.1
                @Override // java.lang.Runnable
                public void run() {
                    if (aVarM45873a.m45879c()) {
                        return;
                    }
                    aVarM45873a.m45876b();
                    aVarM45873a.m45875a(C12629b.m45837e(context));
                }
            });
            if (aVarM45873a.m45882e()) {
                return new AdvertisingIdClient.Info("00000000-0000-0000-0000-000000000000", true);
            }
            aVarM45873a.m45880d();
            return null;
        }
        String strM45842a = AbstractC12631d.m45842a(string, strM45874a);
        if (!TextUtils.isEmpty(strM45842a)) {
            return new AdvertisingIdClient.Info(strM45842a, "00000000-0000-0000-0000-000000000000".equalsIgnoreCase(strM45842a));
        }
        AbstractC12632e.f37835a.execute(new Runnable() { // from class: com.huawei.hms.ads.identifier.b.2
            @Override // java.lang.Runnable
            public void run() {
                aVarM45873a.m45875a(C12629b.m45837e(context));
            }
        });
        return null;
    }

    /* renamed from: b */
    public static AdvertisingIdClient.Info m45834b(Context context) {
        if (context == null || !m45835c(context)) {
            return new AdvertisingIdClient.Info("00000000-0000-0000-0000-000000000000", true);
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(f37815b, null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(CommonUrlParts.HUAWEI_OAID);
                int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("limit_track");
                String string = cursorQuery.getString(columnIndexOrThrow);
                AdvertisingIdClient.Info info = new AdvertisingIdClient.Info(string, "00000000-0000-0000-0000-000000000000".equalsIgnoreCase(string) ? true : Boolean.valueOf(cursorQuery.getString(columnIndexOrThrow2)).booleanValue());
                AbstractC12632e.m45887a(cursorQuery);
                return info;
            }
            AdvertisingIdClient.Info info2 = new AdvertisingIdClient.Info("00000000-0000-0000-0000-000000000000", true);
            AbstractC12632e.m45887a(cursorQuery);
            return info2;
        } catch (Throwable unused) {
            AbstractC12632e.m45887a((Closeable) null);
            return new AdvertisingIdClient.Info("00000000-0000-0000-0000-000000000000", true);
        }
    }

    /* renamed from: c */
    public static boolean m45835c(Context context) {
        return m45833a(context, f37815b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static String m45837e(Context context) {
        if (context == null) {
            return "";
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(f37814a, null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("op_wk"));
                AbstractC12632e.m45887a(cursorQuery);
                return string;
            }
            AbstractC12632e.m45887a(cursorQuery);
            return "";
        } catch (Throwable unused) {
            AbstractC12632e.m45887a(cursorQuery);
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m45833a(Context context, Uri uri) {
        Integer numM45890b;
        if (context == null || uri == null || (numM45890b = AbstractC12632e.m45890b(context)) == null || 30462100 > numM45890b.intValue()) {
            return false;
        }
        return AbstractC12632e.m45889a(context, uri);
    }
}
