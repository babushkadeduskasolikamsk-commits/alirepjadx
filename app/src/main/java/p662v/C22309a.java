package p662v;

import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateInfoEnum;
import java.util.ArrayList;
import p235g0.AbstractC14671l;
import p538r.C20565b;
import p538r.C20570g;
import p692w.C22604c;
import p692w.C22606e;
import p764y.C23082f;
import p764y.C23084h;

/* renamed from: v.a */
/* loaded from: classes3.dex */
public class C22309a {

    /* renamed from: a */
    public static String f66351a = "PackageApp-ConfigManager";

    public static C22606e getLocGlobalConfig() {
        if (C20570g.getWvPackageAppConfig() == null) {
            C20570g.registerWvPackageAppConfig(new C20565b());
        }
        return C20570g.getWvPackageAppConfig().getGlobalConfig();
    }

    public static boolean saveGlobalConfigToloc(C22606e c22606e) {
        if (C20570g.getWvPackageAppConfig() != null) {
            return C20570g.getWvPackageAppConfig().saveLocalConfig(c22606e);
        }
        return false;
    }

    public static boolean updateGlobalConfig(C22604c c22604c, String str, boolean z11) {
        C22604c appInfo;
        try {
            if (c22604c == null && str == null) {
                AbstractC14671l.m51739u(f66351a, "UpdateGlobalConfig:param is null");
                return false;
            }
            if (!z11) {
                getLocGlobalConfig().putAppInfo2Table(c22604c.name, c22604c);
            } else if (c22604c.getInfo() == ZipUpdateInfoEnum.ZIP_UPDATE_INFO_DELETE) {
                getLocGlobalConfig().removeAppInfoFromTable(c22604c.name);
            } else if (c22604c.status == C23082f.ZIP_REMOVED && (appInfo = getLocGlobalConfig().getAppInfo(c22604c.name)) != null) {
                appInfo.installedSeq = 0L;
                appInfo.installedVersion = "0.0";
            }
            if (!saveGlobalConfigToloc(getLocGlobalConfig())) {
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51739u(f66351a, "UpdateGlobalConfig:save to localfile fail  ");
                }
                return false;
            }
            if (C23084h.savaZcacheMapToLoc(getLocGlobalConfig().getZcacheResConfig())) {
                return true;
            }
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51739u(f66351a, "UpdateZcacheConfig:save to localfile fail  ");
            }
            return false;
        } catch (Exception e11) {
            AbstractC14671l.m51722d(f66351a, "updateGlobalConfig:exception  " + e11.getMessage());
            return false;
        }
    }

    public static void updateGlobalConfigAppStatus(C22604c c22604c, int i11) {
        C22604c appInfo = getLocGlobalConfig().getAppInfo(c22604c.name);
        if (appInfo != null) {
            appInfo.status = i11;
        }
        updateGlobalConfig(c22604c, null, false);
    }

    public static void updateZcacheurlMap(String str, ArrayList<String> arrayList) {
        getLocGlobalConfig().addZcacheResConfig(str, arrayList);
    }
}
