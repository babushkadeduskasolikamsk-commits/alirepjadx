package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.util.Pair;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.internal.utility.C13256h;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.uc.webview.export.internal.setup.bt */
/* loaded from: classes5.dex */
public class C13194bt {
    public static final String ASSETS_DIR = "assets";
    public static final String RES_PAKS_DIR_NAME = "paks";

    /* renamed from: a */
    private static final String[] f39290a = {"webviewuc"};

    /* renamed from: b */
    private static final String[] f39291b = {"imagehelper"};

    /* renamed from: c */
    private Context f39292c;
    public String coreCode;
    public final Pair<String, String> coreImplModule;
    public final String dataDir;
    public final String disabledFilePath;
    public String mainLibrary;
    public final String pkgName;
    public final String resDirPath;
    public final Pair<String, String> sdkShellModule;
    public final String soDirPath;
    public boolean isFromDisk = false;
    public ClassLoader mSdkShellClassLoader = null;
    public ClassLoader mCoreClassLoader = null;

    /* renamed from: d */
    private HashMap<String, String> f39293d = new HashMap<>();

    public C13194bt(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z11, boolean z12) throws UCSetupException {
        String str9 = null;
        this.mainLibrary = null;
        this.coreCode = "";
        Log.m47241d("UCMPackageInfo", "UCMPackageInfo, dataDir: " + str4 + ", pkgName: " + str + ", soDirPath: " + str2 + ", resDirPath: " + str3 + ", sdkShellPath: " + str5);
        String strM47419f = C13264p.m47419f(str2);
        String strM47419f2 = C13264p.m47419f(str3);
        String strM47419f3 = C13264p.m47419f(str4);
        String strM47419f4 = C13264p.m47419f(str5);
        String strM47419f5 = C13264p.m47419f(str7);
        String strM47419f6 = C13264p.m47419f(str8);
        this.f39292c = context.getApplicationContext();
        this.pkgName = str;
        this.soDirPath = strM47419f;
        strM47419f2 = z11 ? C13264p.m47381a(context, strM47419f3, strM47419f2) : strM47419f2;
        if (strM47419f2 == null) {
            strM47419f2 = null;
        } else if (!strM47419f2.endsWith("/")) {
            strM47419f2 = strM47419f2 + "/";
        }
        this.resDirPath = strM47419f2;
        if (C13264p.m47420f()) {
            this.dataDir = strM47419f3;
            this.disabledFilePath = C13264p.m47422g();
            this.sdkShellModule = null;
            if (C13264p.m47395a(strM47419f5)) {
                this.coreImplModule = null;
            } else {
                this.coreImplModule = new Pair<>(strM47419f5, strM47419f6);
            }
        } else if (strM47419f3 != null) {
            File fileM47397b = C13264p.m47397b(strM47419f6 == null ? C13264p.m47376a(context, "odexs") : new File(strM47419f6), C13264p.m47418e(C13264p.m47399b(context, strM47419f3)));
            this.dataDir = strM47419f3;
            this.disabledFilePath = strM47419f3 + "/e1df430e25e9dacb26ead508abb3413f";
            this.sdkShellModule = new Pair<>(z11 ? C13264p.m47400b(context, strM47419f3, strM47419f4) : strM47419f4, fileM47397b.getAbsolutePath());
            this.coreImplModule = new Pair<>(z11 ? C13264p.m47400b(context, strM47419f3, strM47419f5) : strM47419f5, fileM47397b.getAbsolutePath());
        } else {
            this.dataDir = null;
            this.disabledFilePath = C13264p.m47422g();
            this.sdkShellModule = null;
            this.coreImplModule = null;
        }
        String strM47419f7 = C13264p.m47395a(strM47419f) ? C13264p.m47419f(context.getApplicationInfo().nativeLibraryDir) : strM47419f;
        for (String str10 : f39290a) {
            File file = new File(strM47419f7, "lib" + str10 + ".so");
            if (file.exists() && (file.lastModified() <= 0 || file.lastModified() > 0)) {
                str9 = str10;
            }
        }
        if (str9 == null && !C13264p.m47395a(strM47419f)) {
            throw new UCSetupException(3001, String.format("Main so file U4 [%s] not exists.", "webviewuc"));
        }
        if (z12) {
            return;
        }
        this.mainLibrary = str9;
        String str11 = "webviewuc".equals(str9) ? "u4" : this.mainLibrary == null ? "null" : "error";
        this.coreCode = str11;
        if (str11.equals("u4")) {
            for (String str12 : f39291b) {
                File file2 = new File(context.getApplicationInfo().nativeLibraryDir, "lib" + str12 + ".so");
                File file3 = new File(strM47419f7, "lib" + str12 + ".so");
                if (file2.exists()) {
                    long jLastModified = file2.lastModified();
                    if (!file3.exists() || file3.lastModified() < jLastModified) {
                        C13264p.m47378a(file2, file3, file3);
                    }
                }
            }
        }
    }

    public String getDirAlias(Context context) {
        Object obj;
        String str;
        Pair<String, String> pair = this.coreImplModule;
        return (pair == null || (obj = pair.first) == null || (str = (String) obj) == null) ? "nul" : str.startsWith(C13264p.m47376a(context, "decompresses2").getAbsolutePath()) ? "dec" : str.startsWith(C13264p.m47376a(context, "updates").getAbsolutePath()) ? "upd" : str.startsWith(C13264p.m47376a(context, "kjlinks").getAbsolutePath()) ? "kjl" : str.startsWith(C13264p.m47376a(context, "kjcopies").getAbsolutePath()) ? "kjc" : str.startsWith(C13264p.m47376a(context, "repairs").getAbsolutePath()) ? "rep" : "oth";
    }

    public Map<String, String> getFileHashs() throws IOException {
        HashMap map = new HashMap(16);
        Pair<String, String> pair = this.coreImplModule;
        if (pair == null || pair.first == null) {
            map.put("core", "null");
        } else {
            File file = new File((String) this.coreImplModule.first);
            map.put(file.getName(), UCCyclone.hashFileContents(file, UCCyclone.MessageDigestType.MD5));
        }
        Pair<String, String> pair2 = this.sdkShellModule;
        if (pair2 == null || pair2.first == null) {
            map.put("sdk_shell", "null");
        } else {
            File file2 = new File((String) this.sdkShellModule.first);
            map.put(file2.getName(), UCCyclone.hashFileContents(file2, UCCyclone.MessageDigestType.MD5));
        }
        String str = this.soDirPath;
        if (C13264p.m47395a(str)) {
            str = this.f39292c.getApplicationInfo().nativeLibraryDir;
        }
        if (str == null) {
            map.put("so_path", "null");
            return map;
        }
        File file3 = new File(str);
        if (!file3.isDirectory()) {
            map.put("so_dir", "null");
            return map;
        }
        String[][] strArrM47304d = C13256h.m47304d(this.mSdkShellClassLoader);
        if (strArrM47304d == null) {
            map.put("NativeLibraries", "null");
            return map;
        }
        for (String[] strArr : strArrM47304d) {
            String str2 = strArr[0];
            C13264p.m47414d(strArr[1]);
            String str3 = strArr[2];
            String strHashFileContents = UCCyclone.hashFileContents(new File(file3, str2), UCCyclone.MessageDigestType.MD5);
            if (C13264p.m47395a(str3) || str3.equals(strHashFileContents)) {
                map.put(str2, "ok");
            } else {
                map.put(str2, strHashFileContents);
            }
        }
        return map;
    }

    public String getInitInfo(String str) {
        String str2;
        synchronized (this.f39293d) {
            str2 = this.f39293d.get(str);
        }
        return str2;
    }

    public boolean quickPathReady() {
        return this.isFromDisk;
    }

    public C13194bt setInitInfo(String str, String str2) {
        synchronized (this.f39293d) {
            this.f39293d.put(str, str2);
        }
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("quick=" + this.isFromDisk);
        sb2.append("\npkgName=" + this.pkgName);
        sb2.append("\ndisbaledPath=" + this.disabledFilePath);
        sb2.append("\nsoDir=" + this.soDirPath);
        sb2.append("\nassetsDir=" + this.resDirPath);
        sb2.append("\ndataDir=" + this.dataDir);
        sb2.append("\nmainLib=" + this.mainLibrary);
        sb2.append("\ncore=" + this.coreCode);
        sb2.append("\n\nucbsLoader=" + C13194bt.class.getClassLoader());
        sb2.append("\n\nshellLoader=" + this.mSdkShellClassLoader);
        StringBuilder sb3 = new StringBuilder("\n\ncoreLoader=");
        ClassLoader classLoaderM47026e = this.mCoreClassLoader;
        if (classLoaderM47026e == null) {
            classLoaderM47026e = C13153af.m47026e();
        }
        sb3.append(classLoaderM47026e);
        sb2.append(sb3.toString());
        sb2.append("\n");
        if (this.sdkShellModule != null) {
            sb2.append("\nshellPath=[");
            sb2.append((String) this.sdkShellModule.first);
            sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb2.append((String) this.sdkShellModule.second);
            sb2.append("]");
        } else {
            sb2.append("\nshellPath=[null]");
        }
        if (this.coreImplModule != null) {
            sb2.append("\ncorePath=[");
            sb2.append((String) this.coreImplModule.first);
            sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb2.append((String) this.coreImplModule.second);
            sb2.append("]");
        } else {
            sb2.append("\ncorePath=[null]");
        }
        return sb2.toString();
    }
}
