package hu;

import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.aliexpress.service.app.AbstractC8160a;
import p035b7.C3317h;
import p546r7.AbstractC20679a;
import p562rp.AbstractC20854a;

/* renamed from: hu.b */
/* loaded from: classes4.dex */
public class C15208b extends AbstractC20854a {
    public C15208b(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public String getCustomUrl() {
        return super.getCustomUrl();
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public C3317h getExtraHeaders() {
        return C3317h.m15027e("ali_did", Uri.encode(AbstractC20679a.m66169c(AbstractC8160a.m30717b())));
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public void setCustomUrl(String str) {
        if (str.startsWith(WVUtils.URL_SEPARATOR)) {
            str = "https:" + str;
        }
        super.setCustomUrl(str);
    }
}
