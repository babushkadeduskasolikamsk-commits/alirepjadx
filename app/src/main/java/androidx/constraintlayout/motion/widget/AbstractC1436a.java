package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.view.View;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: androidx.constraintlayout.motion.widget.a */
/* loaded from: classes3.dex */
public abstract class AbstractC1436a {
    /* renamed from: a */
    public static String m5744a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + StringUtils.PROCESS_POSTFIX_DELIMITER + stackTraceElement.getLineNumber() + ")";
    }

    /* renamed from: b */
    public static String m5745b(Context context, int i11) {
        if (i11 == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i11);
        } catch (Exception unused) {
            return WVUtils.URL_DATA_CHAR + i11;
        }
    }

    /* renamed from: c */
    public static String m5746c(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    /* renamed from: d */
    public static String m5747d(MotionLayout motionLayout, int i11) {
        return i11 == -1 ? "UNDEFINED" : motionLayout.getContext().getResources().getResourceEntryName(i11);
    }
}
