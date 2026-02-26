package com.p125uc.webview.export.cyclone.service;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.p125uc.webview.export.cyclone.Constant;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCKnownException;
import com.p125uc.webview.export.cyclone.UCLibrary;
import com.p125uc.webview.export.cyclone.UCLogger;
import com.p125uc.webview.export.cyclone.UCService;
import java.io.File;

@Constant
/* loaded from: classes5.dex */
public class UCUnSevenZipMultiThreadImpl implements UCUnSevenZip {
    private static final String LOG_TAG = "UCUnSevenZipMultiThreadImplConstant";
    private static String mFailedFilePath = null;
    private static boolean mSoIsLoaded = false;
    private static UCKnownException mSoIsLoadedException = null;
    private static final boolean sSupportArm64 = true;

    public enum ArchType {
        Arm,
        Arm64,
        Unknown
    }

    static {
        try {
            UCService.registerImpl(UCUnSevenZip.class, new UCUnSevenZipMultiThreadImpl());
        } catch (Throwable th2) {
            UCLogger uCLoggerCreate = UCLogger.create("w", LOG_TAG);
            if (uCLoggerCreate != null) {
                uCLoggerCreate.print("UCUnSevenZipMultiThreadImplConstant register exception:", th2);
            }
        }
    }

    private static native int dec7z(String str, String str2, String str3);

    private static ArchType getCurrentArch(String str) {
        return Build.VERSION.SDK_INT >= 23 ? Process.is64Bit() ? ArchType.Arm64 : ArchType.Arm : str.indexOf("/lib/arm64/") > 0 ? ArchType.Arm64 : str.indexOf("/lib/arm/") > 0 ? ArchType.Arm : ArchType.Unknown;
    }

    private static synchronized void loadSo(Context context, ArchType archType) {
        if (mSoIsLoaded) {
            return;
        }
        UCKnownException uCKnownException = mSoIsLoadedException;
        if (uCKnownException != null) {
            throw uCKnownException;
        }
        try {
            ArchType archType2 = ArchType.Arm;
            if (archType2 == archType || ArchType.Arm64 == archType) {
                loadSoImpl(context, archType);
            } else {
                try {
                    try {
                        loadSoImpl(context, archType2);
                    } catch (Throwable unused) {
                        loadSoImpl(context, ArchType.Arm64);
                    }
                } catch (Throwable th2) {
                    throw new UCKnownException(th2);
                }
            }
            mSoIsLoaded = true;
        } catch (Throwable th3) {
            UCKnownException uCKnownException2 = new UCKnownException(th3);
            mSoIsLoadedException = uCKnownException2;
            throw uCKnownException2;
        }
    }

    private static void loadSoImpl(Context context, ArchType archType) throws Throwable {
        Context context2;
        File fileGenFile;
        if (ArchType.Arm == archType) {
            context2 = context;
            fileGenFile = UCCyclone.genFile(context2, null, "libdec7zmt-arm", ".so", 25977809L, "b815846a1a67c293fea7d09625a9ced1", UCUnSevenZipMultiThreadImplConstantArm.genCodes(), new Object[0]);
        } else {
            context2 = context;
            fileGenFile = ArchType.Arm64 == archType ? UCCyclone.genFile(context2, null, "libdec7zmt-arm64", ".so", 25936580L, "8e50b80c2ff7c7f2f62825e4e4ca4101", UCUnSevenZipMultiThreadImplConstantArm64.genCodes(), new Object[0]) : null;
        }
        if (fileGenFile == null) {
            throw new UCKnownException("arch not support");
        }
        UCLibrary.load(context2, fileGenFile.getAbsolutePath(), null);
    }

    public static void saveFailedFilePath(String str) {
        mFailedFilePath = str;
    }

    @Override // com.p125uc.webview.export.cyclone.service.UCUnSevenZip
    public int deccompress(Context context, String str, String str2) {
        loadSo(context, getCurrentArch(str));
        int iDec7z = dec7z(str, str2, "");
        UCLogger uCLoggerCreate = !UCCyclone.enableDebugLog ? null : UCLogger.create("d", LOG_TAG);
        if (uCLoggerCreate != null) {
            uCLoggerCreate.print("UCUnSevenZipMultiThreadImpl.dec ret=" + iDec7z, new Throwable[0]);
        }
        return iDec7z;
    }

    @Override // com.p125uc.webview.export.cyclone.service.UCUnSevenZip
    public String failedFilePath() {
        return mFailedFilePath;
    }

    @Override // com.p125uc.webview.export.cyclone.service.UCServiceInterface
    public int getServiceVersion() {
        return 0;
    }

    @Override // com.p125uc.webview.export.cyclone.service.UCUnSevenZip
    public int deccompress(Context context, String str, String str2, String str3) {
        loadSo(context, getCurrentArch(str));
        int iDec7z = dec7z(str, str2, str3);
        UCLogger uCLoggerCreate = !UCCyclone.enableDebugLog ? null : UCLogger.create("d", LOG_TAG);
        if (uCLoggerCreate != null) {
            uCLoggerCreate.print("UCUnSevenZipMultiThreadImpl.dec ret=" + iDec7z, new Throwable[0]);
        }
        return iDec7z;
    }
}
