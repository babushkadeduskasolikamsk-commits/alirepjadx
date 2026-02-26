package p252h;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.api.WVDevelopTool;

/* renamed from: h.a */
/* loaded from: classes.dex */
public abstract class AbstractC14981a {

    /* renamed from: a */
    public static boolean f44286a = false;

    /* renamed from: a */
    public static synchronized void m52391a() {
        if (!f44286a) {
            WVPluginManager.registerPlugin("WVDevelopTool", (Class<? extends WVApiPlugin>) WVDevelopTool.class);
            f44286a = true;
        }
    }
}
