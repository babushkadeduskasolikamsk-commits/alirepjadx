package com.aliexpress.module.navigation.service;

import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.aliexpress.module.navigation.AEExecutor;
import com.aliexpress.module.navigation.AbstractC8031h;
import com.aliexpress.module.navigation.C8036m;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.Map;
import p317j0.InterfaceC17370c;
import ss.AbstractC21592d;

/* loaded from: classes.dex */
public class NavigationServiceImpl extends INavigationService {
    @Override // com.aliexpress.module.navigation.service.INavigationService
    public boolean dispatch(Activity activity, Fragment fragment, InterfaceC17370c interfaceC17370c, String str) {
        return AbstractC8031h.m30208g(activity, fragment, interfaceC17370c, str);
    }

    @Override // com.aliexpress.module.navigation.service.INavigationService
    public void getConvertUrlConfig() {
        C8036m.m30215g().m30220e();
    }

    @Override // p548r9.AbstractC20694c
    public void init(Application application) {
    }

    @Override // com.aliexpress.module.navigation.service.INavigationService
    public boolean isValidQRCode(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        if (!str.startsWith("aliexpress://goto") && !str.startsWith("aecmd://webapp/redirect") && !str.startsWith("aecmd://webapp/goto")) {
            return true;
        }
        Uri uri = Uri.parse(str);
        if (uri.getQueryParameter("url") != null) {
            return AbstractC21592d.m69259c(uri.getQueryParameter("url"));
        }
        return true;
    }

    @Override // com.aliexpress.module.navigation.service.INavigationService
    public boolean needStayInAeFromTraffic(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (str.startsWith("http://s.click.aliexpress") || str.startsWith("https://s.click.aliexpress") || str.startsWith("aliexpress://")) {
            try {
                return needStayInAeFromTraffic(Uri.parse(str));
            } catch (Exception e11) {
                AbstractC8190i.m30866d("NavigationService", e11, new Object[0]);
            }
        }
        return true;
    }

    @Override // com.aliexpress.module.navigation.service.INavigationService
    public void putAll(Map<String, String> map) {
        AEExecutor.m30127g(map);
    }

    @Override // com.aliexpress.module.navigation.service.INavigationService
    public boolean needStayInAeFromTraffic(Uri uri) {
        if (uri == null) {
            return true;
        }
        return !"N".equals(uri.getQueryParameter("need_stay"));
    }
}
