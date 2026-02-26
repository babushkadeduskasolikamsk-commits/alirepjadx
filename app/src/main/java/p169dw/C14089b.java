package p169dw;

import android.os.Bundle;
import com.bytedance.sdk.open.aweme.common.model.BaseResp;

/* renamed from: dw.b */
/* loaded from: classes4.dex */
public class C14089b extends BaseResp {

    /* renamed from: a */
    public String f41659a;

    public C14089b(Bundle bundle) {
        fromBundle(bundle);
    }

    @Override // com.bytedance.sdk.open.aweme.common.model.BaseResp
    public void fromBundle(Bundle bundle) {
        this.errorCode = bundle.getInt("_aweme_open_sdk_params_error_code");
        this.errorMsg = bundle.getString("_aweme_open_sdk_params_error_msg");
        this.extras = bundle.getBundle("_aweme_open_sdk_params_extra");
        this.f41659a = bundle.getString("_aweme_open_sdk_params_state");
    }

    @Override // com.bytedance.sdk.open.aweme.common.model.BaseResp
    public int getType() {
        return 4;
    }

    @Override // com.bytedance.sdk.open.aweme.common.model.BaseResp
    public void toBundle(Bundle bundle) {
        bundle.putInt("_aweme_open_sdk_params_error_code", this.errorCode);
        bundle.putString("_aweme_open_sdk_params_error_msg", this.errorMsg);
        bundle.putInt("_aweme_open_sdk_params_type", getType());
        bundle.putBundle("_aweme_open_sdk_params_extra", this.extras);
        bundle.putString("_aweme_open_sdk_params_state", this.f41659a);
    }
}
