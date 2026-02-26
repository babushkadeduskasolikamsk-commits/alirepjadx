package p342jt;

import android.app.Activity;
import android.text.TextUtils;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.module.share.service.IShareIconCallback;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.pojo.message.ImageContent;
import com.aliexpress.module.share.service.pojo.message.LinkContent;
import com.aliexpress.module.share.service.pojo.message.MediaContent;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import com.aliexpress.service.utils.AbstractC8182a;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dk.C14059a;
import gt.AbstractC14959f;
import java.util.ArrayList;
import java.util.List;
import p374ku.C18780e;
import st.AbstractC21600h;

/* renamed from: jt.g */
/* loaded from: classes4.dex */
public abstract class AbstractC17543g {
    /* renamed from: a */
    public static List m57291a(List list) {
        return (list == null || list.size() < 3) ? list : list.subList(0, list.size() - 3);
    }

    /* renamed from: b */
    public static List m57292b(List list) {
        if (list == null || list.size() < 3) {
            return list;
        }
        int size = list.size();
        return list.subList(size - 3, size);
    }

    /* renamed from: c */
    public static void m57293c() {
        if (!C14059a.m49704b().m49706a("isLoadCountryShareChannel", false) || C18780e.m60429b().m60430a().mo30726d()) {
            AbstractC14959f.m52340b();
        }
    }

    /* renamed from: d */
    public static void m57294d(IShareIconCallback iShareIconCallback, String str, String str2, String str3) {
        if (C7039f.f22165a.mo26839a()) {
            AbstractC14959f.m52341c(iShareIconCallback, str, str2, str3);
        }
    }

    /* renamed from: e */
    public static ShareMessage m57295e(Activity activity, ShareMessage shareMessage, int i11, IShareUnit iShareUnit) {
        try {
            AbstractC21600h.f63960a = System.currentTimeMillis();
            AbstractC21600h.f63962c = C7940a.f24493a.mo29931b().getCountry().getIsoCode();
            if (AbstractC8182a.m30819B(activity)) {
                AbstractC21600h.f63964e = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
            } else {
                AbstractC21600h.f63964e = "false";
            }
            shareMessage.setShareIndex(i11);
            shareMessage.setSecondScreenChannel(i11 >= 6);
            AbstractC21600h.f63961b = ShareConstants.getSnsNameByPkgId(iShareUnit.getUnitInfo().getPkgId());
            C17541e.f50671a.m57290d(iShareUnit.getUnitInfo().getPkgId());
            if (!TextUtils.isEmpty(shareMessage.getBizType())) {
                AbstractC21600h.f63965f = shareMessage.getBizType();
            }
            if (!TextUtils.isEmpty(shareMessage.getSpreadType())) {
                AbstractC21600h.f63966g = shareMessage.getSpreadType();
            }
        } catch (Exception unused) {
        }
        if (shareMessage != null && shareMessage.getMediaContent() != null) {
            MediaContent mediaContent = shareMessage.getMediaContent();
            if (iShareUnit.getUnitInfo() != null && iShareUnit.getUnitInfo().getPkgId() != null && iShareUnit.getUnitInfo().getPkgId().equals(UnitInfoFactory.PACKAGEID_INSTAGRAM) && (mediaContent instanceof LinkContent)) {
                LinkContent linkContent = (LinkContent) mediaContent;
                if (linkContent.getOriginalThumbUrl() != null) {
                    ImageContent imageContent = new ImageContent();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(linkContent.getOriginalThumbUrl());
                    imageContent.setUrlPathList(arrayList);
                    shareMessage.setMediaContent(imageContent);
                }
            }
        }
        if (shareMessage != null && !TextUtils.isEmpty(shareMessage.getBizType()) && shareMessage.getBizType().equals("socialFission") && iShareUnit.getUnitInfo() != null && iShareUnit.getUnitInfo().getPkgId() != null && iShareUnit.getUnitInfo().getPkgId().equals(UnitInfoFactory.PACKAGEID_TWITTER)) {
            MediaContent mediaContent2 = shareMessage.getMediaContent();
            if (mediaContent2 instanceof ImageContent) {
                ImageContent imageContent2 = (ImageContent) mediaContent2;
                if (imageContent2.getUrlPathList() != null && imageContent2.getUrlPathList().size() > 0) {
                    LinkContent linkContent2 = new LinkContent();
                    linkContent2.setLinkUrl(shareMessage.getOriginContentUrl());
                    linkContent2.setOriginalThumbUrl(imageContent2.getUrlPathList().get(0));
                    shareMessage.setMediaContent(linkContent2);
                }
            }
        }
        return shareMessage;
    }
}
