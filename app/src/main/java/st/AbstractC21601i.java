package st;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.UnitInfo;
import java.util.HashMap;

/* renamed from: st.i */
/* loaded from: classes4.dex */
public abstract class AbstractC21601i {
    /* renamed from: a */
    public static void m69278a(ShareMessage shareMessage, UnitInfo unitInfo, long j11, boolean z11) {
        HashMap map = new HashMap();
        try {
            map.put("snsType", AbstractC21600h.f63961b);
            map.put("country", AbstractC21600h.f63962c);
            map.put("isWifi", AbstractC21600h.f63964e);
            map.put("snsName", ShareConstants.getSnsNameByPkgId(unitInfo.getPkgId()));
            map.put("isSuccess", String.valueOf(z11));
            map.put("requestTime", String.valueOf(j11));
            map.put("businessType", shareMessage.getBizType());
            map.put("spreadType", shareMessage.getSpreadType());
            map.put("pannelBucketStatus", C21594b.f63954a.m69263a());
            TrackUtil.onCommitEvent("ShareGetContentTimeRecord", map);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public static void m69279b(String str) {
        TrackUtil.onCommitEvent(str, new HashMap());
    }

    /* renamed from: c */
    public static void m69280c(boolean z11) {
        HashMap map = new HashMap();
        try {
            map.put("itemClickTime", (System.currentTimeMillis() - AbstractC21600h.f63960a) + "");
            map.put("snsType", AbstractC21600h.f63961b);
            map.put("country", AbstractC21600h.f63962c);
            map.put("haveCache", AbstractC21600h.f63963d);
            map.put("isWifi", AbstractC21600h.f63964e);
            map.put("isGenerateImg", String.valueOf(z11));
            map.put("pannelBucketStatus", C21594b.f63954a.m69263a());
            TrackUtil.onCommitEvent("ShareTimeRecord", map);
        } catch (Exception unused) {
        }
    }
}
