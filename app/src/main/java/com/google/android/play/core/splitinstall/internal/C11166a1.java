package com.google.android.play.core.splitinstall.internal;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.IllegalFormatException;
import java.util.Locale;

/* renamed from: com.google.android.play.core.splitinstall.internal.a1 */
/* loaded from: classes.dex */
public final class C11166a1 {

    /* renamed from: a */
    public final String f34852a;

    public C11166a1(String str) {
        this.f34852a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    /* renamed from: e */
    public static String m40444e(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e11) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e11);
                str2 = str2 + " [" + TextUtils.join(AVFSCacheConstants.COMMA_SEP, objArr) + "]";
            }
        }
        return str + " : " + str2;
    }

    /* renamed from: a */
    public final int m40445a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            return Log.d("PlayCore", m40444e(this.f34852a, str, objArr));
        }
        return 0;
    }

    /* renamed from: b */
    public final int m40446b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m40444e(this.f34852a, str, objArr));
        }
        return 0;
    }

    /* renamed from: c */
    public final int m40447c(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            return Log.i("PlayCore", m40444e(this.f34852a, str, objArr));
        }
        return 0;
    }

    /* renamed from: d */
    public final int m40448d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            return Log.w("PlayCore", m40444e(this.f34852a, str, objArr));
        }
        return 0;
    }
}
