package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.util.Pair;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCLogger;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.File;

/* renamed from: com.uc.webview.export.internal.setup.f */
/* loaded from: classes5.dex */
public final class C13207f extends UCSubSetupTask<C13207f, C13207f> {
    @Override // com.p125uc.webview.export.internal.setup.UCAsyncTask, java.lang.Runnable
    public final void run() {
        File[] fileArrListFiles;
        Pair<String, String> pair;
        try {
            Context context = (Context) getOption(UCCore.OPTION_CONTEXT);
            C13264p.m47387a(context);
            UCMRunningInfo totalLoadedUCM = UCSetupTask.getTotalLoadedUCM();
            if (totalLoadedUCM.coreType == 2) {
                return;
            }
            String str = (String) UCCore.getGlobalOption(UCCore.PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION);
            if (!C13264p.m47395a(str) && "0".equals(str)) {
                boolean zM47405b = C13264p.m47405b((Boolean) getOption("del_dec_fil"));
                boolean zM47405b2 = C13264p.m47405b((Boolean) getOption("del_upd_fil"));
                try {
                    UCLogger uCLoggerCreate = !UCCyclone.enableDebugLog ? null : UCLogger.create("i", "DeleteFileTask");
                    try {
                        UCCyclone.deleteUnusedFiles(context);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    try {
                        C13264p.m47403b(context);
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                    try {
                        C13194bt c13194bt = totalLoadedUCM.ucmPackageInfo;
                        File file = (c13194bt == null || (pair = c13194bt.coreImplModule) == null || pair.second == null) ? null : new File((String) totalLoadedUCM.ucmPackageInfo.coreImplModule.second);
                        if (uCLoggerCreate != null) {
                            uCLoggerCreate.print("loadedOdexDirFile " + file, new Throwable[0]);
                        }
                        UCCyclone.recursiveDelete(C13264p.m47376a(context, "odexs"), true, file);
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                    C13194bt c13194bt2 = totalLoadedUCM.ucmPackageInfo;
                    File file2 = (c13194bt2 == null || c13194bt2.dataDir == null) ? null : new File(totalLoadedUCM.ucmPackageInfo.dataDir);
                    if (uCLoggerCreate != null) {
                        uCLoggerCreate.print("loadedDataDirFile " + file2, new Throwable[0]);
                    }
                    try {
                        File fileM47376a = C13264p.m47376a(context, "decompresses2");
                        File[] fileArrListFiles2 = fileM47376a.listFiles();
                        if (fileArrListFiles2 != null && fileArrListFiles2.length > 0 && (!zM47405b || fileArrListFiles2.length >= 2 || (file2 != null && file2.getAbsolutePath().startsWith(fileM47376a.getAbsolutePath())))) {
                            File[] fileArrListFiles3 = fileM47376a.listFiles();
                            if (fileArrListFiles3 != null) {
                                for (File file3 : fileArrListFiles3) {
                                    if (uCLoggerCreate != null) {
                                        uCLoggerCreate.print("decompress delete files " + file3 + AVFSCacheConstants.COMMA_SEP + file2, new Throwable[0]);
                                    }
                                    C13264p.m47388a(context, file3, file2);
                                }
                            }
                        }
                        if (C13264p.m47393a((Boolean) getOption(UCCore.OPTION_DELETE_OLD_DEX_DIR)) && (UCCore.BUSINESS_INIT_BY_NEW_CORE_DEX_DIR.equals((String) getOption(UCCore.OPTION_BUSINESS_INIT_TYPE)) || UCCore.BUSINESS_INIT_BY_NEW_CORE_ZIP_FILE.equals((String) getOption(UCCore.OPTION_BUSINESS_INIT_TYPE)))) {
                            File file4 = new File((String) getOption(UCCore.OPTION_OLD_DEX_DIR_PATH));
                            if (!file4.getAbsolutePath().startsWith(fileM47376a.getAbsolutePath())) {
                                File file5 = new File((String) getOption(UCCore.OPTION_DECOMPRESS_ROOT_DIR));
                                if (file4.getAbsolutePath().startsWith(file5.getAbsolutePath())) {
                                    file4 = file5;
                                }
                                File[] fileArrListFiles4 = file4.listFiles();
                                if (fileArrListFiles4 != null && fileArrListFiles4.length > 0 && ((!zM47405b || fileArrListFiles4.length >= 2 || (file2 != null && file2.getAbsolutePath().startsWith(file4.getAbsolutePath()))) && (fileArrListFiles = file4.listFiles()) != null)) {
                                    for (File file6 : fileArrListFiles) {
                                        if (uCLoggerCreate != null) {
                                            uCLoggerCreate.print("prehead init delete files " + file6 + AVFSCacheConstants.COMMA_SEP + file2, new Throwable[0]);
                                        }
                                        C13264p.m47388a(context, file6, file2);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                    try {
                        UCCyclone.recursiveDelete(C13264p.m47376a(context, "repairs"), true, file2 == null ? null : file2.getParentFile().getParentFile());
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                    try {
                        File fileM47376a2 = C13264p.m47376a(context, "updates");
                        File[] fileArrListFiles5 = fileM47376a2.listFiles();
                        if (fileArrListFiles5 == null || fileArrListFiles5.length <= 0) {
                            return;
                        }
                        if (zM47405b2 && fileArrListFiles5.length < 2 && (file2 == null || !file2.getAbsolutePath().startsWith(fileM47376a2.getAbsolutePath()))) {
                            return;
                        }
                        File[] fileArrListFiles6 = fileM47376a2.listFiles();
                        if (fileArrListFiles6 != null) {
                            for (File file7 : fileArrListFiles6) {
                                if (uCLoggerCreate != null) {
                                    uCLoggerCreate.print("update delete files " + file7 + AVFSCacheConstants.COMMA_SEP + file2, new Throwable[0]);
                                }
                                C13264p.m47388a(context, file7, file2);
                            }
                        }
                    } catch (Throwable th7) {
                        th7.printStackTrace();
                    }
                } catch (Throwable th8) {
                    th8.printStackTrace();
                }
            }
        } catch (Throwable th9) {
            th9.printStackTrace();
        }
    }
}
