package p169dw;

import android.os.Bundle;
import android.util.Log;
import com.bytedance.sdk.open.aweme.common.model.BaseReq;
import p829zv.AbstractC23451d;
import p829zv.C23450c;

/* renamed from: dw.a */
/* loaded from: classes4.dex */
public class C14088a extends BaseReq {

    /* renamed from: b */
    public String f41651b;

    /* renamed from: d */
    public C23450c f41653d;

    /* renamed from: e */
    public String f41654e;

    /* renamed from: f */
    public String f41655f;

    /* renamed from: g */
    public String f41656g;

    /* renamed from: h */
    public String f41657h;

    /* renamed from: i */
    public Bundle f41658i;

    /* renamed from: a */
    public int f41650a = 0;

    /* renamed from: c */
    public int f41652c = 2;

    public C14088a(Bundle bundle) {
        fromBundle(bundle);
    }

    @Override // com.bytedance.sdk.open.aweme.common.model.BaseReq
    public boolean checkArgs() {
        C23450c c23450c = this.f41653d;
        if (c23450c != null) {
            return c23450c.m74204a();
        }
        Log.e("Aweme.OpenSDK.Share", "checkArgs fail ,mediaContent is null");
        return false;
    }

    @Override // com.bytedance.sdk.open.aweme.common.model.BaseReq
    public void fromBundle(Bundle bundle) {
        this.f41654e = bundle.getString("_aweme_open_sdk_params_caller_package");
        this.f41655f = bundle.getString("_aweme_open_sdk_params_caller_sdk_version");
        this.f41658i = bundle.getBundle("_aweme_open_sdk_params_extra");
        this.callerLocalEntry = bundle.getString("_aweme_open_sdk_params_caller_local_entry");
        this.f41657h = bundle.getString("_aweme_open_sdk_params_state");
        this.f41656g = bundle.getString("_aweme_open_sdk_params_client_key");
        this.f41650a = bundle.getInt("_aweme_open_sdk_params_target_scene", 0);
        this.f41651b = bundle.getString("_aweme_open_sdk_params_target_scene", "");
        this.f41653d = C23450c.a.m74205a(bundle);
        AbstractC23451d.m74207a(bundle);
    }

    @Override // com.bytedance.sdk.open.aweme.common.model.BaseReq
    public int getType() {
        return 3;
    }

    @Override // com.bytedance.sdk.open.aweme.common.model.BaseReq
    public void toBundle(Bundle bundle) {
        bundle.putInt("_aweme_open_sdk_params_type", getType());
        bundle.putBundle("_aweme_open_sdk_params_extra", this.f41658i);
        bundle.putString("_aweme_open_sdk_params_caller_local_entry", this.callerLocalEntry);
        bundle.putString("_aweme_open_sdk_params_client_key", this.f41656g);
        bundle.putString("_aweme_open_sdk_params_caller_sdk_version", this.f41655f);
        bundle.putString("_aweme_open_sdk_params_caller_package", this.f41654e);
        bundle.putString("_aweme_open_sdk_params_state", this.f41657h);
        bundle.putAll(C23450c.a.m74206b(this.f41653d, false));
        bundle.putInt("_aweme_open_sdk_params_target_scene", this.f41650a);
        bundle.putString("_aweme_open_sdk_params_target_scene", this.f41651b);
    }
}
