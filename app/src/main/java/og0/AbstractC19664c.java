package og0;

import a00.C0013d;
import android.content.Context;
import com.google.android.gms.common.api.AbstractC8908b;
import jg0.InterfaceC17503b;
import kotlin.jvm.internal.Intrinsics;
import ru.mail.libverify.platform.firebase.FirebaseCoreService;

/* renamed from: og0.c */
/* loaded from: classes6.dex */
public abstract class AbstractC19664c {
    /* renamed from: a */
    public static boolean m62786a(Context context) {
        int iMo12i;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            FirebaseCoreService.INSTANCE.getClass();
            InterfaceC17503b interfaceC17503bM68293a = FirebaseCoreService.Companion.m68293a();
            C0013d c0013dM8p = C0013d.m8p();
            Intrinsics.checkNotNullExpressionValue(c0013dM8p, "getInstance(...)");
            iMo12i = c0013dM8p.mo12i(context);
            interfaceC17503bM68293a.mo52120d("Utils", "play services api availability: " + AbstractC8908b.m34039a(iMo12i));
        } catch (Throwable unused) {
        }
        return iMo12i == 0;
    }
}
