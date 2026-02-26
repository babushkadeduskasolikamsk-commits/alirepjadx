package androidx.core.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.lang.reflect.Method;

/* renamed from: androidx.core.view.e0 */
/* loaded from: classes.dex */
public abstract class AbstractC1675e0 {

    /* renamed from: a */
    public static Method f6399a;

    /* renamed from: androidx.core.view.e0$a */
    public static class a {
        /* renamed from: a */
        public static float m7579a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }

        /* renamed from: b */
        public static float m7580b(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }
    }

    /* renamed from: androidx.core.view.e0$b */
    public static class b {
        /* renamed from: a */
        public static int m7581a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHoverSlop();
        }

        /* renamed from: b */
        public static boolean m7582b(ViewConfiguration viewConfiguration) {
            return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    static {
        if (Build.VERSION.SDK_INT == 25) {
            try {
                f6399a = ViewConfiguration.class.getDeclaredMethod("getScaledScrollFactor", null);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static float m7572a(ViewConfiguration viewConfiguration, Context context) {
        Method method;
        if (Build.VERSION.SDK_INT >= 25 && (method = f6399a) != null) {
            try {
                return ((Integer) method.invoke(viewConfiguration, null)).intValue();
            } catch (Exception unused) {
            }
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }

    /* renamed from: b */
    public static int m7573b(Resources resources, String str, String str2) {
        return resources.getIdentifier(str, str2, ConstantDeviceInfo.APP_PLATFORM);
    }

    /* renamed from: c */
    public static float m7574c(ViewConfiguration viewConfiguration, Context context) {
        return Build.VERSION.SDK_INT >= 26 ? a.m7579a(viewConfiguration) : m7572a(viewConfiguration, context);
    }

    /* renamed from: d */
    public static int m7575d(ViewConfiguration viewConfiguration) {
        return Build.VERSION.SDK_INT >= 28 ? b.m7581a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
    }

    /* renamed from: e */
    public static int m7576e(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledPagingTouchSlop();
    }

    /* renamed from: f */
    public static float m7577f(ViewConfiguration viewConfiguration, Context context) {
        return Build.VERSION.SDK_INT >= 26 ? a.m7580b(viewConfiguration) : m7572a(viewConfiguration, context);
    }

    /* renamed from: g */
    public static boolean m7578g(ViewConfiguration viewConfiguration, Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return b.m7582b(viewConfiguration);
        }
        Resources resources = context.getResources();
        int iM7573b = m7573b(resources, "config_showMenuShortcutsWhenKeyboardPresent", "bool");
        return iM7573b != 0 && resources.getBoolean(iM7573b);
    }
}
