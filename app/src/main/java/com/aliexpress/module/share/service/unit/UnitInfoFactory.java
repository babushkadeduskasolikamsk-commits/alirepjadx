package com.aliexpress.module.share.service.unit;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.aliexpress.service.app.AbstractC8160a;
import p563rq.AbstractC20861f;
import z50.AbstractC23336a;
import z50.AbstractC23337b;

/* loaded from: classes4.dex */
public class UnitInfoFactory {
    public static final String COPY_AECode = "com.aliexpress.module.share.service.copy_ae_code";
    public static final String COPY_TO_CLICKBOARD = "com.aliexpress.module.share.service.copy_to_clickboard";
    public static final String PACKAGEID_GMAIL = "com.google.android.gm";
    public static final String PACKAGEID_INSTAGRAM = "com.instagram.android";
    public static final String PACKAGEID_KAKAOTALK = "com.kakao.talk";
    public static final String PACKAGEID_MESSENGER = "com.facebook.orca";
    public static final String PACKAGEID_MORE = "com.aliexpress.module.share.service.more";
    public static final String PACKAGEID_PINTEREST = "com.pinterest";
    public static final String PACKAGEID_PINTEREST_UNIFY = "com.aliexpress.module.share.service.pinterest_unify";
    public static final String PACKAGEID_PINTEREST_WEB = "com.aliexpress.module.share.service.pinterest_web";
    public static final String PACKAGEID_PRE_ALIEXPRESS = "com.aliexpress";
    public static final String PACKAGEID_QR_CODE = "com.aliexpress.module.share.service.qr_code";
    public static final String PACKAGEID_RU_OK = "ru.ok.android";
    public static final String PACKAGEID_SNAPCHAT = "com.snapchat.android";
    public static final String PACKAGEID_TELEGRAM = "org.telegram.messenger";
    public static final String PACKAGEID_TWITTER = "com.twitter.android";
    public static final String PACKAGEID_TWITTER_UNIFY = "com.aliexpress.module.share.service.twitter_unify";
    public static final String PACKAGEID_TWITTER_WEB = "com.aliexpress.module.share.service.twitter_web";
    public static final String PACKAGEID_VIBER = "com.viber.voip";
    public static final String PACKAGEID_VK = "com.vkontakte.android";
    public static final String PACKAGEID_VK_UNIFY = "com.aliexpress.module.share.service.vk_unify";
    public static final String PACKAGEID_VK_WEB = "com.aliexpress.module.share.service.vk_web";
    public static final String PACKAGEID_WHATSAPP = "com.whatsapp";

    public static UnitInfo buildAECodeUnitInfo() {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(COPY_AECode);
        unitInfo.setDisplayName(AbstractC8160a.m30717b().getString(AbstractC23337b.f69484l));
        unitInfo.setIconDrawable(ContextCompat.m6903g(AbstractC8160a.m30717b(), AbstractC23336a.f69463g));
        unitInfo.setCheckInstalled(false);
        return unitInfo;
    }

    public static UnitInfo buildClickBoardUnitInfo(Context context) {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(COPY_TO_CLICKBOARD);
        unitInfo.setDisplayName(context.getString(AbstractC23337b.f69473a));
        unitInfo.setIconDrawable(ContextCompat.m6903g(context, AbstractC23336a.f69468l));
        unitInfo.setCheckInstalled(false);
        return unitInfo;
    }

    public static UnitInfo buildGmailShareUnitInfo() {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(PACKAGEID_GMAIL);
        unitInfo.setCheckInstalled(true);
        unitInfo.setIconDrawable(AbstractC8160a.m30717b().getResources().getDrawable(AbstractC23336a.f69457a));
        unitInfo.setDisplayName(AbstractC8160a.m30717b().getResources().getString(AbstractC23337b.f69474b));
        return unitInfo;
    }

    public static UnitInfo buildInstagramDirectShareUnitInfo() {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(PACKAGEID_INSTAGRAM);
        unitInfo.setClassName("com.instagram.share.handleractivity.ShareHandlerActivity");
        unitInfo.setCheckInstalled(true);
        unitInfo.setIconDrawable(AbstractC8160a.m30717b().getResources().getDrawable(AbstractC23336a.f69465i));
        unitInfo.setDisplayName(AbstractC8160a.m30717b().getResources().getString(AbstractC23337b.f69475c));
        return unitInfo;
    }

    public static UnitInfo buildKakaotalkShareUnitInfo() {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(PACKAGEID_KAKAOTALK);
        unitInfo.setCheckInstalled(true);
        unitInfo.setIconDrawable(AbstractC8160a.m30717b().getResources().getDrawable(AbstractC23336a.f69466j));
        unitInfo.setDisplayName(AbstractC8160a.m30717b().getResources().getString(AbstractC23337b.f69476d));
        return unitInfo;
    }

    public static UnitInfo buildMessengerShareUnitInfo() {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(PACKAGEID_MESSENGER);
        unitInfo.setDisplayName(AbstractC8160a.m30717b().getResources().getString(AbstractC23337b.f69477e));
        unitInfo.setIconDrawable(AbstractC8160a.m30717b().getResources().getDrawable(AbstractC23336a.f69467k));
        unitInfo.setCheckInstalled(true);
        return unitInfo;
    }

    public static UnitInfo buildMoreShareUnitInfo(Context context) {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(PACKAGEID_MORE);
        unitInfo.setDisplayName(context.getString(AbstractC20861f.f61771i));
        unitInfo.setIconDrawable(ContextCompat.m6903g(context, AbstractC23336a.f69458b));
        unitInfo.setCheckInstalled(false);
        return unitInfo;
    }

    public static UnitInfo buildOkShareUnitInfo() {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(PACKAGEID_RU_OK);
        unitInfo.setCheckInstalled(true);
        unitInfo.setIconDrawable(AbstractC8160a.m30717b().getResources().getDrawable(AbstractC23336a.f69459c));
        unitInfo.setDisplayName("OK");
        return unitInfo;
    }

    public static UnitInfo buildPinterestShareUnitInfo() {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(PACKAGEID_PINTEREST);
        unitInfo.setDisplayName(AbstractC8160a.m30717b().getResources().getString(AbstractC23337b.f69478f));
        unitInfo.setIconDrawable(null);
        unitInfo.setCheckInstalled(false);
        return unitInfo;
    }

    public static UnitInfo buildPinterestUnifyShareUnitInfo() {
        UnitInfo unitInfoBuildPinterestShareUnitInfo = buildPinterestShareUnitInfo();
        unitInfoBuildPinterestShareUnitInfo.setPkgId(PACKAGEID_PINTEREST_UNIFY);
        return unitInfoBuildPinterestShareUnitInfo;
    }

    public static UnitInfo buildPinterestWebShareUnitInfo() {
        UnitInfo unitInfoBuildPinterestShareUnitInfo = buildPinterestShareUnitInfo();
        unitInfoBuildPinterestShareUnitInfo.setPkgId(PACKAGEID_PINTEREST_WEB);
        return unitInfoBuildPinterestShareUnitInfo;
    }

    public static UnitInfo buildQRImageShareUnitInfo(Context context) {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(PACKAGEID_QR_CODE);
        unitInfo.setDisplayName(context.getString(AbstractC23337b.f69479g));
        unitInfo.setIconDrawable(ContextCompat.m6903g(context, AbstractC23336a.f69472p));
        unitInfo.setCheckInstalled(false);
        return unitInfo;
    }

    public static UnitInfo buildTelegramShareUnitInfo() {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(PACKAGEID_TELEGRAM);
        unitInfo.setCheckInstalled(true);
        unitInfo.setIconDrawable(AbstractC8160a.m30717b().getResources().getDrawable(AbstractC23336a.f69469m));
        unitInfo.setDisplayName("Telegram");
        return unitInfo;
    }

    public static UnitInfo buildTwitterShareUnitInfo() {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(PACKAGEID_TWITTER);
        unitInfo.setDisplayName(AbstractC8160a.m30717b().getResources().getString(AbstractC23337b.f69480h));
        unitInfo.setIconDrawable(AbstractC8160a.m30717b().getResources().getDrawable(AbstractC23336a.f69470n));
        unitInfo.setCheckInstalled(false);
        return unitInfo;
    }

    public static UnitInfo buildTwitterUnifyShareUnitInfo() {
        UnitInfo unitInfoBuildTwitterShareUnitInfo = buildTwitterShareUnitInfo();
        unitInfoBuildTwitterShareUnitInfo.setPkgId(PACKAGEID_TWITTER_UNIFY);
        return unitInfoBuildTwitterShareUnitInfo;
    }

    public static UnitInfo buildTwitterWebShareUnitInfo() {
        UnitInfo unitInfoBuildTwitterShareUnitInfo = buildTwitterShareUnitInfo();
        unitInfoBuildTwitterShareUnitInfo.setPkgId(PACKAGEID_TWITTER_WEB);
        return unitInfoBuildTwitterShareUnitInfo;
    }

    public static UnitInfo buildViberShareUnitInfo() {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(PACKAGEID_VIBER);
        unitInfo.setDisplayName(AbstractC8160a.m30717b().getResources().getString(AbstractC23337b.f69482j));
        unitInfo.setIconDrawable(AbstractC8160a.m30717b().getResources().getDrawable(AbstractC23336a.f69460d));
        unitInfo.setCheckInstalled(true);
        return unitInfo;
    }

    public static UnitInfo buildVkShareUnitInfo() {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId("com.vkontakte.android");
        unitInfo.setDisplayName(AbstractC8160a.m30717b().getResources().getString(AbstractC23337b.f69481i));
        unitInfo.setIconDrawable(AbstractC8160a.m30717b().getResources().getDrawable(AbstractC23336a.f69461e));
        unitInfo.setCheckInstalled(false);
        return unitInfo;
    }

    public static UnitInfo buildVkUnifyShareUnitInfo() {
        UnitInfo unitInfoBuildVkShareUnitInfo = buildVkShareUnitInfo();
        unitInfoBuildVkShareUnitInfo.setPkgId(PACKAGEID_VK_UNIFY);
        return unitInfoBuildVkShareUnitInfo;
    }

    public static UnitInfo buildVkWebShareUnitInfo() {
        UnitInfo unitInfoBuildVkShareUnitInfo = buildVkShareUnitInfo();
        unitInfoBuildVkShareUnitInfo.setPkgId(PACKAGEID_VK_WEB);
        return unitInfoBuildVkShareUnitInfo;
    }

    public static UnitInfo buildWhatsAppShareUnitInfo() {
        UnitInfo unitInfo = new UnitInfo();
        unitInfo.setPkgId(PACKAGEID_WHATSAPP);
        unitInfo.setCheckInstalled(true);
        unitInfo.setIconDrawable(AbstractC8160a.m30717b().getResources().getDrawable(AbstractC23336a.f69462f));
        unitInfo.setDisplayName(AbstractC8160a.m30717b().getResources().getString(AbstractC23337b.f69483k));
        return unitInfo;
    }

    public static boolean isInstagram(String str) {
        return PACKAGEID_INSTAGRAM.equals(str);
    }

    public static boolean isKakaoTalk(String str) {
        return PACKAGEID_KAKAOTALK.equals(str);
    }

    public static boolean isMessenger(String str) {
        return PACKAGEID_MESSENGER.equals(str);
    }

    public static boolean isMore(String str) {
        return PACKAGEID_MORE.equals(str);
    }

    public static boolean isVK(UnitInfo unitInfo) {
        if (unitInfo == null || TextUtils.isEmpty(unitInfo.getPkgId())) {
            return false;
        }
        return "com.vkontakte.android".equals(unitInfo.getPkgId()) || PACKAGEID_VK_WEB.equals(unitInfo.getPkgId()) || PACKAGEID_VK_UNIFY.equals(unitInfo.getPkgId());
    }
}
