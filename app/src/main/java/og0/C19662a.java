package og0;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import java.util.List;
import jg0.InterfaceC17503b;
import jg0.InterfaceC17504c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mail.libverify.platform.firebase.FirebaseCoreService;

/* renamed from: og0.a */
/* loaded from: classes3.dex */
public final class C19662a implements InterfaceC17504c {
    @Override // jg0.InterfaceC17504c
    /* renamed from: a */
    public final boolean mo57209a(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        int[] targetVersion = AbstractC19663b.f57650a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetVersion, "targetVersion");
        if (!AbstractC19664c.m62786a(context)) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (str = packageManager.getPackageInfo("com.google.android.gms", 0).versionName) == null || str.length() == 0) {
                return false;
            }
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() < 2) {
                return false;
            }
            for (int i11 = 0; i11 < 2; i11++) {
                int i12 = Integer.parseInt((String) listSplit$default.get(i11));
                int i13 = targetVersion[i11];
                if (i12 > i13) {
                    return true;
                }
                if (i12 < i13) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // jg0.InterfaceC17504c
    /* renamed from: b */
    public final void mo57210b(Context context, Class clazz) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        FirebaseCoreService.INSTANCE.getClass();
        InterfaceC17503b interfaceC17503bM68293a = FirebaseCoreService.Companion.m68293a();
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) clazz), 2, 1);
            interfaceC17503bM68293a.mo52119a("Utils", "disabled receiver: ".concat(clazz.getName()));
        } catch (Throwable th2) {
            interfaceC17503bM68293a.mo52122e("Utils", "failed to disable receiver: ".concat(clazz.getName()), th2);
        }
    }

    @Override // jg0.InterfaceC17504c
    /* renamed from: c */
    public final void mo57211c(Context context, Class clazz) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        FirebaseCoreService.INSTANCE.getClass();
        InterfaceC17503b interfaceC17503bM68293a = FirebaseCoreService.Companion.m68293a();
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) clazz), 1, 1);
            interfaceC17503bM68293a.mo52119a("Utils", "enabled receiver: ".concat(clazz.getName()));
        } catch (Throwable th2) {
            interfaceC17503bM68293a.mo52122e("Utils", "failed to enable receiver: ".concat(clazz.getName()), th2);
        }
    }
}
