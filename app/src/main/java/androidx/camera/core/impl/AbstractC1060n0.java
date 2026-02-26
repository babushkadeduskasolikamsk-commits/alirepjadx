package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.utils.AbstractC1114m;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import java.util.Iterator;
import p315j$.util.Objects;

/* renamed from: androidx.camera.core.impl.n0 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1060n0 {
    /* renamed from: a */
    public static boolean m4207a(Config.OptionPriority optionPriority, Config.OptionPriority optionPriority2) {
        Config.OptionPriority optionPriority3 = Config.OptionPriority.REQUIRED;
        return optionPriority == optionPriority3 && optionPriority2 == optionPriority3;
    }

    /* renamed from: b */
    public static Config m4208b(Config config, Config config2) {
        if (config == null && config2 == null) {
            return C1132y1.m4448T();
        }
        C1085t1 c1085t1M4273W = config2 != null ? C1085t1.m4273W(config2) : C1085t1.m4272V();
        if (config != null) {
            Iterator it = config.mo2768c().iterator();
            while (it.hasNext()) {
                m4209c(c1085t1M4273W, config2, config, (Config.AbstractC0993a) it.next());
            }
        }
        return C1132y1.m4449U(c1085t1M4273W);
    }

    /* renamed from: c */
    public static void m4209c(C1085t1 c1085t1, Config config, Config config2, Config.AbstractC0993a abstractC0993a) {
        if (!Objects.equals(abstractC0993a, ImageOutputConfig.f3582r)) {
            c1085t1.mo4264k(abstractC0993a, config2.mo2761K(abstractC0993a), config2.mo2766a(abstractC0993a));
            return;
        }
        ResolutionSelector resolutionSelector = (ResolutionSelector) config2.mo2769d(abstractC0993a, null);
        c1085t1.mo4264k(abstractC0993a, config2.mo2761K(abstractC0993a), AbstractC1114m.m4398a((ResolutionSelector) config.mo2769d(abstractC0993a, null), resolutionSelector));
    }
}
