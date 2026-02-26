package ru.aliexpress.aer.module.aer.pdp.redesign.pdpExperimental.mainView;

import android.os.Bundle;
import cd0.C3665a;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4748a;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5095q0;
import com.aliexpress.aer.core.mixer.experimental.view.MixerNavigationControllerImpl;
import com.aliexpress.framework.base.AEBasicActivity;
import gd0.AbstractC14815a;
import gd0.AbstractC14816b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import p271hi.AbstractC15142f;
import ru.aliexpress.aer.module.aer.pdp.redesign.pdpExperimental.mainView.PdpActivityV3;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m57991d2 = {"Lru/aliexpress/aer/module/aer/pdp/redesign/pdpExperimental/mainView/PdpActivityV3;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lcom/aliexpress/aer/core/mixer/experimental/view/q0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "p0", "Lkotlin/Lazy;", "z0", "()Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "mixerNavigationController", "module-aer-pdp-redesign_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class PdpActivityV3 extends AEBasicActivity implements InterfaceC5095q0 {

    /* renamed from: p0, reason: from kotlin metadata */
    public final Lazy mixerNavigationController = LazyKt.lazy(new Function0() { // from class: bd0.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PdpActivityV3.m66804L2(this.f11880a);
        }
    });

    /* renamed from: L2 */
    public static final MixerNavigationControllerImpl m66804L2(PdpActivityV3 pdpActivityV3) {
        return new MixerNavigationControllerImpl(pdpActivityV3, null, null, null, new Function0() { // from class: bd0.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PdpActivityV3.m66805M2();
            }
        }, 14, null);
    }

    /* renamed from: M2 */
    public static final Integer m66805M2() {
        return Integer.valueOf(AbstractC14815a.f43798a);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        if (AbstractC15142f.m52876d(null, 1, null)) {
            super.onCreate(savedInstanceState);
            C3665a.f12522a.m15876f(this, getIntent());
            finish();
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(AbstractC14816b.f43799a);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            finish();
        } else {
            m9661l1().m9794r().m10025q(AbstractC14815a.f43798a, C3665a.f12522a.m15874c(extras, AbstractC4748a.m19841c(this)), this.f24421K).mo9919h();
        }
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5095q0
    /* renamed from: z0 */
    public InterfaceC5091o0 mo17727z0() {
        return (InterfaceC5091o0) this.mixerNavigationController.getValue();
    }
}
