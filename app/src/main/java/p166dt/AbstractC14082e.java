package p166dt;

import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import at.AbstractC3088c;
import com.adjust.sdk.Constants;
import com.aliexpress.module.share.service.ShareLog;
import com.aliexpress.module.share.service.pojo.message.ImageContent;
import com.aliexpress.module.share.service.pojo.message.LinkContent;
import com.aliexpress.module.share.service.pojo.message.MediaContent;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.UnitInfo;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;

/* renamed from: dt.e */
/* loaded from: classes4.dex */
public abstract class AbstractC14082e {
    /* renamed from: a */
    public static String m49761a(String str, ShareMessage shareMessage) {
        StringBuilder sb2 = new StringBuilder();
        if (shareMessage.getTitle() != null) {
            sb2.append(shareMessage.getTitle());
        }
        if (shareMessage.getContent() != null) {
            if (TextUtils.isEmpty(sb2.toString().trim()) || (!shareMessage.getContent().contains(sb2.toString().trim()) && !sb2.toString().contains(shareMessage.getContent()))) {
                sb2.append("\n");
                sb2.append(shareMessage.getContent());
            }
        } else if (shareMessage.getOriginalContent() != null && (TextUtils.isEmpty(sb2.toString().trim()) || !shareMessage.getOriginalContent().contains(sb2.toString().trim()))) {
            sb2.append("\n");
            sb2.append(shareMessage.getOriginalContent());
        }
        if (sb2.toString().trim().isEmpty()) {
            sb2.append(AbstractC8160a.m30717b().getResources().getString(AbstractC3088c.f11263a));
        }
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(shareMessage.getContentUrl())) {
                if (!TextUtils.isEmpty(shareMessage.getShortUrl()) && m49764d(shareMessage.getShortUrl(), sb2)) {
                    sb2.append("\n");
                    sb2.append(shareMessage.getShortUrl());
                }
            } else if (m49764d(shareMessage.getContentUrl(), sb2)) {
                sb2.append("\n");
                sb2.append(shareMessage.getContentUrl());
            }
        } else if (m49764d(str, sb2)) {
            sb2.append("\n");
            sb2.append(str);
        }
        return sb2.toString().trim();
    }

    /* renamed from: b */
    public static String m49762b(ShareMessage shareMessage, UnitInfo unitInfo) {
        String originContentUrl = shareMessage.getOriginContentUrl();
        if (TextUtils.isEmpty(originContentUrl)) {
            originContentUrl = WVUtils.URL_DATA_CHAR;
        }
        Uri.Builder builderBuildUpon = Uri.parse(originContentUrl).buildUpon();
        builderBuildUpon.appendQueryParameter("srcSns", unitInfo.getChannelName());
        AbstractC8190i.m30863a(ShareLog.TAG, "srcSns getChannelName = " + unitInfo.getChannelName() + "， " + unitInfo.getDisplayName(), new Object[0]);
        if (!TextUtils.isEmpty(shareMessage.getInviteCode())) {
            builderBuildUpon.appendQueryParameter("invitationCode", shareMessage.getInviteCode());
        }
        if (!TextUtils.isEmpty(shareMessage.getBizType())) {
            builderBuildUpon.appendQueryParameter("businessType", shareMessage.getBizType());
        }
        if (AbstractC8194m.m30886g(shareMessage.getSpreadType())) {
            builderBuildUpon.appendQueryParameter("spreadType", shareMessage.getSpreadType());
        }
        String string = builderBuildUpon.toString();
        try {
            return URLEncoder.encode(string, Constants.ENCODING);
        } catch (UnsupportedEncodingException unused) {
            return string;
        }
    }

    /* renamed from: c */
    public static void m49763c(AbstractC14079b abstractC14079b, String str, ShareMessage shareMessage, MediaContent mediaContent, String str2, String str3) {
        shareMessage.setShortUrl(str);
        String originalContent = shareMessage.getOriginalContent();
        if (!TextUtils.isEmpty(shareMessage.hashTag) && UnitInfoFactory.PACKAGEID_TWITTER.equals(abstractC14079b.getUnitInfo().getPkgId())) {
            shareMessage.setTitle(shareMessage.hashTag + " " + shareMessage.getTitle());
        }
        if (AbstractC8194m.m30883d(originalContent)) {
            shareMessage.setOriginalContent(shareMessage.getContent());
        }
        shareMessage.setContent(m49761a(str, shareMessage));
        if (mediaContent instanceof ImageContent) {
            ImageContent imageContent = (ImageContent) shareMessage.getMediaContent();
            ArrayList arrayList = new ArrayList();
            arrayList.add(str2);
            imageContent.setFilePathList(arrayList);
        } else if (mediaContent instanceof LinkContent) {
            LinkContent linkContent = (LinkContent) shareMessage.getMediaContent();
            linkContent.setThumbUrl(str3);
            linkContent.setLinkUrl(str);
        }
        AbstractC8190i.m30863a(ShareLog.TAG, "share content = " + shareMessage.getContent(), new Object[0]);
        AbstractC8190i.m30863a(ShareLog.TAG, "share content url = " + str, new Object[0]);
        shareMessage.setContentUrl(str);
    }

    /* renamed from: d */
    public static boolean m49764d(String str, StringBuilder sb2) {
        return TextUtils.isEmpty(sb2.toString().trim()) || !sb2.toString().trim().contains(str);
    }
}
