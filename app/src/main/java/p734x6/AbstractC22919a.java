package p734x6;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.aliexpress.service.utils.AbstractC8190i;

/* renamed from: x6.a */
/* loaded from: classes3.dex */
public abstract class AbstractC22919a {
    /* renamed from: a */
    public static String m72628a(Context context, Class cls) {
        try {
            String str = context.getPackageManager().getProviderInfo(new ComponentName(context, (Class<?>) cls), 128).authority;
            if (str != null) {
                return str;
            }
            RuntimeException runtimeException = new RuntimeException("Authority is null");
            AbstractC8190i.m30866d(cls.getName(), runtimeException, new Object[0]);
            throw runtimeException;
        } catch (PackageManager.NameNotFoundException e11) {
            AbstractC8190i.m30866d(cls.getName(), e11, new Object[0]);
            throw new RuntimeException(e11);
        }
    }
}
