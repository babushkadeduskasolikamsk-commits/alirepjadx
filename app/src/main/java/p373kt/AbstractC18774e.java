package p373kt;

import android.app.Activity;
import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.adjust.sdk.Constants;
import com.alibaba.fastjson.JSON;
import com.aliexpress.module.share.provider.ShareImageProvider;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.pojo.AerSystemSharingAnalyticsInfo;
import com.aliexpress.module.share.service.pojo.ShareParamsExternal;
import com.aliexpress.module.share.service.pojo.message.ImageContent;
import com.aliexpress.module.share.service.pojo.message.LinkContent;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.pojo.message.VideoContent;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import mt.C19207a;
import p734x6.AbstractC22919a;

/* renamed from: kt.e */
/* loaded from: classes4.dex */
public abstract class AbstractC18774e {
    /* renamed from: a */
    public static C19207a m60406a(Map map, String str) throws UnsupportedEncodingException {
        String strDecode;
        String str2;
        String str3 = (String) map.get("channel");
        String str4 = (String) map.get(ShareConstants.SHARE_TITLE);
        String str5 = (String) map.get("imageUrl");
        if (str5 != null && str5.startsWith(WVUtils.URL_SEPARATOR)) {
            str5 = "https:" + str5;
        }
        String str6 = (String) map.get("content");
        String str7 = (String) map.get("url");
        String str8 = (String) map.get("preContent");
        String str9 = (String) map.get("deepLink");
        String str10 = (String) map.get("from");
        String str11 = (String) map.get("requestCode");
        String str12 = (String) map.get("genShort");
        String str13 = (String) map.get(ShareConstants.SHARE_IMAGE_LIST);
        String str14 = (String) map.get(ShareConstants.SHARE_IMAGE_CONTENT_LIST);
        String str15 = (String) map.get("invitationCode");
        String str16 = (String) map.get("useCustomType");
        String str17 = (String) map.get(ShareConstants.SHARE_SCENE);
        String str18 = (String) map.get(ShareConstants.SHARE_BIZTYPE);
        String str19 = (String) map.get("spreadType");
        String str20 = (String) map.get("platform");
        String str21 = (String) map.get(ShareConstants.SHARE_DESC);
        String str22 = (String) map.get("material");
        String str23 = (String) map.get("typeView");
        String str24 = (String) map.get(AerSystemSharingAnalyticsInfo.LOCAL_TRACK_PARAMS_KEY);
        String str25 = (String) map.get(AerSystemSharingAnalyticsInfo.USER_TRACK_PARAMS_KEY);
        String strDecode2 = (String) map.get("sharingProgressViewLevel");
        C19207a c19207a = new C19207a();
        try {
            if (!TextUtils.isEmpty(str3)) {
                try {
                    c19207a.m61515e(URLDecoder.decode(str3, Constants.ENCODING));
                } catch (Exception unused) {
                    strDecode2 = strDecode2;
                    strDecode = str23;
                    c19207a.m61536z(str16);
                    c19207a.m61528r(str17);
                    c19207a.m61514d(str18);
                    c19207a.m61533w(str19);
                    c19207a.m61529s(str);
                    c19207a.m61525o(str20);
                    c19207a.m61518h(str21);
                    c19207a.m61535y(strDecode);
                    c19207a.m61532v(strDecode2);
                    return c19207a;
                }
            }
            try {
                if (!TextUtils.isEmpty(str4)) {
                    c19207a.m61534x(URLDecoder.decode(str4, Constants.ENCODING));
                }
                if (!TextUtils.isEmpty(str5)) {
                    c19207a.m61523m(URLDecoder.decode(str5, Constants.ENCODING));
                }
                if (!TextUtils.isEmpty(str6)) {
                    c19207a.m61516f(URLDecoder.decode(str6, Constants.ENCODING));
                }
                if (!TextUtils.isEmpty(str7)) {
                    c19207a.m61531u(URLDecoder.decode(str7, Constants.ENCODING));
                }
                if (!TextUtils.isEmpty(str12)) {
                    c19207a.m61520j(URLDecoder.decode(str12, Constants.ENCODING));
                }
                if (!TextUtils.isEmpty(str8)) {
                    c19207a.m61526p(URLDecoder.decode(str8, Constants.ENCODING));
                }
                if (!TextUtils.isEmpty(str9)) {
                    c19207a.m61517g(URLDecoder.decode(str9, Constants.ENCODING));
                }
                if (!TextUtils.isEmpty(str10)) {
                    c19207a.m61519i(URLDecoder.decode(str10, Constants.ENCODING));
                }
                if (!TextUtils.isEmpty(str11)) {
                    c19207a.m61527q(URLDecoder.decode(str11, Constants.ENCODING));
                }
                if (!TextUtils.isEmpty(str13)) {
                    c19207a.m61522l(URLDecoder.decode(str13, Constants.ENCODING));
                }
                if (!TextUtils.isEmpty(str14)) {
                    c19207a.m61521k(URLDecoder.decode(str14, Constants.ENCODING));
                }
                if (!TextUtils.isEmpty(str15)) {
                    c19207a.f56024t = URLDecoder.decode(str15, Constants.ENCODING);
                }
                if (!TextUtils.isEmpty(str22)) {
                    c19207a.m61524n(URLDecoder.decode(str22, Constants.ENCODING));
                }
                if (TextUtils.isEmpty(str23)) {
                    strDecode = str23;
                } else {
                    strDecode = str23;
                    try {
                        strDecode = URLDecoder.decode(strDecode, Constants.ENCODING);
                    } catch (Exception unused2) {
                        strDecode2 = strDecode2;
                        str23 = strDecode;
                        strDecode = str23;
                        c19207a.m61536z(str16);
                        c19207a.m61528r(str17);
                        c19207a.m61514d(str18);
                        c19207a.m61533w(str19);
                        c19207a.m61529s(str);
                        c19207a.m61525o(str20);
                        c19207a.m61518h(str21);
                        c19207a.m61535y(strDecode);
                        c19207a.m61532v(strDecode2);
                        return c19207a;
                    }
                }
                try {
                    if (TextUtils.isEmpty(strDecode2)) {
                        strDecode2 = strDecode2;
                    } else {
                        str2 = strDecode2;
                        try {
                            strDecode2 = URLDecoder.decode(str2, Constants.ENCODING);
                        } catch (Exception unused3) {
                            str23 = strDecode;
                            strDecode2 = str2;
                            strDecode = str23;
                            c19207a.m61536z(str16);
                            c19207a.m61528r(str17);
                            c19207a.m61514d(str18);
                            c19207a.m61533w(str19);
                            c19207a.m61529s(str);
                            c19207a.m61525o(str20);
                            c19207a.m61518h(str21);
                            c19207a.m61535y(strDecode);
                            c19207a.m61532v(strDecode2);
                            return c19207a;
                        }
                    }
                    try {
                        c19207a.m61530t(new AerSystemSharingAnalyticsInfo(str24, str25));
                    } catch (Exception unused4) {
                        str23 = strDecode;
                        strDecode = str23;
                        c19207a.m61536z(str16);
                        c19207a.m61528r(str17);
                        c19207a.m61514d(str18);
                        c19207a.m61533w(str19);
                        c19207a.m61529s(str);
                        c19207a.m61525o(str20);
                        c19207a.m61518h(str21);
                        c19207a.m61535y(strDecode);
                        c19207a.m61532v(strDecode2);
                        return c19207a;
                    }
                } catch (Exception unused5) {
                    str2 = strDecode2;
                }
            } catch (Exception unused6) {
                str2 = strDecode2;
            }
        } catch (Exception unused7) {
        }
        c19207a.m61536z(str16);
        c19207a.m61528r(str17);
        c19207a.m61514d(str18);
        c19207a.m61533w(str19);
        c19207a.m61529s(str);
        c19207a.m61525o(str20);
        c19207a.m61518h(str21);
        c19207a.m61535y(strDecode);
        c19207a.m61532v(strDecode2);
        return c19207a;
    }

    /* renamed from: b */
    public static void m60407b(Activity activity, List list, ShareMessage shareMessage) {
        Uri uriForFile;
        String str = (String) list.get(0);
        String type = null;
        try {
            uriForFile = FileProvider.getUriForFile(activity, AbstractC22919a.m72628a(activity, ShareImageProvider.class), new File(str));
        } catch (Exception unused) {
            AbstractC8190i.m30865c("ShareFlow", "File Selector", "The selected file can't be shared: " + str);
            uriForFile = null;
        }
        if (uriForFile != null && activity.getContentResolver() != null) {
            type = activity.getContentResolver().getType(uriForFile);
        }
        if (TextUtils.isEmpty(type)) {
            return;
        }
        if (type == null || !type.startsWith("image/")) {
            VideoContent videoContent = new VideoContent();
            videoContent.setFilePathList(list);
            shareMessage.setMediaContent(videoContent);
        } else {
            ImageContent imageContent = new ImageContent();
            imageContent.setFilePathList(list);
            shareMessage.setMediaContent(imageContent);
        }
    }

    /* renamed from: c */
    public static ShareParamsExternal m60408c(C19207a c19207a, String str, String str2, String str3, String str4) {
        ShareParamsExternal shareParamsExternal = new ShareParamsExternal();
        shareParamsExternal.title = c19207a.f56006b;
        shareParamsExternal.commentText = c19207a.f56008d;
        shareParamsExternal.sharingUrl = str;
        shareParamsExternal.shareImageList = new ArrayList();
        if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            shareParamsExternal.shareImageList.addAll(Arrays.asList(str3.split(",")));
        }
        if (str2 != null) {
            shareParamsExternal.shareImageList.add(str2);
        }
        shareParamsExternal.scene = str4;
        shareParamsExternal.bizType = c19207a.f56019o;
        shareParamsExternal.spreadType = c19207a.f56020p;
        shareParamsExternal.material = c19207a.f56025u;
        shareParamsExternal.sellerId = c19207a.f56021q;
        shareParamsExternal.description = c19207a.f56023s;
        shareParamsExternal.genShort = c19207a.f56013i;
        shareParamsExternal.platform = c19207a.f56022r;
        shareParamsExternal.invitationCode = c19207a.f56024t;
        shareParamsExternal.shouldUseSystemSharing = Boolean.valueOf("system".equals(c19207a.m61513c()));
        shareParamsExternal.blockScreenWhileSharing = Boolean.valueOf(!"widget".equals(c19207a.m61512b()));
        shareParamsExternal.systemSharingAnalyticsInfo = c19207a.m61511a();
        if (AbstractC8194m.m30886g(c19207a.f56018n)) {
            try {
                shareParamsExternal.imageContentList = (List) JSON.parseObject(c19207a.f56018n, List.class);
                return shareParamsExternal;
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
        return shareParamsExternal;
    }

    /* renamed from: d */
    public static ShareMessage m60409d(Activity activity, C19207a c19207a, List list, String str, boolean z11) {
        ShareMessage shareMessage = new ShareMessage();
        shareMessage.setSpreadType(c19207a.f56020p);
        shareMessage.setTitle(c19207a.f56006b);
        shareMessage.setContent(c19207a.f56008d);
        shareMessage.setPreContent(c19207a.f56010f);
        shareMessage.setContentUrl(str);
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty((CharSequence) list.get(0))) {
            if (!TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(c19207a.f56008d)) {
                    shareMessage.setContent(str);
                } else {
                    shareMessage.setContent(c19207a.f56008d + "\n" + str);
                }
            }
            m60407b(activity, list, shareMessage);
            if (!TextUtils.isEmpty(str) && z11) {
                ShareMessage shareMessageCopy = shareMessage.copy();
                ShareMessage shareMessageCopy2 = shareMessageCopy.copy();
                LinkContent linkContent = new LinkContent();
                linkContent.setThumbUrl(c19207a.f56007c);
                linkContent.setLinkUrl(str);
                shareMessageCopy2.setMediaContent(linkContent);
                shareMessageCopy.appendExtraInfo(UnitInfoFactory.PACKAGEID_PINTEREST_WEB, shareMessageCopy2);
                shareMessage.appendExtraInfo(UnitInfoFactory.PACKAGEID_PINTEREST_UNIFY, shareMessageCopy);
                ShareMessage shareMessageCopy3 = shareMessage.copy();
                ShareMessage shareMessageCopy4 = shareMessageCopy3.copy();
                shareMessageCopy4.setMediaContent(linkContent.copy());
                shareMessageCopy3.appendExtraInfo(UnitInfoFactory.PACKAGEID_VK_WEB, shareMessageCopy4);
                shareMessage.appendExtraInfo(UnitInfoFactory.PACKAGEID_VK_UNIFY, shareMessageCopy3);
            }
        } else if (!TextUtils.isEmpty(str)) {
            LinkContent linkContent2 = new LinkContent();
            linkContent2.setThumbUrl(c19207a.f56007c);
            linkContent2.setLinkUrl(str);
            shareMessage.setMediaContent(linkContent2);
        }
        if (!TextUtils.isEmpty(str)) {
            ShareMessage shareMessage2 = new ShareMessage();
            shareMessage2.setSpreadType(c19207a.f56020p);
            shareMessage2.setTitle(c19207a.f56006b);
            shareMessage2.setContent(c19207a.f56008d);
            LinkContent linkContent3 = new LinkContent();
            linkContent3.setLinkUrl(str);
            linkContent3.setThumbUrl(c19207a.f56007c);
            shareMessage2.setMediaContent(linkContent3);
            shareMessage.appendExtraInfo(UnitInfoFactory.PACKAGEID_QR_CODE, shareMessage2);
        }
        return shareMessage;
    }

    /* renamed from: e */
    public static ShareMessage m60410e(ShareParamsExternal shareParamsExternal, boolean z11) {
        ShareMessage shareMessage = new ShareMessage();
        shareMessage.setTitle(shareParamsExternal.title);
        shareMessage.setContent(shareParamsExternal.commentText);
        shareMessage.setOriginalContent(shareParamsExternal.commentText);
        shareMessage.setContentUrl(shareParamsExternal.sharingUrl);
        shareMessage.setOriginContentUrl(shareParamsExternal.sharingUrl);
        shareMessage.setUseNewStrategy(z11);
        shareMessage.setDescription(shareParamsExternal.description);
        shareMessage.setGenShort(shareParamsExternal.genShort);
        shareMessage.setBizType(shareParamsExternal.bizType);
        shareMessage.setMaterial(shareParamsExternal.material);
        shareMessage.setSpreadType(shareParamsExternal.spreadType);
        shareMessage.setSellerId(shareParamsExternal.sellerId);
        shareMessage.setPlatform(shareParamsExternal.platform);
        shareMessage.setImageContentList(shareParamsExternal.imageContentList);
        shareMessage.setInviteCode(shareParamsExternal.invitationCode);
        List<String> list = shareParamsExternal.shareImageList;
        if (list == null || list.isEmpty() || TextUtils.isEmpty(list.get(0))) {
            LinkContent linkContent = new LinkContent();
            linkContent.setLinkUrl(shareParamsExternal.sharingUrl);
            shareMessage.setMediaContent(linkContent);
            return shareMessage;
        }
        ShareMessage shareMessageCopy = shareMessage.copy();
        LinkContent linkContent2 = new LinkContent();
        linkContent2.setLinkUrl(shareParamsExternal.sharingUrl);
        linkContent2.setThumbUrl(list.get(0));
        shareMessageCopy.setMediaContent(linkContent2);
        shareMessage.appendExtraInfo(UnitInfoFactory.PACKAGEID_VIBER, shareMessageCopy);
        shareMessage.appendExtraInfo(UnitInfoFactory.PACKAGEID_RU_OK, shareMessageCopy);
        shareMessage.appendExtraInfo(UnitInfoFactory.PACKAGEID_QR_CODE, shareMessageCopy);
        shareMessage.appendExtraInfo(UnitInfoFactory.PACKAGEID_KAKAOTALK, shareMessageCopy);
        ImageContent imageContent = new ImageContent();
        imageContent.setUrlPathList(list);
        shareMessage.setMediaContent(imageContent);
        shareMessage.setShareImageList(list);
        shareMessage.setContent(shareParamsExternal.commentText);
        return shareMessage;
    }
}
