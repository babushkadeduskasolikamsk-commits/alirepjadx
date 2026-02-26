package p662v;

import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateInfoEnum;
import com.aliexpress.module.share.service.ShareConstants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import p235g0.AbstractC14671l;
import p418n.AbstractC19261b;
import p538r.C20568e;
import p538r.C20572i;
import p631u.C21966b;
import p692w.C22604c;
import p692w.C22605d;
import p692w.C22606e;
import p764y.C23079c;
import p764y.C23082f;

/* renamed from: v.d */
/* loaded from: classes3.dex */
public class C22312d {

    /* renamed from: a */
    public static String f66356a = "PackageApp-ZipAppUpdateManager";

    /* renamed from: a */
    public static void m71197a(C22606e c22606e, C22606e c22606e2) {
        if (c22606e == null || !c22606e.isAvailableData()) {
            AbstractC14671l.m51739u(f66356a, "updateAppsInfo: onlineConfig is null or appsMap is null");
            return;
        }
        Iterator<Map.Entry<String, C22604c>> it = c22606e.getAppsTable().entrySet().iterator();
        AbstractC14671l.m51727i(f66356a, "updateAppsInfo: 开始更新所有应用信息[count:" + c22606e.getAppsTable().size() + "]");
        while (it.hasNext()) {
            C22604c value = it.next().getValue();
            c22606e2.putAppInfo2Table(value.name, value);
        }
        c22606e2.f67225v = c22606e.f67225v;
        C22309a.saveGlobalConfigToloc(c22606e2);
    }

    /* renamed from: b */
    public static void m71198b(C22606e c22606e, C22606e c22606e2) {
        C22604c c22604c;
        for (Map.Entry<String, C22604c> entry : c22606e2.getAppsTable().entrySet()) {
            String key = entry.getKey();
            C22604c value = entry.getValue();
            if (key != null && ((c22604c = c22606e.getAppsTable().get(key)) == null || c22604c.installedSeq < value.f67216s)) {
                value.status = C23082f.ZIP_NEWEST;
                value.installedSeq = value.f67216s;
                value.installedVersion = value.f67218v;
                int iCopyUpdateDel = C22311c.getInstance().copyUpdateDel(value, true, false);
                if (iCopyUpdateDel == C22605d.SECCUSS) {
                    C22309a.updateGlobalConfig(value, null, false);
                } else {
                    AbstractC14671l.m51722d(f66356a, "[" + value.name + value.f67218v + "]:预装出错; errorCode: " + iCopyUpdateDel);
                }
            }
        }
    }

    /* renamed from: c */
    public static void m71199c(C22606e c22606e, C22606e c22606e2) {
        if (c22606e2 == null || !c22606e2.isAvailableData()) {
            AbstractC14671l.m51739u(f66356a, "startUpdateApps:[updateApps]  param error .");
        } else {
            m71198b(c22606e, c22606e2);
        }
    }

    public static boolean preloadZipInstall(String str) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        InputStream inputStream = null;
        C20572i.getInstance().clearTmpDir(null, false);
        try {
            try {
                InputStream preloadInputStream = C20572i.getInstance().getPreloadInputStream(str);
                if (preloadInputStream == null) {
                    AbstractC14671l.m51739u(f66356a, "获取预装包失败或者不存在预装包");
                    if (preloadInputStream != null) {
                    }
                    return false;
                }
                C22606e locGlobalConfig = C22309a.getLocGlobalConfig();
                String str2 = C20572i.getInstance().getRootPathTmp() + File.separator + C23082f.APP_PREFIXES_NAME;
                if (locGlobalConfig == null) {
                    locGlobalConfig = new C22606e();
                }
                if (AbstractC19261b.m61830j(preloadInputStream, C20572i.getInstance().getRootPathTmp())) {
                    C22606e globalConfig = C23079c.parseGlobalConfig(C20572i.getInstance().readGlobalConfig(true));
                    m71199c(locGlobalConfig, globalConfig);
                    globalConfig.f67225v = "0";
                    C20568e.getInstance().parseConfig(C20572i.getInstance().readFile(str2));
                    C22309a.saveGlobalConfigToloc(locGlobalConfig);
                    AbstractC14671l.m51739u("ZipAppFileManager", "Preloaded install: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                    try {
                        preloadInputStream.close();
                        return true;
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        return true;
                    }
                }
                AbstractC14671l.m51739u("ZipAppFileManager", "预装解压缩失败");
                try {
                    preloadInputStream.close();
                    return false;
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            } catch (Exception e13) {
                e13.printStackTrace();
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                return false;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
            }
            throw th2;
        }
    }

    public static void startUpdateApps(C22606e c22606e) {
        try {
            if (c22606e == null) {
                AbstractC14671l.m51739u(f66356a, "startUpdateApps: GlobalConfig file parse error or invalid!");
                return;
            }
            C22606e locGlobalConfig = C22309a.getLocGlobalConfig();
            if (ShareConstants.PARAMS_INVALID.equals(c22606e.f67224i) && locGlobalConfig != null && locGlobalConfig.isAvailableData() && c22606e.isAvailableData()) {
                Iterator<Map.Entry<String, C22604c>> it = locGlobalConfig.getAppsTable().entrySet().iterator();
                while (it.hasNext()) {
                    C22604c value = it.next().getValue();
                    C22604c appInfo = c22606e.getAppInfo(value.name);
                    if (appInfo == null || appInfo.getInfo() == ZipUpdateInfoEnum.ZIP_UPDATE_INFO_DELETE) {
                        if (value.getAppType() != ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE) {
                            value.isOptional = true;
                        } else {
                            value.f67215f |= 4096;
                        }
                    }
                }
                C22309a.saveGlobalConfigToloc(locGlobalConfig);
            }
            locGlobalConfig.online_v = c22606e.f67225v;
            m71197a(c22606e, locGlobalConfig);
        } catch (Exception e11) {
            AbstractC14671l.m51722d(f66356a, "startUpdateApps: exception ." + e11.getMessage());
            e11.printStackTrace();
            C21966b.error(C22605d.ERR_APPS_CONFIG_PARSE, e11.getMessage());
        }
    }
}
