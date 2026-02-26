package ru.p590ok.tracer.lite.upload;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.File;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nh0.AbstractC19465a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qh0.AbstractC20484a;
import qh0.AbstractC20485b;
import rh0.AbstractC20822a;
import ru.p590ok.tracer.lite.C21291b;
import sh0.AbstractC21546a;
import xh0.AbstractC23005b;

/* renamed from: ru.ok.tracer.lite.upload.a */
/* loaded from: classes6.dex */
public abstract class AbstractC21301a {
    /* renamed from: a */
    public static final JSONObject m68498a(Context context, C21291b libraryInfo, Date date, String str, List list) throws JSONException, PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(libraryInfo, "libraryInfo");
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "context.packageManager");
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
        PackageInfo packageInfoM65489a = AbstractC20485b.m65489a(packageManager, packageName, 0);
        String strM62401a = AbstractC19465a.m62401a(context);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.KEY_PACKAGE_NAME, packageInfoM65489a.packageName);
        jSONObject.put("versionName", packageInfoM65489a.versionName);
        jSONObject.put("versionCode", AbstractC20484a.m65488a(packageInfoM65489a));
        jSONObject.put("buildUuid", strM62401a);
        jSONObject.put("sessionUuid", AbstractC23005b.m72889b());
        jSONObject.put("device", Build.MODEL);
        jSONObject.put("deviceId", AbstractC21546a.m69154a(context));
        jSONObject.put("vendor", Build.MANUFACTURER);
        jSONObject.put("osVersion", String.valueOf(Build.VERSION.SDK_INT));
        jSONObject.put("inBackground", !m68503f());
        jSONObject.put("isRooted", m68504g(context));
        jSONObject.put("properties", m68500c(date, str));
        jSONObject.put("tags", m68501d(list));
        jSONObject.put("libraryInfo", m68499b(libraryInfo));
        return jSONObject;
    }

    /* renamed from: b */
    public static final JSONObject m68499b(C21291b c21291b) throws JSONException {
        if (c21291b == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.KEY_PACKAGE_NAME, c21291b.m68463b());
        jSONObject.put("versionName", c21291b.m68464c());
        jSONObject.put("buildUuid", c21291b.m68462a());
        return jSONObject;
    }

    /* renamed from: c */
    public static final JSONObject m68500c(Date date, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (date != null) {
            jSONObject.put("date", AbstractC20822a.m66678a(date));
        }
        jSONObject.put("board", Build.BOARD);
        jSONObject.put(Constants.KEY_BRAND, Build.BRAND);
        jSONObject.put("cpuABI", TextUtils.join(AVFSCacheConstants.COMMA_SEP, Build.SUPPORTED_ABIS));
        jSONObject.put("device", Build.DEVICE);
        jSONObject.put(CommonUrlParts.MANUFACTURER, Build.MANUFACTURER);
        jSONObject.put("model", Build.MODEL);
        jSONObject.put("cpuCount", String.valueOf(Runtime.getRuntime().availableProcessors()));
        jSONObject.put("osVersionSdkInt", String.valueOf(Build.VERSION.SDK_INT));
        jSONObject.put("osVersionRelease", Build.VERSION.RELEASE);
        if (str != null) {
            jSONObject.put("issueKey", str);
        }
        return jSONObject;
    }

    /* renamed from: d */
    public static final JSONArray m68501d(List list) {
        if (list == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        return jSONArray;
    }

    /* renamed from: e */
    public static final boolean m68502e(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String str = Build.PRODUCT;
        return Intrinsics.areEqual("sdk", str) || Intrinsics.areEqual("google_sdk", str) || string == null;
    }

    /* renamed from: f */
    public static final boolean m68503f() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        int i11 = runningAppProcessInfo.importance;
        return i11 == 100 || i11 == 200;
    }

    /* renamed from: g */
    public static final boolean m68504g(Context context) {
        boolean zM68502e = m68502e(context);
        String str = Build.TAGS;
        if ((zM68502e || str == null || !StringsKt.contains$default((CharSequence) str, (CharSequence) "test-keys", false, 2, (Object) null)) && !new File("/system/app/Superuser.apk").exists()) {
            return !zM68502e && new File("/system/xbin/su").exists();
        }
        return true;
    }
}
