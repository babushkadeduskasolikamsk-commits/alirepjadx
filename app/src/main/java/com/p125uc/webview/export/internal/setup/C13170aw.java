package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.content.SharedPreferences;
import com.p125uc.webview.export.CDParamKeys;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.utility.C13258j;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.setup.aw */
/* loaded from: classes5.dex */
public class C13170aw extends UCSubSetupTask<C13170aw, C13170aw> {

    /* renamed from: a */
    private static final String f39218a = "aw";

    /* renamed from: b */
    private static Object f39219b = new Object();

    /* renamed from: com.uc.webview.export.internal.setup.aw$a */
    public static class a {

        /* renamed from: A */
        private static long f39220A = 0;

        /* renamed from: B */
        private static long f39221B = 0;

        /* renamed from: C */
        private static long f39222C = 0;

        /* renamed from: D */
        private static long f39223D = 0;

        /* renamed from: E */
        private static long f39224E = 0;

        /* renamed from: F */
        private static long f39225F = 0;

        /* renamed from: G */
        private static long f39226G = 0;

        /* renamed from: H */
        private static long f39227H = 0;

        /* renamed from: I */
        private static long f39228I = 0;

        /* renamed from: J */
        private static long f39229J = 0;

        /* renamed from: a */
        private static long f39230a = 1;

        /* renamed from: b */
        private static long f39231b = 2;

        /* renamed from: c */
        private static long f39232c = 4;

        /* renamed from: d */
        private static long f39233d = 8;

        /* renamed from: e */
        private static long f39234e = 16;

        /* renamed from: f */
        private static long f39235f = 32;

        /* renamed from: g */
        private static long f39236g = 64;

        /* renamed from: h */
        private static long f39237h = 128;

        /* renamed from: i */
        private static long f39238i = 256;

        /* renamed from: j */
        private static long f39239j = 512;

        /* renamed from: k */
        private static long f39240k = 1024;

        /* renamed from: l */
        private static long f39241l = 2048;

        /* renamed from: m */
        private static long f39242m = 4096;

        /* renamed from: n */
        private static long f39243n = 8192;

        /* renamed from: o */
        private static long f39244o = 16384;

        /* renamed from: p */
        private static long f39245p = 32768;

        /* renamed from: q */
        private static long f39246q;

        /* renamed from: r */
        private static long f39247r;

        /* renamed from: s */
        private static long f39248s;

        /* renamed from: t */
        private static long f39249t;

        /* renamed from: u */
        private static long f39250u;

        /* renamed from: v */
        private static long f39251v;

        /* renamed from: w */
        private static long f39252w;

        /* renamed from: x */
        private static long f39253x;

        /* renamed from: y */
        private static long f39254y;

        /* renamed from: z */
        private static long f39255z;

        static {
            long j11 = 1 << 1;
            f39246q = j11;
            f39247r = j11 << 1;
            f39248s = j11 << 2;
            f39249t = j11 << 3;
            f39250u = j11 << 4;
            long j12 = 1 << 1;
            f39251v = j12;
            f39252w = j12 << 1;
            f39253x = j12 << 2;
            f39254y = j12 << 3;
            f39255z = j12 << 4;
            long j13 = 1 << 1;
            f39220A = j13;
            f39221B = j13 << 1;
            f39222C = j13 << 2;
            f39223D = j13 << 3;
            f39224E = j13 << 4;
            f39225F = j13 << 5;
            f39226G = j13 << 6;
            f39227H = j13 << 7;
            f39228I = j13 << 8;
            f39229J = j13 << 9;
        }

        private a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:153:0x0700, code lost:
        
            r3 = r29;
            r28 = r22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:156:0x0712, code lost:
        
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_TO_SDCARD_TASK_RESULT_TIMECOST, java.lang.Long.toString(r19));
         */
        /* JADX WARN: Code restructure failed: missing block: B:157:0x071b, code lost:
        
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_TO_SDCARD_TASK_RESULT_PROCESS, java.lang.Long.toString(r1));
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_TO_SDCARD_TASK_RESULT_EXCEPIION, java.lang.Long.toString(r34));
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_TO_SDCARD_TASK_RESULT_AUTHORITY, java.lang.Long.toString(r32));
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_TO_SDCARD_TASK_RESULT_DELETE, java.lang.Long.toString(r2));
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_TO_SDCARD_TASK_RESULT_PRECONDITION, java.lang.Long.toString(r22));
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_TO_SDCARD_TASK_RESULT_COPY, java.lang.Long.toString(r9));
         */
        /* JADX WARN: Code restructure failed: missing block: B:158:0x0749, code lost:
        
            if (r9 != com.p125uc.webview.export.internal.setup.C13170aw.a.f39221B) goto L160;
         */
        /* JADX WARN: Code restructure failed: missing block: B:159:0x074b, code lost:
        
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_SUCCESS_PV);
         */
        /* JADX WARN: Code restructure failed: missing block: B:161:0x0753, code lost:
        
            if (r9 != com.p125uc.webview.export.internal.setup.C13170aw.a.f39226G) goto L163;
         */
        /* JADX WARN: Code restructure failed: missing block: B:162:0x0755, code lost:
        
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_HAS_EXISTS_PV);
         */
        /* JADX WARN: Code restructure failed: missing block: B:163:0x0759, code lost:
        
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_OTHER_PV);
         */
        /* JADX WARN: Code restructure failed: missing block: B:164:0x075c, code lost:
        
            com.p125uc.webview.export.internal.utility.Log.m47241d(com.p125uc.webview.export.internal.setup.C13170aw.f39218a, ".shareCoreDecFile fProcessStat: " + r1);
            com.p125uc.webview.export.internal.utility.Log.m47241d(com.p125uc.webview.export.internal.setup.C13170aw.f39218a, ".shareCoreDecFile fProcessStatExp: " + r34);
            com.p125uc.webview.export.internal.utility.Log.m47241d(com.p125uc.webview.export.internal.setup.C13170aw.f39218a, ".shareCoreDecFile fSdcardAuthoryStat: " + r32);
            com.p125uc.webview.export.internal.utility.Log.m47241d(com.p125uc.webview.export.internal.setup.C13170aw.f39218a, r2 + r2);
            com.p125uc.webview.export.internal.utility.Log.m47241d(com.p125uc.webview.export.internal.setup.C13170aw.f39218a, r30 + r22);
            r0 = com.p125uc.webview.export.internal.setup.C13170aw.f39218a;
            r1 = new java.lang.StringBuilder(r29);
         */
        /* JADX WARN: Code restructure failed: missing block: B:171:0x080d, code lost:
        
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_TO_SDCARD_TASK_RESULT_PROCESS, java.lang.Long.toString(r1));
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_TO_SDCARD_TASK_RESULT_EXCEPIION, java.lang.Long.toString(r34));
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_TO_SDCARD_TASK_RESULT_AUTHORITY, java.lang.Long.toString(r32));
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_TO_SDCARD_TASK_RESULT_DELETE, java.lang.Long.toString(r2));
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_TO_SDCARD_TASK_RESULT_PRECONDITION, java.lang.Long.toString(r28));
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_TO_SDCARD_TASK_RESULT_COPY, java.lang.Long.toString(r9));
         */
        /* JADX WARN: Code restructure failed: missing block: B:172:0x083b, code lost:
        
            if (r9 != com.p125uc.webview.export.internal.setup.C13170aw.a.f39221B) goto L174;
         */
        /* JADX WARN: Code restructure failed: missing block: B:173:0x083d, code lost:
        
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_SUCCESS_PV);
         */
        /* JADX WARN: Code restructure failed: missing block: B:175:0x0845, code lost:
        
            if (r9 != com.p125uc.webview.export.internal.setup.C13170aw.a.f39226G) goto L177;
         */
        /* JADX WARN: Code restructure failed: missing block: B:176:0x0847, code lost:
        
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_HAS_EXISTS_PV);
         */
        /* JADX WARN: Code restructure failed: missing block: B:177:0x084b, code lost:
        
            com.uc.webview.export.internal.interfaces.IWaStat.WaStat.stat(com.p125uc.webview.export.internal.interfaces.IWaStat.SHARE_CORE_COPY_OTHER_PV);
         */
        /* JADX WARN: Code restructure failed: missing block: B:178:0x084e, code lost:
        
            com.p125uc.webview.export.internal.utility.Log.m47241d(com.p125uc.webview.export.internal.setup.C13170aw.f39218a, ".shareCoreDecFile fProcessStat: " + r1);
            com.p125uc.webview.export.internal.utility.Log.m47241d(com.p125uc.webview.export.internal.setup.C13170aw.f39218a, ".shareCoreDecFile fProcessStatExp: " + r34);
            com.p125uc.webview.export.internal.utility.Log.m47241d(com.p125uc.webview.export.internal.setup.C13170aw.f39218a, ".shareCoreDecFile fSdcardAuthoryStat: " + r32);
            com.p125uc.webview.export.internal.utility.Log.m47241d(com.p125uc.webview.export.internal.setup.C13170aw.f39218a, r2 + r2);
            com.p125uc.webview.export.internal.utility.Log.m47241d(com.p125uc.webview.export.internal.setup.C13170aw.f39218a, r30 + r28);
            r0 = com.p125uc.webview.export.internal.setup.C13170aw.f39218a;
            r1 = new java.lang.StringBuilder(r3);
            r2 = r9;
         */
        /* JADX WARN: Removed duplicated region for block: B:260:0x0b11  */
        /* JADX WARN: Removed duplicated region for block: B:261:0x0b15  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void m47061a(android.content.Context r39, java.lang.String r40, int r41) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 3215
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.setup.C13170aw.a.m47061a(android.content.Context, java.lang.String, int):void");
        }

        public /* synthetic */ a(byte b11) {
            this();
        }

        /* renamed from: a */
        private static long m47058a(int i11) {
            long j11 = f39246q;
            try {
                if (UCCyclone.DecFileOrign.Update == i11) {
                    return j11;
                }
                if (C13264p.m47420f()) {
                    return f39247r;
                }
                UCMRunningInfo totalLoadedUCM = UCSetupTask.getTotalLoadedUCM();
                if (totalLoadedUCM == null) {
                    return f39248s;
                }
                return totalLoadedUCM.isShareCore ? f39250u : j11;
            } catch (Throwable th2) {
                Log.m47242d(C13170aw.f39218a, ".checkPrecondition", th2);
                return j11;
            }
        }

        /* renamed from: a */
        private static boolean m47063a(Context context, File file, C13258j.a aVar) {
            if (aVar != null) {
                IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SDK_VERSION_CONFIG, UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_HOST_PUSH_UCM_VERSIONS));
            }
            return !C13264p.m47395a(C13258j.m47316a(context, file, UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_HOST_PUSH_UCM_VERSIONS), aVar));
        }

        /* renamed from: a */
        private static long m47059a(Context context, File file) {
            Log.m47241d(C13170aw.f39218a, ".deleteHistoryCoreFiles hostSubFolder:" + file.getAbsolutePath());
            long j11 = f39251v;
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    for (File file2 : fileArrListFiles) {
                        if (UCCyclone.detectZipByFileType(file2.getAbsolutePath()) && !C13258j.m47319a(file2) && !C13258j.m47318a(context, file2, (C13258j.a) null)) {
                            file2.delete();
                            j11 = f39253x;
                            Log.m47241d(C13170aw.f39218a, ".deleteHistoryCoreFiles verifySignature failure! file: " + file2.getAbsolutePath());
                        } else if (!m47063a(context, file2, (C13258j.a) null)) {
                            file2.delete();
                            j11 = f39254y;
                            Log.m47241d(C13170aw.f39218a, ".deleteHistoryCoreFiles verifyCoreCompressFileVersion failure! file: " + file2.getAbsolutePath());
                        }
                    }
                    return j11;
                }
                return f39255z;
            } catch (Throwable th2) {
                try {
                    j11 = f39252w;
                    Log.m47242d(C13170aw.f39218a, ".deleteHistoryCoreFiles", th2);
                    return j11;
                } catch (Throwable unused) {
                    return j11;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:58:0x0187 A[Catch: all -> 0x0061, TryCatch #1 {all -> 0x0061, blocks: (B:3:0x003a, B:5:0x0055, B:11:0x0064, B:13:0x006f, B:16:0x0077, B:18:0x0082, B:20:0x0088, B:22:0x008e, B:26:0x00b3, B:28:0x00b9, B:30:0x00dc, B:32:0x00e2, B:34:0x00e5, B:36:0x00ed, B:38:0x00f7, B:41:0x0103, B:44:0x0110, B:45:0x0125, B:46:0x0126, B:48:0x0132, B:50:0x0138, B:55:0x0176, B:52:0x015c, B:53:0x0173, B:56:0x017a, B:58:0x0187, B:60:0x01ce, B:84:0x0265, B:86:0x026b, B:69:0x0228, B:94:0x0283, B:93:0x027c, B:59:0x01b8, B:95:0x0284, B:61:0x020a, B:63:0x0216, B:75:0x0235, B:76:0x0251, B:77:0x0252, B:88:0x0271, B:90:0x0277), top: B:101:0x003a, inners: #0, #5 }] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x01b8 A[Catch: all -> 0x0061, TryCatch #1 {all -> 0x0061, blocks: (B:3:0x003a, B:5:0x0055, B:11:0x0064, B:13:0x006f, B:16:0x0077, B:18:0x0082, B:20:0x0088, B:22:0x008e, B:26:0x00b3, B:28:0x00b9, B:30:0x00dc, B:32:0x00e2, B:34:0x00e5, B:36:0x00ed, B:38:0x00f7, B:41:0x0103, B:44:0x0110, B:45:0x0125, B:46:0x0126, B:48:0x0132, B:50:0x0138, B:55:0x0176, B:52:0x015c, B:53:0x0173, B:56:0x017a, B:58:0x0187, B:60:0x01ce, B:84:0x0265, B:86:0x026b, B:69:0x0228, B:94:0x0283, B:93:0x027c, B:59:0x01b8, B:95:0x0284, B:61:0x020a, B:63:0x0216, B:75:0x0235, B:76:0x0251, B:77:0x0252, B:88:0x0271, B:90:0x0277), top: B:101:0x003a, inners: #0, #5 }] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0216 A[Catch: all -> 0x0230, Exception -> 0x0233, TRY_LEAVE, TryCatch #6 {Exception -> 0x0233, blocks: (B:61:0x020a, B:63:0x0216, B:75:0x0235, B:76:0x0251), top: B:100:0x020a, outer: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0235 A[Catch: all -> 0x0230, Exception -> 0x0233, TRY_ENTER, TryCatch #6 {Exception -> 0x0233, blocks: (B:61:0x020a, B:63:0x0216, B:75:0x0235, B:76:0x0251), top: B:100:0x020a, outer: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x026b A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #1 {all -> 0x0061, blocks: (B:3:0x003a, B:5:0x0055, B:11:0x0064, B:13:0x006f, B:16:0x0077, B:18:0x0082, B:20:0x0088, B:22:0x008e, B:26:0x00b3, B:28:0x00b9, B:30:0x00dc, B:32:0x00e2, B:34:0x00e5, B:36:0x00ed, B:38:0x00f7, B:41:0x0103, B:44:0x0110, B:45:0x0125, B:46:0x0126, B:48:0x0132, B:50:0x0138, B:55:0x0176, B:52:0x015c, B:53:0x0173, B:56:0x017a, B:58:0x0187, B:60:0x01ce, B:84:0x0265, B:86:0x026b, B:69:0x0228, B:94:0x0283, B:93:0x027c, B:59:0x01b8, B:95:0x0284, B:61:0x020a, B:63:0x0216, B:75:0x0235, B:76:0x0251, B:77:0x0252, B:88:0x0271, B:90:0x0277), top: B:101:0x003a, inners: #0, #5 }] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static long m47060a(android.content.Context r19, java.io.File r20, java.lang.String r21) {
            /*
                Method dump skipped, instructions count: 667
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.setup.C13170aw.a.m47060a(android.content.Context, java.io.File, java.lang.String):long");
        }

        /* renamed from: a */
        public static void m47062a(Context context, boolean z11, boolean z12, Callable<Boolean> callable) {
            Log.m47241d(C13170aw.f39218a, ".statDevicesHasShareCore isUCCore: " + z11 + ", hasUpdSource: " + z12 + ", wifiChecker: " + callable);
            try {
                if ("0".equals((String) UCCore.getGlobalOption(UCCore.PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION))) {
                    try {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("PREF_SC_HIS", 4);
                        int i11 = (callable == null || !callable.call().booleanValue()) ? sharedPreferences.getInt("NO_WIFI_HISTORY", 0) + 1 : 0;
                        int i12 = (z12 && z11) ? 0 : sharedPreferences.getInt("INVALID_UPD_HISTORY", 0) + 1;
                        Log.m47241d(C13170aw.f39218a, ".statDevicesHasShareCore noWifiTimes: " + i11 + ", invalidUpdateTimes: " + i12);
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putInt("NO_WIFI_HISTORY", i11);
                        editorEdit.putInt("INVALID_UPD_HISTORY", i12);
                        editorEdit.apply();
                        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_NO_WIFI_TIMES, Integer.toString(i11));
                        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_INVALID_UPDATE_TIMES, Integer.toString(i12));
                        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_CURRENT_IS_UC_CORE, z11 ? "1" : "0");
                        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_HAS_UPD_SOURCE, z12 ? "1" : "0");
                    } catch (Throwable th2) {
                        Log.m47242d(C13170aw.f39218a, ".statDevicesHasShareCore history stat", th2);
                    }
                    if (!C13258j.m47323b(context)) {
                        Log.m47241d(C13170aw.f39218a, ".statDevicesHasShareCore Sdcard配置及权限校验失败");
                        return;
                    }
                    ArrayList<String> arrayList = new ArrayList();
                    arrayList.add(context.getPackageName());
                    String param = UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_SPECIAL_HOST_PKG_NAME_LIST);
                    if (!C13264p.m47395a(param)) {
                        for (String str : param.split(CDParamKeys.CD_VALUE_STRING_SPLITER)) {
                            if (!C13264p.m47395a(str) && !str.equals(context.getPackageName())) {
                                arrayList.add(str);
                            }
                        }
                    }
                    for (String str2 : arrayList) {
                        File fileM47324c = C13258j.m47324c(str2);
                        if (!fileM47324c.exists()) {
                            Log.m47241d(C13170aw.f39218a, ".statDevicesHasShareCore " + fileM47324c.getAbsolutePath() + " not exists.");
                        } else {
                            File[] fileArrListFiles = fileM47324c.listFiles();
                            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                                Log.m47241d(C13170aw.f39218a, ".statDevicesHasShareCore " + fileM47324c.getAbsolutePath() + " empty.");
                            } else {
                                Log.m47241d(C13170aw.f39218a, ".statDevicesHasShareCore " + str2 + "," + str2.hashCode() + AVFSCacheConstants.COMMA_SEP + fileArrListFiles.length);
                                StringBuilder sb2 = new StringBuilder("csc_dhsc_");
                                sb2.append(str2.hashCode());
                                IWaStat.WaStat.stat(sb2.toString(), Integer.toString(fileArrListFiles.length));
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                Log.m47242d(C13170aw.f39218a, ".statDevicesHasShareCore", th3);
            }
        }
    }

    @Override // com.p125uc.webview.export.internal.setup.UCAsyncTask, java.lang.Runnable
    public void run() {
        Log.m47241d(f39218a, ".run");
        try {
            Context applicationContext = getContext().getApplicationContext();
            byte b11 = 0;
            if (C13264p.m47393a((Boolean) getOption(UCCore.OPTION_ONLY_STAT_DEVICES_HAS_CORE_SHARE))) {
                synchronized (f39219b) {
                    new a(b11);
                    a.m47062a(applicationContext, C13264p.m47393a((Boolean) getOption(UCCore.OPTION_CURRENT_IS_UC_CORE)), C13264p.m47393a((Boolean) getOption(UCCore.OPTION_HAS_UPDATE_SOURCE)), (Callable) getOption(UCCore.OPTION_DOWNLOAD_CHECKER));
                }
                return;
            }
            String param = UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_HOST_COMPRESSED_CORE_FILE_PATH);
            IWaStat.WaStat.stat(IWaStat.SHARE_CORE_COPY_TASK_RUN_PV);
            synchronized (f39219b) {
                try {
                    if (!C13264p.m47395a(param)) {
                        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_COPY_TASK_RUN_CALL_PV);
                        new a(b11);
                        a.m47061a(applicationContext, param, UCCyclone.DecFileOrign.Other);
                    }
                    new a(b11);
                    a.m47062a(applicationContext, C13264p.m47393a((Boolean) getOption(UCCore.OPTION_CURRENT_IS_UC_CORE)), C13264p.m47393a((Boolean) getOption(UCCore.OPTION_HAS_UPDATE_SOURCE)), (Callable) getOption(UCCore.OPTION_DOWNLOAD_CHECKER));
                } finally {
                }
            }
            return;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        th2.printStackTrace();
    }

    /* renamed from: a */
    public static void m47057a(Context context, String str, String str2) {
        Log.m47241d(f39218a, ".shareDownloadFile(" + str + AVFSCacheConstants.COMMA_SEP + str2 + ")");
        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_COPY_TASK_UPD_PV);
        if (C13264p.m47395a(str2)) {
            return;
        }
        synchronized (f39219b) {
            IWaStat.WaStat.stat(IWaStat.SHARE_CORE_COPY_TASK_UPD_CALL_PV);
            new a((byte) 0);
            a.m47061a(context, str2, UCCyclone.DecFileOrign.Update);
        }
    }
}
