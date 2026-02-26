package p697w4;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.AbstractC2995m;

/* renamed from: w4.m */
/* loaded from: classes.dex */
public abstract class AbstractC22659m {

    /* renamed from: a */
    public static final String f67353a = AbstractC2995m.m14049i("PackageManagerHelper");

    /* renamed from: a */
    public static void m72196a(Context context, Class cls, boolean z11) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z11 ? 1 : 2, 1);
            AbstractC2995m abstractC2995mM14047e = AbstractC2995m.m14047e();
            String str = f67353a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append(" ");
            sb2.append(z11 ? "enabled" : "disabled");
            abstractC2995mM14047e.mo14050a(str, sb2.toString());
        } catch (Exception e11) {
            AbstractC2995m abstractC2995mM14047e2 = AbstractC2995m.m14047e();
            String str2 = f67353a;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(cls.getName());
            sb3.append("could not be ");
            sb3.append(z11 ? "enabled" : "disabled");
            abstractC2995mM14047e2.mo14051b(str2, sb3.toString(), e11);
        }
    }
}
