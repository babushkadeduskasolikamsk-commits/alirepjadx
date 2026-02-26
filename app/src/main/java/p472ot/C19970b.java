package p472ot;

import android.text.TextUtils;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.module.share.service.BaseShareStatisticProvider;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import java.util.HashMap;
import st.C21594b;

/* renamed from: ot.b */
/* loaded from: classes4.dex */
public class C19970b extends BaseShareStatisticProvider {
    @Override // com.aliexpress.module.share.service.IShareStatisticProvider
    public String getExposeName() {
        return "share_page_icon_show";
    }

    @Override // com.aliexpress.module.share.service.BaseShareStatisticProvider, com.aliexpress.module.share.service.IShareStatisticProvider
    public String getPage() {
        return "share_page";
    }

    @Override // com.aliexpress.module.share.service.BaseShareStatisticProvider, com.aliexpress.module.share.service.IShareStatisticProvider
    public String getSPM_B() {
        return "share";
    }

    @Override // com.aliexpress.module.share.service.BaseShareStatisticProvider, com.aliexpress.module.share.service.IShareStatisticProvider
    public boolean needTrack() {
        return true;
    }

    @Override // com.aliexpress.module.share.service.IShareStatisticProvider
    public void onItemClicked(IShareUnit iShareUnit, ShareMessage shareMessage) {
        HashMap<String, String> trackMap = getTrackMap(iShareUnit, shareMessage);
        trackMap.put("pannelBucketStatus", C21594b.f63954a.m69263a());
        trackMap.put("inSecondScreen", shareMessage.isSecondScreenChannel() + "");
        trackMap.put("shareChannelIndex", shareMessage.getShareIndex() + "");
        if (!TextUtils.isEmpty(shareMessage.getSpreadType())) {
            trackMap.put("spreadType", shareMessage.getSpreadType());
        }
        TrackUtil.onUserClick(getPage(), "share_sns_initialize_click", trackMap);
    }
}
