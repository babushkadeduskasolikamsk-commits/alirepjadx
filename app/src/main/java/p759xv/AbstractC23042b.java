package p759xv;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import p198ew.AbstractC14306b;
import p198ew.AbstractC14308d;

/* renamed from: xv.b */
/* loaded from: classes4.dex */
public abstract class AbstractC23042b {
    /* renamed from: a */
    public static String m72964a(Context context, Authorization.Request request, String str, String str2) throws PackageManager.NameNotFoundException {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(request.optionalScope1)) {
            for (String str3 : request.optionalScope1.split(",")) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(str3 + ",1");
            }
        }
        if (!TextUtils.isEmpty(request.optionalScope0)) {
            for (String str4 : request.optionalScope0.split(",")) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(str4 + ",0");
            }
        }
        return new Uri.Builder().scheme("https").authority(str).path(str2).appendQueryParameter("response_type", "code").appendQueryParameter("redirect_uri", request.redirectUri).appendQueryParameter("client_key", request.getClientKey()).appendQueryParameter("state", request.state).appendQueryParameter("from", "opensdk").appendQueryParameter("scope", request.scope).appendQueryParameter("optionalScope", sb2.toString()).appendQueryParameter("signature", AbstractC14308d.m50461b(AbstractC14308d.m50460a(context, request.getCallerPackage()))).appendQueryParameter("app_identity", AbstractC14306b.m50454a(request.getCallerPackage())).appendQueryParameter("device_platform", ConstantDeviceInfo.APP_PLATFORM).build().toString();
    }
}
