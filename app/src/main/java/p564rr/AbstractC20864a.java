package p564rr;

import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import p563rq.AbstractC20856a;

/* renamed from: rr.a */
/* loaded from: classes4.dex */
public abstract class AbstractC20864a {
    /* renamed from: a */
    public static void m66740a(FragmentManager fragmentManager, String str, Fragment fragment, int i11, String str2, String str3, boolean z11) {
        m66741b(fragmentManager, str, fragment, i11, str2, str3, z11, false);
    }

    /* renamed from: b */
    public static void m66741b(FragmentManager fragmentManager, String str, Fragment fragment, int i11, String str2, String str3, boolean z11, boolean z12) {
        if (fragmentManager == null || fragment.m9562Y2()) {
            return;
        }
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManager.m9794r();
        if (z11) {
            abstractC2075o0M9794r.m10027s(AbstractC20856a.f61721h, AbstractC20856a.f61722i, AbstractC20856a.f61719f, AbstractC20856a.f61720g);
        } else {
            abstractC2075o0M9794r.m10027s(0, 0, 0, 0);
        }
        if (!AbstractC8194m.m30883d(str) && fragmentManager.m9792q0(str) != null) {
            abstractC2075o0M9794r.mo9924n(fragmentManager.m9792q0(str));
        }
        try {
            if (fragment.m9562Y2()) {
                return;
            }
            if (z12) {
                abstractC2075o0M9794r.m10018c(i11, fragment, str2).m10022g(str3).mo9920i();
            } else {
                abstractC2075o0M9794r.m10018c(i11, fragment, str2).m10022g(str3).mo9919h();
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("UiUtil", e11, new Object[0]);
        }
    }
}
