package com.aliexpress.app.init;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.orange.service.OrangeApiService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.app.init.t */
/* loaded from: classes.dex */
public final class C7730t {

    /* renamed from: a */
    public static final C7730t f23807a = new C7730t();

    /* renamed from: b */
    public static final SharedPreferences f23808b = AbstractC8160a.m30717b().getSharedPreferences("WakeUpServiceManager", 0);

    /* renamed from: a */
    public final void m29190a(Context context, ComponentName componentName) {
        context.getPackageManager().setComponentEnabledSetting(componentName, 2, 1);
    }

    /* renamed from: b */
    public final void m29191b(Context context, ComponentName componentName) {
        context.getPackageManager().setComponentEnabledSetting(componentName, 0, 1);
    }

    /* renamed from: c */
    public final String m29192c() {
        return f23808b.getString("wake_up_services_disabled", "");
    }

    /* renamed from: d */
    public final String m29193d() {
        return f23808b.getString("wake_up_services", "OrangeApiService");
    }

    /* renamed from: e */
    public final void m29194e(Context context) {
        List<String> listSplit$default;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                String strM29192c = m29192c();
                if (strM29192c == null || (listSplit$default = StringsKt.split$default((CharSequence) strM29192c, new String[]{"|"}, false, 0, 6, (Object) null)) == null) {
                    return;
                }
                for (String str : listSplit$default) {
                    if (Intrinsics.areEqual(str, "OrangeApiService")) {
                        f23807a.m29191b(context, new ComponentName(context, (Class<?>) OrangeApiService.class));
                    } else if (!StringsKt.isBlank(str)) {
                        f23807a.m29191b(context, new ComponentName(context, str));
                    }
                }
            } catch (Throwable th2) {
                AbstractC8190i.m30866d("WakeUpServiceManager", th2, new Object[0]);
            }
        }
    }

    /* renamed from: f */
    public final void m29195f(String names) {
        Intrinsics.checkNotNullParameter(names, "names");
        f23808b.edit().putString("wake_up_services_disabled", names).commit();
    }

    /* renamed from: g */
    public final void m29196g(Context context) {
        List<String> listSplit$default;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                String strM29193d = m29193d();
                if (strM29193d != null && (listSplit$default = StringsKt.split$default((CharSequence) strM29193d, new String[]{"|"}, false, 0, 6, (Object) null)) != null) {
                    for (String str : listSplit$default) {
                        if (Intrinsics.areEqual(str, "OrangeApiService")) {
                            f23807a.m29190a(context, new ComponentName(context, (Class<?>) OrangeApiService.class));
                        } else if (!StringsKt.isBlank(str)) {
                            f23807a.m29190a(context, new ComponentName(context, str));
                        }
                    }
                }
                String strM29193d2 = m29193d();
                if (strM29193d2 != null) {
                    f23807a.m29195f(strM29193d2);
                }
            } catch (Throwable th2) {
                AbstractC8190i.m30866d("WakeUpServiceManager", th2, new Object[0]);
            }
        }
    }
}
