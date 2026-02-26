package com.p129ut.mini;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.analytics.core.model.LogConstant;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.model.UTMCLogFields;
import com.p129ut.mini.UTConstants;
import com.p129ut.mini.exposure.ExposureUtils;
import com.p129ut.mini.exposure.TrackerFrameLayout;
import com.p129ut.mini.module.UTOperationStack;
import com.p129ut.mini.module.plugin.IUTPluginForEachDelegate;
import com.p129ut.mini.module.plugin.UTPlugin;
import com.p129ut.mini.module.plugin.UTPluginMgr;
import com.p129ut.mini.module.trackerlistener.UTTrackerListenerMgr;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.android.agoo.message.MessageService;
import p315j$.util.concurrent.ConcurrentHashMap;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17472v;
import p773y8.C23153a;
import p808z8.C23366q;
import p808z8.C23367r;

/* loaded from: classes.dex */
public class UTTracker {
    public static final int PAGE_STATUS_CODE_302 = 1;
    private static final String TAG = "UTTracker";
    private static List<String> s_logfield_cache;
    private static Pattern s_p = Pattern.compile("(\\|\\||[\t\r\n]|\u0001|\u0000)+");
    private String mTrackerId = null;
    private Map<String, String> mArgsMap = new ConcurrentHashMap();
    private String mAppkey = null;

    static {
        s_logfield_cache = null;
        s_logfield_cache = new ArrayList(34);
        for (LogField logField : LogField.values()) {
            s_logfield_cache.add(String.valueOf(logField).toLowerCase());
        }
    }

    private static void dropAllIllegalKey(Map<String, String> map) {
        if (map != null) {
            LogField logField = LogField.IMEI;
            if (map.containsKey(logField.toString())) {
                map.remove(logField.toString());
            }
            LogField logField2 = LogField.IMSI;
            if (map.containsKey(logField2.toString())) {
                map.remove(logField2.toString());
            }
            LogField logField3 = LogField.CARRIER;
            if (map.containsKey(logField3.toString())) {
                map.remove(logField3.toString());
            }
            LogField logField4 = LogField.ACCESS;
            if (map.containsKey(logField4.toString())) {
                map.remove(logField4.toString());
            }
            LogField logField5 = LogField.ACCESS_SUBTYPE;
            if (map.containsKey(logField5.toString())) {
                map.remove(logField5.toString());
            }
            LogField logField6 = LogField.CHANNEL;
            if (map.containsKey(logField6.toString())) {
                map.remove(logField6.toString());
            }
            LogField logField7 = LogField.LL_USERNICK;
            if (map.containsKey(logField7.toString())) {
                map.remove(logField7.toString());
            }
            LogField logField8 = LogField.USERNICK;
            if (map.containsKey(logField8.toString())) {
                map.remove(logField8.toString());
            }
            LogField logField9 = LogField.LL_USERID;
            if (map.containsKey(logField9.toString())) {
                map.remove(logField9.toString());
            }
            LogField logField10 = LogField.USERID;
            if (map.containsKey(logField10.toString())) {
                map.remove(logField10.toString());
            }
            LogField logField11 = LogField.SDKVERSION;
            if (map.containsKey(logField11.toString())) {
                map.remove(logField11.toString());
            }
            LogField logField12 = LogField.START_SESSION_TIMESTAMP;
            if (map.containsKey(logField12.toString())) {
                map.remove(logField12.toString());
            }
            LogField logField13 = LogField.UTDID;
            if (map.containsKey(logField13.toString())) {
                map.remove(logField13.toString());
            }
            LogField logField14 = LogField.SDKTYPE;
            if (map.containsKey(logField14.toString())) {
                map.remove(logField14.toString());
            }
            LogField logField15 = LogField.RESERVE2;
            if (map.containsKey(logField15.toString())) {
                map.remove(logField15.toString());
            }
            LogField logField16 = LogField.RESERVE3;
            if (map.containsKey(logField16.toString())) {
                map.remove(logField16.toString());
            }
            LogField logField17 = LogField.RESERVE4;
            if (map.containsKey(logField17.toString())) {
                map.remove(logField17.toString());
            }
            LogField logField18 = LogField.RESERVE5;
            if (map.containsKey(logField18.toString())) {
                map.remove(logField18.toString());
            }
            LogField logField19 = LogField.RESERVES;
            if (map.containsKey(logField19.toString())) {
                map.remove(logField19.toString());
            }
        }
    }

    private void fillReserve1Fields(Map<String, String> map) {
        map.put(LogField.SDKTYPE.toString(), "mini");
        if (TextUtils.isEmpty(this.mAppkey)) {
            map.put(LogField.APPKEY.toString(), C23153a.m73312c().m73313a());
        } else {
            map.put(LogField.APPKEY.toString(), this.mAppkey);
        }
    }

    private static void fillReservesFields(Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map.containsKey("_track_id")) {
            String str = map.get("_track_id");
            map.remove("_track_id");
            if (!AbstractC17472v.m57098f(str)) {
                map2.put("_tkid", str);
            }
        }
        if (map2.size() > 0) {
            map.put(LogField.RESERVES.toString(), AbstractC17472v.m57093a(map2));
        }
        LogField logField = LogField.PAGE;
        if (map.containsKey(logField.toString())) {
            return;
        }
        map.put(logField.toString(), "UT");
    }

    private static void translateFieldsName(Map<String, String> map) {
        if (map != null) {
            if (map.containsKey("_field_os")) {
                String str = map.get("_field_os");
                map.remove("_field_os");
                map.put(LogField.OS.toString(), str);
            }
            if (map.containsKey("_field_os_version")) {
                String str2 = map.get("_field_os_version");
                map.remove("_field_os_version");
                map.put(LogField.OSVERSION.toString(), str2);
            }
        }
    }

    public void addTPKCache(String str, String str2) {
        C23366q.m73978e().m73981c(str, str2);
    }

    public void addTPKItem(C23367r c23367r) {
        C23366q.m73978e().m73982d(c23367r);
    }

    public void commitExposureData() {
        TrackerFrameLayout.commitExposureData();
    }

    public synchronized String getGlobalProperty(String str) {
        if (str == null) {
            return null;
        }
        return this.mArgsMap.get(str);
    }

    public Map<String, String> getPageAllProperties(Activity activity) {
        return UTPageHitHelper.getInstance().getPageAllProperties(activity);
    }

    public Map<String, String> getPageProperties(Object obj) {
        return UTPageHitHelper.getInstance().getPageProperties(obj);
    }

    public String getPageScmPre(Activity activity) {
        return UTPageHitHelper.getInstance().getPageScmPre(activity);
    }

    public String getPageSpmPre(Activity activity) {
        return UTPageHitHelper.getInstance().getPageSpmPre(activity);
    }

    public String getPageSpmUrl(Activity activity) {
        return UTPageHitHelper.getInstance().getPageSpmUrl(activity);
    }

    public void pageAppear(Object obj) {
        pageAppear(obj, null, false);
    }

    public void pageAppearDonotSkip(Object obj) {
        pageAppear(obj, null, true);
    }

    public void pageDisAppear(Object obj) {
        UTPageHitHelper.getInstance().pageDisAppear(obj, this);
    }

    public void refreshExposureData() {
        TrackerFrameLayout.refreshExposureData();
    }

    public void refreshExposureDataByViewId(String str, String str2) {
        TrackerFrameLayout.refreshExposureDataByViewId(str, str2);
    }

    public synchronized void removeGlobalProperty(String str) {
        if (str != null) {
            if (this.mArgsMap.containsKey(str)) {
                this.mArgsMap.remove(str);
            }
        }
    }

    public void send(Map<String, String> map) {
        final Map<String, String> map2;
        final Map<String, String> map3;
        String str;
        if (!UTAnalytics.getInstance().isInit()) {
            AbstractC17461k.m57052i(TAG, "send", "Please initialize UT-Analytics first");
            return;
        }
        UTTrackerListenerMgr.getInstance().send(this, map);
        if (map != null) {
            try {
                final int iIntValue = Integer.valueOf(map.get(LogField.EVENTID.toString())).intValue();
                if (map.containsKey(UTConstants.PrivateLogFields.FLAG_BUILD_MAP_BY_UT)) {
                    map.remove(UTConstants.PrivateLogFields.FLAG_BUILD_MAP_BY_UT);
                    map2 = map;
                } else {
                    map2 = new HashMap();
                }
                map2.putAll(this.mArgsMap);
                if (map2 != map) {
                    map2.putAll(map);
                }
                if (!AbstractC17472v.m57098f(this.mTrackerId)) {
                    map2.put("_track_id", this.mTrackerId);
                }
                if (C23153a.m73312c().m73318g()) {
                    map2.put(UTMCLogFields.ALIYUN_PLATFORM_FLAG.toString(), "yes");
                }
                String strM73316e = C23153a.m73312c().m73316e();
                if (!AbstractC17472v.m57098f(strM73316e)) {
                    map2.put(LogConstant.UTPVID_T, strM73316e);
                }
                if (map.containsKey(UTConstants.PrivateLogFields.FLAG_USE_ALL_MAP_FIELDS)) {
                    map2.remove(UTConstants.PrivateLogFields.FLAG_USE_ALL_MAP_FIELDS);
                } else {
                    dropAllIllegalKey(map2);
                }
                translateFieldsName(map2);
                fillReserve1Fields(map2);
                fillReservesFields(map2);
                if (iIntValue == 2101 || iIntValue == 2102) {
                    UTOperationStack.getInstance().addAction("ctrlClicked:" + map.get(LogField.ARG1.toString()));
                    map2.put("_priority", MessageService.MSG_ACCS_READY_REPORT);
                }
                if (UTPluginMgr.getInstance().isOpen()) {
                    final String str2 = map.get(LogField.PAGE.toString());
                    final String str3 = map.get(LogField.ARG1.toString());
                    final String str4 = map.get(LogField.ARG2.toString());
                    final String str5 = map.get(LogField.ARG3.toString());
                    map3 = map;
                    UTPluginMgr.getInstance().forEachPlugin(new IUTPluginForEachDelegate() { // from class: com.ut.mini.UTTracker.1
                        @Override // com.p129ut.mini.module.plugin.IUTPluginForEachDelegate
                        public void onPluginForEach(UTPlugin uTPlugin) {
                            Map<String, String> mapOnEventDispatch;
                            if (!UTPlugin.isEventIDInRange(uTPlugin.getAttentionEventIds(), iIntValue) || (mapOnEventDispatch = uTPlugin.onEventDispatch(str2, iIntValue, str3, str4, str5, map3)) == null || mapOnEventDispatch.size() <= 0) {
                                return;
                            }
                            String str6 = "";
                            for (String str7 : mapOnEventDispatch.keySet()) {
                                if (UTTracker.s_logfield_cache.contains(String.valueOf(str7).toLowerCase())) {
                                    mapOnEventDispatch.remove(str7);
                                }
                                if ("utparam-cnt".equals(str7)) {
                                    str6 = mapOnEventDispatch.get(str7);
                                }
                            }
                            if (!TextUtils.isEmpty(str6)) {
                                mapOnEventDispatch.put("utparam-cnt", UTPageHitHelper.getInstance().refreshUtParam(str6, (String) map2.get("utparam-cnt")));
                            }
                            map2.putAll(mapOnEventDispatch);
                        }
                    });
                } else {
                    map3 = map;
                }
                if (iIntValue == 2001) {
                    UTPageHitHelper.encodeUtParam(map2);
                }
                UTPvidHelper.processOtherPvid(iIntValue, map2);
                if (iIntValue == 2201) {
                    try {
                        str = map3.get(LogField.PAGE.toString());
                    } catch (Exception unused) {
                        str = "";
                    }
                    if (RepeatExposurePageMgr.getInstance().isRepeatExposurePage(str)) {
                        RepeatExposureQueueMgr.getInstance().putExposureEvent(map2);
                        return;
                    }
                }
                UTAnalytics.getInstance().transferLog(map2);
            } catch (Exception unused2) {
            }
        }
    }

    public void setAppKey(String str) {
        this.mAppkey = str;
    }

    public void setCommitImmediatelyExposureBlock(String str) {
        TrackerFrameLayout.setCommitImmediatelyExposureBlock(str);
    }

    public void setExposureSpmAB(View view, String str, String str2) {
        ExposureUtils.setExposureSpmAB(view, str, str2);
    }

    public void setExposureSpmCD(View view, String str, String str2) {
        ExposureUtils.setExposureSpmCD(view, str, str2);
    }

    public void setExposureTag(View view, String str, String str2, Map<String, String> map) {
        ExposureUtils.setExposure(view, str, str2, map);
    }

    public synchronized void setGlobalProperty(String str, String str2) {
        try {
            if (AbstractC17472v.m57098f(str) || str2 == null) {
                AbstractC17461k.m57052i("setGlobalProperty", "key is null or key is empty or value is null,please check it!");
            } else {
                this.mArgsMap.put(str, str2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setH5Url(String str) {
        if (str != null) {
            UTVariables.getInstance().setH5Url(str);
        }
    }

    public void setPageStatusCode(Object obj, int i11) {
        UTPageHitHelper.getInstance().setPageStatusCode(obj, i11);
    }

    public void setTrackId(String str) {
        this.mTrackerId = str;
    }

    public void skipNextPageBack() {
        UTPageHitHelper.getInstance().skipNextPageBack();
    }

    public void skipPage(Object obj) {
        UTPageHitHelper.getInstance().skipPage(obj);
    }

    public void skipPageBack(Activity activity) {
        UTPageHitHelper.getInstance().skipBack(activity);
    }

    @Deprecated
    public void skipPageBackForever(Activity activity, boolean z11) {
        UTPageHitHelper.getInstance().skipBackForever(activity, z11);
    }

    public void updateNextPageProperties(Map<String, String> map) {
        UTTrackerListenerMgr.getInstance().updateNextPageProperties(this, map);
        UTPageHitHelper.getInstance().updateNextPageProperties(map);
    }

    public void updateNextPageUtparam(String str) {
        UTTrackerListenerMgr.getInstance().updateNextPageUtparam(str);
        UTPageHitHelper.getInstance().updateNextPageUtparam(str);
    }

    public void updateNextPageUtparamCnt(String str) {
        UTPageHitHelper.getInstance().updateNextPageUtparamCnt(str);
    }

    public void updatePageName(Object obj, String str) {
        UTTrackerListenerMgr.getInstance().updatePageName(this, obj, str);
        UTPageHitHelper.getInstance().updatePageName(obj, str);
    }

    public void updatePageProperties(Object obj, Map<String, String> map) {
        UTTrackerListenerMgr.getInstance().updatePageProperties(this, obj, map);
        UTPageHitHelper.getInstance().updatePageProperties(obj, map);
    }

    public void updatePageStatus(Object obj, UTPageStatus uTPageStatus) {
        UTPageHitHelper.getInstance().updatePageStatus(obj, uTPageStatus);
    }

    public void updatePageUrl(Object obj, Uri uri) {
        UTPageHitHelper.getInstance().updatePageUrl(obj, uri);
    }

    public void updatePageUtparam(Object obj, String str) {
        UTTrackerListenerMgr.getInstance().updatePageUtparam(obj, str);
        UTPageHitHelper.getInstance().updatePageUtparam(obj, str);
    }

    public void pageAppear(Object obj, String str) {
        pageAppear(obj, str, false);
    }

    public void pageAppearDonotSkip(Object obj, String str) {
        pageAppear(obj, str, true);
    }

    public void refreshExposureData(String str) {
        TrackerFrameLayout.refreshExposureData(str);
    }

    public void pageAppear(Object obj, String str, boolean z11) {
        UTPageHitHelper.getInstance().pageAppear(obj, str, z11);
    }
}
