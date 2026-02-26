package p550rb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.alibaba.snsauth.user.ins.sdk.p061ui.InsOpenAuthActivity;
import java.util.HashMap;
import java.util.Map;
import p622tb.InterfaceC21833a;
import p642ub.C22197a;
import p739xb.AbstractC22955a;

/* renamed from: rb.a */
/* loaded from: classes4.dex */
public abstract class AbstractC20723a {
    /* renamed from: a */
    public static void m66316a(Context context) {
        AbstractC22955a.m72775b(context);
    }

    /* renamed from: b */
    public static boolean m66317b() {
        InsAccessToken insAccessTokenCurrentToken = InsAccessToken.currentToken();
        return (insAccessTokenCurrentToken == null || insAccessTokenCurrentToken.accessToken == null || insAccessTokenCurrentToken.isExpired()) ? false : true;
    }

    /* renamed from: c */
    public static void m66318c(Activity activity, HashMap map) {
        Intent intent = new Intent(activity, (Class<?>) InsOpenAuthActivity.class);
        if (map != null && map.size() > 0) {
            for (Map.Entry entry : map.entrySet()) {
                intent.putExtra((String) entry.getKey(), (String) entry.getValue());
            }
        }
        activity.startActivityForResult(intent, 0);
    }

    /* renamed from: d */
    public static void m66319d() {
        m66321f();
    }

    /* renamed from: e */
    public static boolean m66320e(int i11, int i12, Intent intent, InterfaceC21833a interfaceC21833a) {
        if (i11 != 0) {
            return false;
        }
        if (i12 != 0) {
            if (i12 == 1 || i12 == 2) {
                interfaceC21833a.mo18855a(new C22197a(intent.getIntExtra("error_code", -101), intent.getStringExtra("error_msg")));
            }
        } else if (intent == null || TextUtils.isEmpty(intent.getStringExtra(InsAccessToken.ACCESS_TOKEN))) {
            interfaceC21833a.mo18855a(new C22197a(-106, "Instagram Other Error"));
        } else {
            interfaceC21833a.onResult(intent.getStringExtra(InsAccessToken.ACCESS_TOKEN));
        }
        return true;
    }

    /* renamed from: f */
    public static void m66321f() {
        InsAccessToken.replaceToken(null);
    }

    /* renamed from: g */
    public static void m66322g(String str, String str2) {
        HashMap map = new HashMap();
        map.put(InsAccessToken.ACCESS_TOKEN, str);
        map.put(InsAccessToken.USER_ID, str2);
        map.put(InsAccessToken.CREATED, String.valueOf(System.currentTimeMillis()));
        map.put(InsAccessToken.EXPIRES_IN, String.valueOf(2592000));
        InsAccessToken.tokenFromParameters(map).save();
    }

    /* renamed from: h */
    public static void m66323h(String str, String str2) {
        m66322g(str, str2);
    }
}
