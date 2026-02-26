package hh0;

import android.content.Context;
import android.os.Build;
import ru.mail.verify.core.utils.VerificationJobService;
import ru.mail.verify.core.utils.VerificationService;

/* renamed from: hh0.f */
/* loaded from: classes6.dex */
public abstract class AbstractC15136f {
    /* renamed from: a */
    public static void m52865a(Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            VerificationService.m68380d();
        } else {
            if (VerificationJobService.m68374d(context)) {
                return;
            }
            VerificationService.m68380d();
        }
    }

    /* renamed from: b */
    public static void m52866b(Context context, Object obj) {
        if (Build.VERSION.SDK_INT < 26) {
            VerificationService.m68379c(obj);
        } else {
            if (VerificationJobService.m68376f(context, obj)) {
                return;
            }
            VerificationService.m68379c(obj);
        }
    }

    /* renamed from: c */
    public static void m52867c(Context context, Object obj, boolean z11) {
        if (Build.VERSION.SDK_INT < 26) {
            VerificationService.m68378b(context, obj, z11);
        } else {
            if (VerificationJobService.m68375e(context, obj)) {
                return;
            }
            VerificationService.m68378b(context, obj, z11);
        }
    }
}
