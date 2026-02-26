package p662v;

import android.os.Build;
import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import android.text.TextUtils;
import com.uc.crashsdk.export.CrashApi;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p142d0.C13871d;
import p202f.C14319a;
import p202f.C14324f;
import p235g0.AbstractC14663d;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14673n;
import p418n.AbstractC19260a;
import p502q.C20327n;
import p538r.C20572i;
import p631u.C21965a;
import p692w.C22602a;
import p692w.C22604c;
import p692w.C22605d;
import p764y.C23081e;
import p764y.C23082f;
import p764y.C23084h;

/* renamed from: v.c */
/* loaded from: classes.dex */
public class C22311c {

    /* renamed from: c */
    public static String f66352c = "ZCache_2";

    /* renamed from: d */
    public static C22311c f66353d;

    /* renamed from: a */
    public boolean f66354a = false;

    /* renamed from: b */
    public C20572i f66355b;

    /* renamed from: v.c$a */
    /* loaded from: classes3.dex */
    public static class a implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return file.isDirectory();
        }
    }

    public static synchronized C22311c getInstance() {
        try {
            if (f66353d == null) {
                f66353d = new C22311c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f66353d;
    }

    public static HashSet<String> getUrlsByAppName(String str) {
        C22602a appResConfig;
        HashSet<String> hashSet = new HashSet<>();
        if (!TextUtils.isEmpty(str)) {
            try {
                C22604c appInfo = C22309a.getLocGlobalConfig().getAppInfo(str);
                if (appInfo != null) {
                    String zipResAbsolutePath = C20572i.getInstance().getZipResAbsolutePath(appInfo, C23082f.APP_RES_NAME, false);
                    if (!TextUtils.isEmpty(zipResAbsolutePath)) {
                        String file = C20572i.getInstance().readFile(zipResAbsolutePath);
                        if (!TextUtils.isEmpty(file) && (appResConfig = C23084h.parseAppResConfig(file, true)) != null) {
                            Iterator<Map.Entry<String, C22602a.a>> it = appResConfig.mResfileMap.entrySet().iterator();
                            while (it.hasNext()) {
                                String str2 = it.next().getValue().url;
                                if (!TextUtils.isEmpty(str2) && !str2.endsWith(".wvc")) {
                                    hashSet.add(str2.replace("http://", "https://"));
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return hashSet;
    }

    public static boolean parseUrlMappingInfo(C22604c c22604c, boolean z11, boolean z12) {
        if (c22604c == null) {
            return false;
        }
        if (c22604c.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE) {
            AbstractC14671l.m51719a(f66352c, "zcache not need parse appinfo.wvc");
            return true;
        }
        String zipAppRes = z11 ? C20572i.getInstance().readZipAppRes(c22604c, C23082f.APP_INFO_NAME, true) : C20572i.getInstance().readFile(C20572i.getInstance().getNewZipResAbsolutePath(c22604c, C23082f.APP_INFO_NAME, false));
        if (TextUtils.isEmpty(zipAppRes)) {
            if (c22604c.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP) {
                c22604c.mappingUrl = "//h5." + C14319a.f42264v.getValue() + ".taobao.com/app/" + c22604c.name + "/";
            }
            if (c22604c.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE2) {
                return false;
            }
            AbstractC14671l.m51727i(f66352c, "parseUrlMappingInfo fail. appinfo.wvc is empty.");
            return true;
        }
        try {
            JSONObject jSONObject = new JSONObject(zipAppRes);
            jSONObject.optString("appMonitor");
            String strOptString = jSONObject.optString("mappingUrl");
            if (TextUtils.isEmpty(strOptString)) {
                AbstractC14671l.m51739u(f66352c, c22604c.name + " mappingUrl is empty!");
            } else {
                c22604c.mappingUrl = strOptString;
                AbstractC14671l.m51727i(f66352c, c22604c.name + " : mappingUrl : " + strOptString);
            }
            if (c22604c.folders == null) {
                c22604c.folders = new ArrayList<>();
                AbstractC14671l.m51722d(f66352c + "-Folders", "create empty folders: " + c22604c.name);
            }
            if (z12) {
                AbstractC14671l.m51722d(f66352c + "-Folders", "Override update, folders should be clear");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("removedFolders");
            if (jSONArrayOptJSONArray != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    String string = jSONArrayOptJSONArray.get(i11).toString();
                    if (c22604c.folders.contains(string)) {
                        c22604c.folders.remove(string);
                        AbstractC14671l.m51719a(f66352c + "-Folders", c22604c.name + " : remvoe folder : " + string);
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("addFolders");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                    String string2 = jSONArrayOptJSONArray2.get(i12).toString();
                    if (!c22604c.folders.contains(string2)) {
                        c22604c.folders.add(string2);
                    }
                    AbstractC14671l.m51719a(f66352c + "-Folders", c22604c.name + " : add folder : " + string2);
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("removedRes");
            if (jSONArrayOptJSONArray3 != null && strOptString != null) {
                for (int i13 = 0; i13 < jSONArrayOptJSONArray3.length(); i13++) {
                    String string3 = jSONArrayOptJSONArray3.get(i13).toString();
                    if (zipAppRes != null) {
                        String zipResAbsolutePath = C20572i.getInstance().getZipResAbsolutePath(c22604c, string3, false);
                        if (TextUtils.isEmpty(zipResAbsolutePath)) {
                            break;
                        }
                        File file = new File(zipResAbsolutePath);
                        if (file.exists()) {
                            boolean zM61813a = AbstractC19260a.m61813a(file);
                            String str = f66352c;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(c22604c.name);
                            sb2.append(" : delete res:");
                            sb2.append(zipResAbsolutePath);
                            sb2.append(" : ");
                            sb2.append(zM61813a ? "sussess!" : "failed!");
                            AbstractC14671l.m51727i(str, sb2.toString());
                        }
                    }
                }
            }
            try {
                File file2 = new File(C20572i.getInstance().getZipRootDir(c22604c, false));
                if (file2.exists() && file2.isDirectory()) {
                    String[] list = file2.list(new a());
                    int length = list == null ? 0 : list.length;
                    AbstractC14671l.m51722d(f66352c + "-Folders", c22604c.name + " local existed " + length + " dirs.");
                    if (list != null && length != c22604c.folders.size()) {
                        AbstractC14671l.m51722d(f66352c + "-Folders", "ZCache: folders index does not match the local files, indexed [" + c22604c.folders.size() + "], local existed [" + length + "]");
                        c22604c.localFolders.clear();
                        c22604c.localFolders.addAll(Arrays.asList(list));
                        if (C20327n.getWvMonitorInterface() != null) {
                            C20327n.getPackageMonitorInterface().commitFail("WrongFolderIndex", -1, c22604c.name + " / " + c22604c.f67218v + " [" + c22604c.folders.size() + "," + length + "]", c22604c.getZipUrl());
                        }
                    }
                }
            } catch (Throwable th2) {
                AbstractC14671l.m51740v(f66352c + "-Folders", "Check folders", th2, new Object[0]);
            }
        } catch (Exception unused) {
            if (c22604c.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE2) {
                return false;
            }
        }
        return true;
    }

    public static boolean validInstallZipPackage(C22604c c22604c, boolean z11, boolean z12) {
        try {
            String zipAppRes = C20572i.getInstance().readZipAppRes(c22604c, C23082f.APP_RES_NAME, z12);
            if (TextUtils.isEmpty(zipAppRes)) {
                AbstractC14671l.m51739u(f66352c, "validZipPackage fail. appres is empty.");
                return false;
            }
            C22602a appResConfig = C23084h.parseAppResConfig(zipAppRes, true);
            if (appResConfig == null) {
                AbstractC14671l.m51739u(f66352c, "validZipPackage fail. AppResInfo valid fail.");
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, C22602a.a> entry : appResConfig.mResfileMap.entrySet()) {
                String str = entry.getValue().f67209v;
                String key = entry.getKey();
                if (c22604c != null && ZipAppTypeEnum.ZIP_APP_TYPE_PACKAGEAPP != c22604c.getAppType()) {
                    arrayList.add(key);
                }
                if (!TextUtils.isEmpty(str)) {
                    byte[] zipAppResByte = C20572i.getInstance().readZipAppResByte(c22604c, key, z12);
                    if (zipAppResByte == null || zipAppResByte.length < 1) {
                        if (z11) {
                            return false;
                        }
                    } else if (str.equals(AbstractC14663d.m51688d(zipAppResByte))) {
                    }
                }
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51719a(f66352c, key + "[invalid]" + str);
                }
                return false;
            }
            if (c22604c != null && ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE == c22604c.getAppType()) {
                if (!z11) {
                    ArrayList<String> arrayList2 = C22309a.getLocGlobalConfig().getZcacheResConfig().get(c22604c.name);
                    for (int i11 = 0; arrayList2 != null && i11 < arrayList2.size(); i11++) {
                        arrayList.add(arrayList2.get(i11));
                    }
                }
                C22309a.updateZcacheurlMap(c22604c.name, arrayList);
            }
            return true;
        } catch (Exception e11) {
            AbstractC14671l.m51722d(f66352c, "validZipPackage fail. parse config fail: " + e11.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public final void m71193a(C22604c c22604c, boolean z11) {
        if (z11) {
            return;
        }
        boolean zRenameTo = new File(C20572i.getInstance().getZipResAbsolutePath(c22604c, C23082f.APP_RES_NAME, true)).renameTo(new File(C20572i.getInstance().getZipResAbsolutePath(c22604c, C23082f.APP_RES_INC_NAME, true)));
        String str = f66352c;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c22604c.name);
        sb2.append(" : appResFile changeName : ");
        sb2.append(zRenameTo ? "sussess!" : "failed!");
        AbstractC14671l.m51719a(str, sb2.toString());
    }

    /* renamed from: b */
    public final int m71194b(C22604c c22604c, String str, boolean z11) {
        if (c22604c == null || TextUtils.isEmpty(str)) {
            AbstractC14671l.m51739u(f66352c, "install: check fail :appInfo is null or destFile is null");
            C21965a.error(c22604c, C22605d.ERR_PARAM, "ErrorMsg = ERR_PARAM");
            return C22605d.ERR_PARAM;
        }
        String strUnZipToTmp = this.f66355b.unZipToTmp(c22604c, str);
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51727i(f66352c, "install: unZipToTmp :[" + c22604c.name + StringUtils.PROCESS_POSTFIX_DELIMITER + strUnZipToTmp + "]");
        }
        if (c22604c.isPreViewApp) {
            C13871d.m49175c().m49180f(6005, strUnZipToTmp);
        }
        if ("success".equals(strUnZipToTmp)) {
            return copyUpdateDel(c22604c, z11, false);
        }
        C21965a.error(c22604c, C22605d.ERR_FILE_UNZIP, "ErrorMsg = ERR_FILE_UNZIP : " + strUnZipToTmp);
        return C22605d.ERR_FILE_UNZIP;
    }

    /* renamed from: c */
    public final int m71195c(C22604c c22604c, String str, boolean z11) {
        if (c22604c == null || TextUtils.isEmpty(str)) {
            AbstractC14671l.m51739u(f66352c, "install: check fail :appInfo is null or destFile is null");
            C21965a.error(c22604c, C22605d.ERR_PARAM, "ErrorMsg = ERR_PARAM");
            return C22605d.ERR_PARAM;
        }
        File file = new File(str);
        try {
            CrashApi.getInstance().addHeaderInfo("wv_zip_url", str);
            CrashApi.getInstance().addHeaderInfo("device_identifier", Build.BRAND + "@" + Build.VERSION.RELEASE);
            CrashApi crashApi = CrashApi.getInstance();
            C14324f c14324f = C0301a.f761b;
            crashApi.addHeaderInfo("config_version", c14324f.f42367a);
            CrashApi.getInstance().addHeaderInfo("zip_degrade_config", c14324f.f42350J + " / " + c14324f.f42351K);
        } catch (Throwable unused) {
        }
        if (c22604c.isPreViewApp) {
            C13871d.m49175c().m49180f(6005, "");
        }
        if (m71196d(c22604c, str, C20572i.getInstance().getNewRootDir(c22604c), z11) != C22605d.SECCUSS) {
            C21965a.error(c22604c, C22605d.ERR_FILE_UNZIP, "ErrorMsg = ERR_FILE_UNZIP : ");
            return C22605d.ERR_FILE_UNZIP;
        }
        AbstractC14671l.m51727i(f66352c, "unZip :[" + c22604c.name + StringUtils.PROCESS_POSTFIX_DELIMITER + "success]");
        if (file.exists()) {
            file.delete();
            AbstractC14671l.m51719a(f66352c, "Delete temp file:" + str);
        }
        return copyUpdateDel(c22604c, z11, true);
    }

    public int copyUpdateDel(C22604c c22604c, boolean z11, boolean z12) {
        String str = z11 ? "install" : "upgrade";
        try {
            AbstractC14671l.m51727i(f66352c, str + " app:[" + c22604c.name + "]");
            if (!z12) {
                boolean zValidInstallZipPackage = validInstallZipPackage(c22604c, z11, true);
                if (c22604c.isPreViewApp) {
                    c22604c.isPreViewApp = false;
                    C13871d.m49175c().m49180f(6006, Boolean.valueOf(zValidInstallZipPackage), Long.valueOf(c22604c.f67216s), c22604c.name);
                }
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51719a(f66352c, str + ": validZipPackage :[" + c22604c.name + StringUtils.PROCESS_POSTFIX_DELIMITER + zValidInstallZipPackage + "]");
                }
                if (!zValidInstallZipPackage) {
                    C21965a.error(c22604c, C22605d.ERR_CHECK_ZIP, c22604c.f67218v.equals(c22604c.installedVersion) + StringUtils.PROCESS_POSTFIX_DELIMITER + c22604c.f67216s + "ErrorMsg = ERR_CHECK_ZIP");
                    return C22605d.ERR_CHECK_ZIP;
                }
            }
            if (!parseUrlMappingInfo(c22604c, !z12, z11)) {
                C21965a.error(c22604c, C22605d.ERR_FILE_READ, "ErrorMsg = ERR_FILE_READ_MAPPINGINFO");
                return C22605d.ERR_FILE_READ;
            }
            if (!z12) {
                m71193a(c22604c, z11);
            }
            if (!z12) {
                boolean zCopyZipApp = this.f66355b.copyZipApp(c22604c);
                AbstractC14671l.m51727i(f66352c, str + ": copyZipApp :[" + c22604c.name + StringUtils.PROCESS_POSTFIX_DELIMITER + zCopyZipApp + "]");
                if (!zCopyZipApp) {
                    C21965a.error(c22604c, C22605d.ERR_FILE_COPY, "ErrorMsg = ERR_FILE_COPY");
                    return C22605d.ERR_FILE_COPY;
                }
            }
            c22604c.status = C23082f.ZIP_NEWEST;
            boolean zUpdateGlobalConfig = C22309a.updateGlobalConfig(c22604c, null, false);
            AbstractC14671l.m51727i(f66352c, str + ": UpdateGlobalConfig :[" + c22604c.name + StringUtils.PROCESS_POSTFIX_DELIMITER + zUpdateGlobalConfig + "]");
            if (!zUpdateGlobalConfig) {
                C21965a.error(c22604c, C22605d.ERR_FILE_SAVE, "ErrorMsg = ERR_FILE_SAVE");
                return C22605d.ERR_FILE_SAVE;
            }
            boolean zDeleteHisZipApp = this.f66355b.deleteHisZipApp(c22604c);
            AbstractC14671l.m51727i(f66352c, str + ": deleteHisZipApp :" + zDeleteHisZipApp);
            return C22605d.SECCUSS;
        } catch (Exception e11) {
            C21965a.error(c22604c, C22605d.ERR_SYSTEM, "ErrorMsg = ERR_SYSTEM : " + e11.getMessage());
            AbstractC14671l.m51722d(f66352c, "copyUpdateDel Exception:" + e11.getMessage());
            return C22605d.ERR_SYSTEM;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x043d A[Catch: IOException -> 0x0441, TryCatch #9 {IOException -> 0x0441, blocks: (B:175:0x0438, B:177:0x043d, B:181:0x0445, B:183:0x044a), top: B:201:0x0438 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0445 A[Catch: IOException -> 0x0441, TryCatch #9 {IOException -> 0x0441, blocks: (B:175:0x0438, B:177:0x043d, B:181:0x0445, B:183:0x044a), top: B:201:0x0438 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x044a A[Catch: IOException -> 0x0441, TRY_LEAVE, TryCatch #9 {IOException -> 0x0441, blocks: (B:175:0x0438, B:177:0x043d, B:181:0x0445, B:183:0x044a), top: B:201:0x0438 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m71196d(p692w.C22604c r20, java.lang.String r21, java.lang.String r22, boolean r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1130
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p662v.C22311c.m71196d(w.c, java.lang.String, java.lang.String, boolean):int");
    }

    public synchronized boolean init() {
        if (this.f66354a) {
            return true;
        }
        AbstractC14671l.m51719a(f66352c, "init: zipapp init start .");
        C20572i c20572i = C20572i.getInstance();
        this.f66355b = c20572i;
        boolean zCreateZipAppInitDir = c20572i.createZipAppInitDir();
        AbstractC14671l.m51727i(f66352c, "init: zipapp init finished .isSuccess=" + zCreateZipAppInitDir);
        this.f66354a = zCreateZipAppInitDir;
        return zCreateZipAppInitDir;
    }

    public int install(C22604c c22604c, String str, boolean z11, boolean z12) {
        AbstractC14671l.m51727i(f66352c, "zcache speed = [" + z12 + "]");
        return z12 ? m71195c(c22604c, str, z11) : m71194b(c22604c, str, z11);
    }

    public int unInstall(C22604c c22604c) {
        try {
            if (!this.f66355b.deleteZipApp(c22604c, false)) {
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51739u(f66352c, "unInstall: deleteZipApp :fail [" + c22604c.name + "]");
                }
                return C22605d.ERR_FILE_DEL;
            }
            boolean zUpdateGlobalConfig = C22309a.updateGlobalConfig(c22604c, null, true);
            if (zUpdateGlobalConfig) {
                C22309a.getLocGlobalConfig().removeZcacheRes(c22604c.name);
                return C22605d.SECCUSS;
            }
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51739u(f66352c, "unInstall: updateGlobalConfig :fail [" + c22604c.name + zUpdateGlobalConfig + "]");
            }
            return C22605d.ERR_FILE_SAVE;
        } catch (Exception e11) {
            AbstractC14671l.m51722d(f66352c, "unInstall Exception:" + e11.getMessage());
            return C22605d.ERR_SYSTEM;
        }
    }

    public int validRunningZipPackage(String str) {
        try {
            String file = C20572i.getInstance().readFile(str);
            if (TextUtils.isEmpty(file)) {
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51719a(f66352c, "validZipPackage fail. appres is empty.patch=" + str);
                }
                return C22605d.ERR_NOTFOUND_APPRES;
            }
            C22602a appResConfig = C23084h.parseAppResConfig(file, true);
            if (appResConfig == null) {
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51719a(f66352c, "validZipPackage fail. AppResInfo valid fail.");
                }
                return C22605d.ERR_VERIFY_APPRES;
            }
            Iterator<Map.Entry<String, C22602a.a>> it = appResConfig.mResfileMap.entrySet().iterator();
            while (it.hasNext()) {
                C22602a.a value = it.next().getValue();
                C23081e.getInstance().put(AbstractC14673n.m51745a(value.url), value.f67209v, value.headers);
            }
            return C22605d.SECCUSS;
        } catch (Exception unused) {
            return C22605d.ERR_VERIFY_APPRES;
        }
    }
}
