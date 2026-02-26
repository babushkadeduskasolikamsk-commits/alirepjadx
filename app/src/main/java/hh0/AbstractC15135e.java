package hh0;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import ru.mail.verify.core.utils.IntentProcessJobService;
import ru.mail.verify.core.utils.IntentProcessService;

/* renamed from: hh0.e */
/* loaded from: classes6.dex */
public abstract class AbstractC15135e {
    /* renamed from: a */
    public static void m52864a(Context context, Intent intent) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                IntentProcessJobService.m68368f(context, intent);
            } else {
                IntentProcessService.m68369a(context, intent);
            }
        } catch (Exception e11) {
            Log.e("IntentProcessService", "critical exception", e11);
        }
    }
}
