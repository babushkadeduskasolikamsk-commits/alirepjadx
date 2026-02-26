package p538r;

import android.taobao.windvane.config.C0301a;
import java.io.File;
import java.util.List;
import p235g0.AbstractC14661b;
import p418n.AbstractC19262c;
import p662v.C22309a;

/* renamed from: r.h */
/* loaded from: classes3.dex */
public class C20571h {
    public static String TAG = "WVPackageAppTool";

    public static boolean forceOnline() {
        return C0301a.f761b.f42371d == 0;
    }

    public static void forceUpdateApp() {
        uninstallAll();
        C20567d.getInstance().updatePackageAppConfig(null, null, "0");
    }

    public static List<String> getAppsFileList() {
        try {
            return AbstractC19262c.m61833b(new File(C20572i.getInstance().getRootPath()));
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static void uninstallAll() {
        C20572i.getInstance().clearAppsDir();
        C20572i.getInstance().clearTmpDir(null, true);
        C20572i.getInstance().clearZCacheDir();
        C20568e.getInstance().resetConfig();
        C20564a.getInstance().resetConfig();
        C22309a.getLocGlobalConfig().reset();
        AbstractC14661b.m51683m("wv_main_config", "package", "0");
        AbstractC14661b.m51683m("wv_main_config", "prefixes", "0");
    }
}
