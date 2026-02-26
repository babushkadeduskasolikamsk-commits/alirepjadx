package r20;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.IllegalFormatException;
import java.util.Locale;

/* renamed from: r20.i */
/* loaded from: classes5.dex */
public final class C20633i {

    /* renamed from: a */
    public final String f60755a;

    public C20633i(String str) {
        this.f60755a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    /* renamed from: f */
    public static String m66021f(String str, String str2, Object... objArr) {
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
    public final int m66022a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            return Log.d("PlayCore", m66021f(this.f60755a, "Already connected to the service.", objArr));
        }
        return 0;
    }

    /* renamed from: b */
    public final int m66023b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m66021f(this.f60755a, "Play Store app is either not installed or not the official version", objArr));
        }
        return 0;
    }

    /* renamed from: c */
    public final int m66024c(Throwable th2, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m66021f(this.f60755a, str, objArr), th2);
        }
        return 0;
    }

    /* renamed from: d */
    public final int m66025d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            return Log.i("PlayCore", m66021f(this.f60755a, str, objArr));
        }
        return 0;
    }

    /* renamed from: e */
    public final int m66026e(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            return Log.w("PlayCore", m66021f(this.f60755a, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr));
        }
        return 0;
    }
}
