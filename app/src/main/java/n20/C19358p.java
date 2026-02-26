package n20;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.IllegalFormatException;
import java.util.Locale;

/* renamed from: n20.p */
/* loaded from: classes5.dex */
public final class C19358p {

    /* renamed from: a */
    public final String f56760a;

    public C19358p(String str) {
        this.f56760a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    /* renamed from: e */
    public static String m62095e(String str, String str2, Object... objArr) {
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
    public final int m62096a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m62095e(this.f56760a, str, objArr));
        }
        return 0;
    }

    /* renamed from: b */
    public final int m62097b(Throwable th2, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m62095e(this.f56760a, str, objArr), th2);
        }
        return 0;
    }

    /* renamed from: c */
    public final int m62098c(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            return Log.i("PlayCore", m62095e(this.f56760a, str, objArr));
        }
        return 0;
    }

    /* renamed from: d */
    public final int m62099d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            return Log.w("PlayCore", m62095e(this.f56760a, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr));
        }
        return 0;
    }
}
