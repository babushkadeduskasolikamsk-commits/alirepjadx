package p794yv;

import android.os.Bundle;
import aw.InterfaceC3103a;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.common.model.BaseResp;
import p722wv.InterfaceC22837a;

/* renamed from: yv.a */
/* loaded from: classes4.dex */
public class C23263a implements InterfaceC3103a {
    @Override // aw.InterfaceC3103a
    /* renamed from: a */
    public boolean mo14460a(int i11, Bundle bundle, InterfaceC22837a interfaceC22837a) {
        if (bundle != null && interfaceC22837a != null) {
            if (i11 == 1) {
                Authorization.Request request = new Authorization.Request(bundle);
                if (!request.checkArgs()) {
                    return false;
                }
                String str = request.scope;
                if (str != null) {
                    request.scope = str.replace(" ", "");
                }
                String str2 = request.optionalScope1;
                if (str2 != null) {
                    request.optionalScope1 = str2.replace(" ", "");
                }
                String str3 = request.optionalScope0;
                if (str3 != null) {
                    request.optionalScope0 = str3.replace(" ", "");
                }
                interfaceC22837a.mo18884Q0(request);
                return true;
            }
            if (i11 == 2) {
                BaseResp response = new Authorization.Response(bundle);
                if (response.checkArgs()) {
                    interfaceC22837a.mo18885T(response);
                    return true;
                }
            }
        }
        return false;
    }
}
