package p140ct;

import android.content.Context;
import android.text.TextUtils;
import androidx.view.ComponentActivity;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.IShareStatisticProvider;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.ShareServiceHelperInner;
import com.aliexpress.module.share.service.pojo.message.ImageContent;
import com.aliexpress.module.share.service.pojo.message.LinkContent;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfo;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import java.util.HashMap;
import java.util.List;
import p166dt.AbstractC14079b;
import st.C21594b;

/* renamed from: ct.d */
/* loaded from: classes4.dex */
public class C13837d extends AbstractC14079b {

    /* renamed from: ct.d$a */
    public static class a implements IShareCallback {

        /* renamed from: a */
        public IShareCallback f41139a;

        /* renamed from: b */
        public ShareMessage f41140b;

        public a(IShareCallback iShareCallback, ShareMessage shareMessage) {
            this.f41139a = iShareCallback;
            this.f41140b = shareMessage;
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getMoreShareStatisticProvider() {
            return this.f41139a.getMoreShareStatisticProvider();
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getShareStatisticProvider() {
            return this.f41139a.getMoreShareStatisticProvider();
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareFailed(IShareUnit iShareUnit, ShareMessage shareMessage, String str, String str2) {
            IShareCallback iShareCallback = this.f41139a;
            if (iShareCallback != null) {
                iShareCallback.onShareFailed(iShareUnit, this.f41140b, str, str2);
            }
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareSucceed(IShareUnit iShareUnit, ShareMessage shareMessage) {
            IShareCallback iShareCallback = this.f41139a;
            if (iShareCallback != null) {
                iShareCallback.onShareSucceed(iShareUnit, this.f41140b);
            }
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onStartShare(IShareUnit iShareUnit, ShareMessage shareMessage) {
            IShareCallback iShareCallback = this.f41139a;
            if (iShareCallback != null) {
                iShareCallback.onStartShare(iShareUnit, this.f41140b);
            }
        }
    }

    public C13837d(Context context) {
        super(UnitInfoFactory.buildMoreShareUnitInfo(context));
    }

    @Override // p166dt.AbstractC14079b
    /* renamed from: k */
    public void mo49064k(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        List<String> urlPathList;
        if (!shareContext.shouldUseSystemSharing()) {
            m49066m(shareMessage);
        }
        ShareContext shareContextM74276clone = shareContext.m74276clone();
        shareContextM74276clone.dismissWhenShareFinished = true;
        ShareMessage shareMessageCopy = shareMessage.copy();
        LinkContent linkContent = new LinkContent();
        linkContent.setLinkUrl(shareMessage.getOriginContentUrl());
        if ((shareMessage.getMediaContent() instanceof ImageContent) && (urlPathList = ((ImageContent) shareMessage.getMediaContent()).getUrlPathList()) != null && !urlPathList.isEmpty()) {
            linkContent.setThumbUrl(urlPathList.get(0));
        }
        shareMessageCopy.setMediaContent(linkContent);
        ShareServiceHelperInner.buildIntentAndShare(componentActivity, shareMessageCopy, shareMessageCopy.getMediaContent(), shareContextM74276clone, new a(iShareCallback, m49753c()));
    }

    /* renamed from: m */
    public final void m49066m(ShareMessage shareMessage) {
        try {
            HashMap map = new HashMap();
            if (getUnitInfo() != null) {
                UnitInfo unitInfo = getUnitInfo();
                map.put("snsId", unitInfo.getPkgId());
                map.put("snsName", ShareConstants.getSnsNameByPkgId(unitInfo.getPkgId()));
            }
            map.put(ShareConstants.SHARE_BIZTYPE, shareMessage.getBizType());
            if (!TextUtils.isEmpty(shareMessage.getSpreadType())) {
                map.put("spreadType", shareMessage.getSpreadType());
            }
            map.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
            try {
                map.put(InsAccessToken.USER_ID, C7039f.f22165a.m26850i().accountId);
            } catch (IllegalStateException e11) {
                e11.printStackTrace();
            }
            map.put("templateId", shareMessage.getTemplateId());
            map.put("pannelBucketStatus", C21594b.f63954a.m69263a());
            TrackUtil.onUserClick("share_page", "share_more_page_click", map);
        } catch (Exception unused) {
        }
    }
}
