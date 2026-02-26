package p497pq;

import android.net.Uri;
import android.text.TextUtils;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;

/* renamed from: pq.q */
/* loaded from: classes4.dex */
public abstract class AbstractC20280q {
    /* renamed from: a */
    public static String m64887a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        String strM64890d = m64890d(str, str2);
        return (TextUtils.isEmpty(strM64890d) || TextUtils.isEmpty(str3)) ? strM64890d : Uri.parse(strM64890d).buildUpon().appendQueryParameter(str2, str3).toString();
    }

    /* renamed from: b */
    public static boolean m64888b() {
        return Boolean.parseBoolean(OrangeConfig.getInstance().getConfig("webview_simple", "enable_multi_webview", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
    }

    /* renamed from: c */
    public static boolean m64889c() {
        return Boolean.parseBoolean(OrangeConfig.getInstance().getConfig("webview_simple", "show_share_action", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
    }

    /* renamed from: d */
    public static String m64890d(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).fragment(uri.getFragment());
        for (String str3 : uri.getQueryParameterNames()) {
            if (!str2.equals(str3)) {
                builder.appendQueryParameter(str3, uri.getQueryParameter(str3));
            }
        }
        return builder.toString();
    }
}
