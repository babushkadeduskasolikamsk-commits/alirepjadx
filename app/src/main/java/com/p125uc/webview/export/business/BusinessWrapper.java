package com.p125uc.webview.export.business;

import android.content.Context;
import android.os.Bundle;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.business.setup.C13083a;
import com.p125uc.webview.export.business.setup.C13098p;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.setup.C13153af;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import com.p125uc.webview.export.utility.SetupTask;

@Api
/* loaded from: classes5.dex */
public class BusinessWrapper {

    /* renamed from: a */
    private static final String f38849a = "BusinessWrapper";

    /* renamed from: b */
    private static C13083a f38850b;

    /* renamed from: a */
    private static synchronized C13083a m46861a() {
        try {
            if (f38850b == null) {
                C13083a c13083a = new C13083a();
                f38850b = c13083a;
                c13083a.setup(UCCore.OPTION_ROOT_TASK_KEY, (Object) "BusinessSetupTask");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f38850b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void decompressAndODex(Context context, String str, String str2, String str3, boolean z11, boolean z12, long j11, ValueCallback<Bundle> valueCallback) throws UCSetupException {
        ((SetupTask) ((SetupTask) ((SetupTask) ((SetupTask) ((SetupTask) ((SetupTask) decompressAndODex(UCCore.OPTION_CONTEXT, context).setup(UCCore.OPTION_UCM_ZIP_FILE, (Object) str)).setup(UCCore.OPTION_DECOMPRESS_ROOT_DIR, (Object) str3)).setup(UCCore.OPTION_ZIP_FILE_TYPE, (Object) str2)).setup(UCCore.OPTION_DELETE_AFTER_EXTRACT, (Object) Boolean.valueOf(z11))).setup("o_flag_odex_done", (Object) Boolean.valueOf(z12))).setup(UCCore.OPTION_DECOMPRESS_AND_ODEX_CALLBACK, (Object) valueCallback)).start(j11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SetupTask setup(String str, Object obj) {
        C13153af.m47017a(C13153af.a.INIT_START, obj instanceof Context ? obj : null);
        return (C13083a) m46861a().setup(str, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SetupTask decompressAndODex(String str, Object obj) throws UCSetupException {
        return (SetupTask) ((SetupTask) ((SetupTask) ((SetupTask) new C13098p().setup(UCCore.OPTION_SETUP_THREAD_PRIORITY, (Object) (-20))).setup(UCCore.OPTION_ROOT_TASK_KEY, (Object) "decompressAndODex")).setup(UCCore.OPTION_CONTINUE_ODEX_ON_DECOMPRESSED, (Object) Boolean.TRUE)).setup(str, obj);
    }
}
