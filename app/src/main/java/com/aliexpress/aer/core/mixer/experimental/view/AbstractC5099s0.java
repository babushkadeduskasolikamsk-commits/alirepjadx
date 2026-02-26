package com.aliexpress.aer.core.mixer.experimental.view;

import ag.C0211c;
import androidx.fragment.app.Fragment;
import com.alibaba.aliexpress.painter.util.AbstractC4103h;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.fusion.FusionContext;
import com.fusion.engine.FusionEngine;
import com.fusion.engine.utils.AbstractC8676t;
import com.fusion.functions.InterfaceC8685d;
import com.google.android.material.bottomsheet.C10826b;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kg.C17764a;
import kg.C17765b;
import kg.C17766c;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.experimental.MixerView;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.s0 */
/* loaded from: classes.dex */
public abstract class AbstractC5099s0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final FusionContext m20918a(MixerView mixerView, String str) {
        Intrinsics.checkNotNullParameter(mixerView, "<this>");
        NewAerMixerView newAerMixerView = mixerView instanceof NewAerMixerView ? (NewAerMixerView) mixerView : null;
        if (newAerMixerView != null) {
            boolean z11 = true;
            if (newAerMixerView.m20772s()) {
                FusionEngine fusionEngineM694a = C0211c.f508a.m694a();
                Fragment fragmentM32851b = AbstractC8676t.m32851b(mixerView);
                if (!(fragmentM32851b instanceof C10826b)) {
                    if (!((fragmentM32851b != 0 ? fragmentM32851b.m9640z2() : null) instanceof C10826b)) {
                        z11 = false;
                    }
                }
                try {
                    FusionContext fusionContextMo32461j = fusionEngineM694a.mo32461j(fusionEngineM694a.m32557y(z11 ? "laimon_bottom_sheet_navbar_builtin.fusion" : "laimon_navbar_builtin.fusion"));
                    InterfaceC5175j interfaceC5175j = fragmentM32851b instanceof InterfaceC5175j ? (InterfaceC5175j) fragmentM32851b : null;
                    InterfaceC5141d interfaceC5141dMo20627C0 = interfaceC5175j != null ? interfaceC5175j.mo20627C0() : null;
                    InterfaceC8685d interfaceC8685dMo32420l = fusionContextMo32461j.mo32420l();
                    if (str != null) {
                        interfaceC8685dMo32420l.mo32889a(new C17765b(str));
                    }
                    interfaceC8685dMo32420l.mo32889a(new C17764a(z11));
                    interfaceC8685dMo32420l.mo32889a(new C17766c(new WeakReference(interfaceC5141dMo20627C0)));
                    return fusionContextMo32461j;
                } catch (IOException e11) {
                    AbstractC4103h.m17324b("FusionNavbar", "builtin navbar error", e11, new Object[0]);
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public static /* synthetic */ FusionContext m20919b(MixerView mixerView, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return m20918a(mixerView, str);
    }
}
