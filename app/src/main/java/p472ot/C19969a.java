package p472ot;

import android.text.TextUtils;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.module.share.service.BaseShareStatisticProvider;
import com.aliexpress.module.share.service.pojo.message.LinkContent;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.HashMap;
import st.C21594b;

/* renamed from: ot.a */
/* loaded from: classes4.dex */
public class C19969a extends BaseShareStatisticProvider {

    /* renamed from: a */
    public String f58651a;

    /* renamed from: b */
    public String f58652b;

    public C19969a(String str, String str2) {
        this.f58651a = str;
        this.f58652b = str2;
    }

    /* renamed from: a */
    public final void m64210a(String str, String str2, IShareUnit iShareUnit, ShareMessage shareMessage) {
        HashMap<String, String> trackMap = getTrackMap(iShareUnit, shareMessage);
        trackMap.put("snsId", str2);
        trackMap.put("snsName", str);
        trackMap.put("pannelBucketStatus", C21594b.f63954a.m69263a());
        TrackUtil.onUserClick(getPage(), "share_more_page_click", trackMap);
    }

    /* renamed from: b */
    public final void m64211b(IShareUnit iShareUnit, ShareMessage shareMessage, String str) {
        String linkUrl = this.f58652b;
        if (TextUtils.isEmpty(linkUrl) && (shareMessage.getMediaContent() instanceof LinkContent)) {
            linkUrl = ((LinkContent) shareMessage.getMediaContent()).getLinkUrl();
        }
        if (TextUtils.isEmpty(linkUrl)) {
            AbstractC8190i.m30867e("ShareFragmentV2", "updateShareTargetType shortUrl is null, not call mtop to update", new Object[0]);
            return;
        }
        try {
            if (UnitInfoFactory.isVK(iShareUnit.getUnitInfo())) {
                str = "VK";
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        AbstractC8190i.m30867e("ShareFragmentV2", "updateShareTargetType shortUrl: " + linkUrl + ", shareTargetType: " + str, new Object[0]);
    }

    @Override // com.aliexpress.module.share.service.IShareStatisticProvider
    public String getExposeName() {
        return "share_more_page_show";
    }

    @Override // com.aliexpress.module.share.service.BaseShareStatisticProvider, com.aliexpress.module.share.service.IShareStatisticProvider
    public String getPage() {
        if (TextUtils.isEmpty(this.f58651a)) {
            return "share_more_page";
        }
        return "share_more_page_" + this.f58651a;
    }

    @Override // com.aliexpress.module.share.service.BaseShareStatisticProvider, com.aliexpress.module.share.service.IShareStatisticProvider
    public String getSPM_B() {
        return "share_more_page";
    }

    @Override // com.aliexpress.module.share.service.BaseShareStatisticProvider, com.aliexpress.module.share.service.IShareStatisticProvider
    public boolean needTrack() {
        return true;
    }

    @Override // com.aliexpress.module.share.service.IShareStatisticProvider
    public void onItemClicked(IShareUnit iShareUnit, ShareMessage shareMessage) {
        String channelName;
        String pkgId;
        if (iShareUnit == null || iShareUnit.getUnitInfo() == null) {
            channelName = null;
            pkgId = null;
        } else {
            channelName = iShareUnit.getUnitInfo().getChannelName();
            pkgId = iShareUnit.getUnitInfo().getPkgId();
        }
        if (TextUtils.isEmpty(this.f58651a)) {
            m64210a(channelName, pkgId, iShareUnit, shareMessage);
        } else {
            m64210a(channelName + "_" + this.f58651a, pkgId, iShareUnit, shareMessage);
        }
        if (TextUtils.isEmpty(channelName) || shareMessage == null) {
            return;
        }
        m64211b(iShareUnit, shareMessage, channelName);
    }
}
