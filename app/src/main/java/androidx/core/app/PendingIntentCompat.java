package androidx.core.app;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.RestrictTo;
import com.p125uc.webview.export.extension.UCExtension;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public abstract class PendingIntentCompat {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Flags {
    }

    /* renamed from: a */
    public static int m6716a(boolean z11, int i11) {
        int i12;
        if (z11) {
            if (Build.VERSION.SDK_INT >= 31) {
                i12 = UCExtension.EXTEND_INPUT_TYPE_IDCARD;
                return i12 | i11;
            }
            return i11;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            i12 = 67108864;
            return i12 | i11;
        }
        return i11;
    }

    /* renamed from: b */
    public static PendingIntent m6717b(Context context, int i11, Intent intent, int i12, boolean z11) {
        return PendingIntent.getActivity(context, i11, intent, m6716a(z11, i12));
    }
}
