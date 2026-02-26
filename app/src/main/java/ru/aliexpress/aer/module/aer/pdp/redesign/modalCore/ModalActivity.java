package ru.aliexpress.aer.module.aer.pdp.redesign.modalCore;

import ad0.C0182b;
import ad0.C0183c;
import android.content.Intent;
import android.os.Bundle;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerBottomSheetFragment;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5022e0;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5095q0;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.nav.Nav;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p271hi.AbstractC15138b;
import ru.aliexpress.aer.module.aer.pdp.redesign.modalCore.ModalActivity;
import ru.aliexpress.aer.module.aer.pdp.redesign.pojo.PdpMixerViewModelRequestParams;
import ru.aliexpress.mixer.data.MixerRequestMeta;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m57991d2 = {"Lru/aliexpress/aer/module/aer/pdp/redesign/modalCore/ModalActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lcom/aliexpress/aer/core/mixer/experimental/view/q0;", "Lcom/aliexpress/aer/core/mixer/experimental/view/e0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lad0/b;", "modalParams", "L2", "(Lad0/b;)V", "Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerBottomSheetFragment;", "p0", "Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerBottomSheetFragment;", "bottomSheetFragment", "Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "q0", "Lkotlin/Lazy;", "z0", "()Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "mixerNavigationController", "module-aer-pdp-redesign_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class ModalActivity extends AEBasicActivity implements InterfaceC5095q0, InterfaceC5022e0 {

    /* renamed from: p0, reason: from kotlin metadata */
    public AerMixerBottomSheetFragment bottomSheetFragment;

    /* renamed from: q0, reason: from kotlin metadata */
    public final Lazy mixerNavigationController = LazyKt.lazy(new Function0() { // from class: ad0.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModalActivity.m66800K2(this.f448a);
        }
    });

    /* renamed from: K2 */
    public static final InterfaceC5091o0 m66800K2(ModalActivity modalActivity) {
        AerMixerBottomSheetFragment aerMixerBottomSheetFragment = modalActivity.bottomSheetFragment;
        if (aerMixerBottomSheetFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetFragment");
            aerMixerBottomSheetFragment = null;
        }
        return aerMixerBottomSheetFragment.mo17727z0();
    }

    /* renamed from: L2 */
    public final void m66801L2(C0182b modalParams) {
        String string;
        Bundle extras;
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null) {
            MixerArgs.Builder builder = new MixerArgs.Builder(modalParams.m604a());
            builder.m20729j(MapsKt.mapOf(TuplesKt.m57998to("x-aer-page-v2", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)));
            builder.m20728i(MapsKt.plus(AbstractC15138b.m52869a(extras2), PdpMixerViewModelRequestParams.INSTANCE.from(getIntent().getExtras()).asMap()));
            builder.m20731l(MixerRequestMeta.Method.POST);
            Map mutableMap = MapsKt.toMutableMap(AbstractC15138b.m52869a(extras2));
            mutableMap.put("analyticsNeedTrackPage", "false");
            String strM605b = modalParams.m605b();
            Intent intent = getIntent();
            if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString(ShareConstants.SHARE_TITLE)) == null) {
                string = "";
            }
            if (string.length() > 0) {
                strM605b = string;
            }
            if (strM605b.length() > 0) {
                mutableMap.put("navigationTitle", strM605b);
            }
            builder.m20733n(mutableMap);
            String strM20723c = builder.m20723c(MixerArgs.Builder.ScreenType.BOTTOM_SHEET);
            Nav.m30740h(this).m30750D(strM20723c + "&bottom-sheet-height=1.0&has-toolbar=false");
        }
        finish();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m66801L2(new C0183c(String.valueOf(getIntent().getData()), this).m606a());
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5095q0
    /* renamed from: z0 */
    public InterfaceC5091o0 mo17727z0() {
        return (InterfaceC5091o0) this.mixerNavigationController.getValue();
    }
}
