package com.aliexpress.module.share.service;

import android.content.Context;
import android.net.Uri;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.module.share.service.pojo.GetShortUrlResult;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import gt.C14955b;
import java.util.HashMap;
import p166dt.InterfaceC14081d;
import p607sp.AbstractC21585b;
import st.AbstractC21600h;

/* loaded from: classes4.dex */
public class ShortUrlHelper {
    public static void getShortUrl(String str, String str2, String str3, String str4, Context context, InterfaceC14081d interfaceC14081d, boolean z11) {
        new ShareShortUrlTask(str, str2, ShareConstants.getSnsNameByPkgId(str3), str4, context, new String[0], interfaceC14081d, z11, str, str2, str3, str4, context) { // from class: com.aliexpress.module.share.service.ShortUrlHelper.1
            final /* synthetic */ String val$bizType;
            final /* synthetic */ Context val$context;
            final /* synthetic */ String val$genShort;
            final /* synthetic */ InterfaceC14081d val$iShareShortUrl;
            final /* synthetic */ boolean val$needRetry;
            final /* synthetic */ String val$originalUrl;
            final /* synthetic */ String val$snsPkgId;

            {
                this.val$needRetry = z11;
                this.val$originalUrl = str;
                this.val$genShort = str2;
                this.val$snsPkgId = str3;
                this.val$bizType = str4;
                this.val$context = context;
            }

            @Override // com.aliexpress.module.share.service.ShareShortUrlTask
            public void generateFailed(String str5) {
                if (this.val$needRetry) {
                    Uri.Builder builderBuildUpon = Uri.parse(this.val$originalUrl).buildUpon();
                    String string = builderBuildUpon.query(ShareConstants.SHARE_TITLE).toString();
                    if (AbstractC8194m.m30886g(string)) {
                        builderBuildUpon.appendQueryParameter(ShareConstants.SHARE_TITLE, string.substring(0, string.length() / 2));
                    }
                    ShortUrlHelper.getShortUrl(this.val$originalUrl, this.val$genShort, this.val$snsPkgId, this.val$bizType, this.val$context, null, false);
                }
            }

            @Override // com.aliexpress.module.share.service.ShareShortUrlTask
            public void sendShareIntent(String str5, Context context2, String... strArr) {
            }
        }.fireOnParallel();
    }

    public static GetShortUrlResult syncRequestShortUrl(String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C14955b c14955b = new C14955b();
        c14955b.m52333g(str);
        c14955b.m52335i(str2);
        HashMap map = new HashMap();
        map.put(Constants.KEY_PACKAGE_NAME, AbstractC21585b.b.m69235a());
        map.put("clientVersion", AbstractC21585b.b.m69236b());
        map.put("businessType", str3);
        c14955b.m52334h(JSON.toJSONString(map));
        try {
            GetShortUrlResult getShortUrlResultRequest = c14955b.request();
            try {
                String str4 = (System.currentTimeMillis() - jCurrentTimeMillis) + "";
                HashMap map2 = new HashMap();
                map2.put("requestTime", str4);
                map2.put("snsType", AbstractC21600h.f63961b);
                map2.put("isWifi", AbstractC21600h.f63964e);
                map2.put("isSuccess", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                map2.put("businessType", AbstractC21600h.f63965f);
                map2.put("spreadType", AbstractC21600h.f63966g);
                map2.put(InsAccessToken.USER_ID, C7039f.f22165a.m26850i().memberSeq + "");
                map2.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
                TrackUtil.onCommitEvent("share_generate_url", map2);
                return getShortUrlResultRequest;
            } catch (Exception unused) {
                return getShortUrlResultRequest;
            }
        } catch (Exception unused2) {
            return null;
        }
    }
}
