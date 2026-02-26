package com.aliexpress.module.share.service;

import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfo;
import java.util.HashMap;

/* loaded from: classes4.dex */
public abstract class BaseShareStatisticProvider implements IShareStatisticProvider {
    @Override // com.aliexpress.module.share.service.IShareStatisticProvider
    public String getPage() {
        return null;
    }

    @Override // com.aliexpress.module.share.service.IShareStatisticProvider
    public String getSPM_B() {
        return null;
    }

    public HashMap<String, String> getTrackMap(IShareUnit iShareUnit, ShareMessage shareMessage) {
        HashMap<String, String> map = new HashMap<>();
        if (iShareUnit != null && iShareUnit.getUnitInfo() != null) {
            UnitInfo unitInfo = iShareUnit.getUnitInfo();
            map.put("snsId", unitInfo.getPkgId());
            map.put("snsName", ShareConstants.getSnsNameByPkgId(unitInfo.getPkgId()));
            if (iShareUnit.getUnitInfo().isFromMorePage()) {
                map.put("from", "more_pannel");
            }
        }
        map.put(ShareConstants.SHARE_BIZTYPE, shareMessage.getBizType());
        map.put("material", shareMessage.getMaterial());
        map.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
        try {
            map.put(InsAccessToken.USER_ID, C7039f.f22165a.m26850i().accountId);
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        }
        map.put("templateId", shareMessage.getTemplateId());
        return map;
    }

    @Override // com.aliexpress.module.share.service.IShareStatisticProvider
    public boolean needTrack() {
        return false;
    }
}
