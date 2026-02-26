package com.taobao.wireless.security.preinstall;

import android.content.Context;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.initialize.C4554a;
import com.alibaba.wireless.security.open.initialize.IInitializeComponent;

/* loaded from: classes5.dex */
public final class PreInstallSecurityGuardInitializer {
    private PreInstallSecurityGuardInitializer() {
    }

    public static int Initialize(Context context) {
        return Initialize(context, null);
    }

    public static int Initialize(Context context, String str) {
        try {
            IInitializeComponent initializer = SecurityGuardManager.getInitializer();
            if (initializer == null || !(initializer instanceof C4554a)) {
                return 1;
            }
            return ((C4554a) initializer).m19115a(context, str, false);
        } catch (SecException e11) {
            e11.printStackTrace();
            return 1;
        }
    }
}
