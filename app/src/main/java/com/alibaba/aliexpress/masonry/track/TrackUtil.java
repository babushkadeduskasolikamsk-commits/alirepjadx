package com.alibaba.aliexpress.masonry.track;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingQueue;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTHitBuilders;
import com.p129ut.mini.UTPageHitHelper;
import com.p129ut.mini.UTTracker;
import com.p129ut.mini.internal.UTOriginalCustomHitBuilder;
import com.taobao.orange.OConstant;
import com.taobao.statistic.EnumC12977CT;
import com.taobao.statistic.TBS;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.BlockingQueue;
import p326j9.AbstractC17463m;
import p326j9.AbstractC17472v;
import s30.C21415i;

/* loaded from: classes.dex */
public class TrackUtil {
    private static final int CLICK_EVENT_ID = 2101;
    private static final int EXPOSURE_EVENT_ID = 2201;
    private static final String LOG_TAG = "TrackUtil";
    public static final String PAGE_ID_PARAM_KEY = "pageId";
    private static final String PAGE_NAME_PARAM_KEY = "pageName";
    private static final String TAG = "TrackUtil";
    private static final String TAG_ROUTE = "Route";
    public static final String TM_URL_AFF_KEY = "TmUrl";

    @Nullable
    private static Map<String, String> affMap;
    private static InterfaceC4081a mTrackLanguageInfo;

    @Nullable
    private static Map<String, String> pushMap;
    private static volatile int sActiveActivityNum;

    @NonNull
    public static Map<String, String> sReferIdMap = new HashMap();

    @NonNull
    public static Stack<String> sPageIdStack = new Stack<>();

    @Nullable
    public static String curPage = null;

    @Nullable
    public static String shortExternalUrl = null;

    @Nullable
    public static String externalUrl = null;
    public static boolean needTrackPageLeave = true;

    @NonNull
    public static BlockingQueue<String> sPageStack = new FixedSizeBlockingQueue(18);
    private static boolean FORCEUPLOAD = false;
    private static boolean CLOSE_WDM_TRACK = false;
    public static boolean exposureDownLevel = true;

    @NonNull
    public static String advertId = "";
    private static final Object MUTEX = new Object();

    /* loaded from: classes3.dex */
    public static class UnknownUtPageException extends Exception {
        public UnknownUtPageException(String str) {
            super(str);
        }
    }

    /* renamed from: com.alibaba.aliexpress.masonry.track.TrackUtil$a */
    public interface InterfaceC4081a {
        /* renamed from: a */
        String mo17144a();
    }

    @Nullable
    private static String _calControlNameWithoutType(@Nullable String str, @Nullable String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        if (!str.startsWith("Page_")) {
            str = "Page_" + str;
        }
        return str + "_" + str2;
    }

    private static void clearPageStack() {
        if (isCloseTrack()) {
            return;
        }
        try {
            forceUpload();
            if (sPageIdStack.size() > 20) {
                while (sPageIdStack.size() > 20) {
                    sPageIdStack.remove(0);
                }
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
    }

    public static void clearUrlParams() {
        shortExternalUrl = null;
        externalUrl = null;
    }

    public static void commitClickEvent(@Nullable String str, @Nullable String str2, @Nullable Map<String, String> map) {
        commitClickEvent(str, str2, null, map);
    }

    public static void commitEvent(@Nullable String str, @Nullable Properties properties) {
        synchronized (MUTEX) {
            try {
                if (!AbstractC17472v.m57098f(str)) {
                    UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str);
                    uTCustomHitBuilder.setProperties(AbstractC17463m.m57068b(properties));
                    uTCustomHitBuilder.setEventPage("Page_Extend");
                    UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
                    if (defaultTracker != null) {
                        defaultTracker.send(uTCustomHitBuilder.build());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static boolean commitExposure(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, String> map) {
        String pageNameWithPrefix;
        Map<String, String> pageIdMap;
        synchronized (MUTEX) {
            if (isCloseTrack()) {
                return false;
            }
            try {
                Map<String, String> mutableMap = toMutableMap(map);
                Properties properties = new Properties();
                if (!mutableMap.isEmpty() && (pageIdMap = getPageIdMap(mutableMap)) != null) {
                    properties.putAll(pageIdMap);
                }
                if (!TextUtils.isEmpty(str3)) {
                    mutableMap.put("pageId", normalizedPageId(str, str3));
                }
                if (properties.size() <= 0) {
                    properties.put("1", "1");
                }
                if (TextUtils.isEmpty(str)) {
                    insertPageNameToParamMap(mutableMap, curPage);
                    pageNameWithPrefix = getPageNameWithPrefix(curPage);
                } else {
                    insertPageNameToParamMap(mutableMap, str);
                    pageNameWithPrefix = getPageNameWithPrefix(str);
                }
                String str4 = pageNameWithPrefix;
                if (properties.size() > 0) {
                    if (exposureDownLevel) {
                        commitEvent(str2, properties);
                    } else {
                        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(str4, 2201, str2, "", "", mutableMap).build());
                    }
                }
                return true;
            } catch (Exception e11) {
                C21415i.m68740b().m68743e(e11);
                return false;
            }
        }
    }

    public static void commitExposureEvent(@Nullable String str, @Nullable Map<String, String> map) {
        synchronized (MUTEX) {
            if (isCloseTrack()) {
                return;
            }
            try {
                Properties properties = new Properties();
                if (map != null) {
                    properties.putAll(getPageIdMap(map));
                }
                if (properties.size() <= 0) {
                    properties.put("1", "1");
                }
                if (properties.size() > 0) {
                    if (exposureDownLevel) {
                        commitEvent(str, properties);
                    } else {
                        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(getPageNameWithPrefix(curPage), 2201, str, "", "", map).build());
                    }
                }
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
                C21415i.m68740b().m68743e(e11);
            }
        }
    }

    public static boolean commitExposureEventForResult(@Nullable String str, @Nullable String str2, @Nullable Map<String, String> map) {
        return commitExposureEventForResult(str, str2, null, map);
    }

    private static void forceUpload() {
        isCloseTrack();
    }

    public static int getActiveActivityNum() {
        return sActiveActivityNum;
    }

    @Nullable
    public static Map<String, String> getAffMap() {
        return affMap;
    }

    @NonNull
    public static String getAppLang() {
        InterfaceC4081a interfaceC4081a = mTrackLanguageInfo;
        return interfaceC4081a != null ? interfaceC4081a.mo17144a() : "";
    }

    @Nullable
    private static Map<String, String> getBackupPropertiesByReflection() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = UTPageHitHelper.getInstance().getClass().getDeclaredField("mBackupNextPageProperties");
            declaredField.setAccessible(true);
            return (Map) declaredField.get(UTPageHitHelper.getInstance());
        } catch (IllegalAccessException | NoSuchFieldException e11) {
            AbstractC8190i.m30866d("TrackUtil", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
            return null;
        }
    }

    public static boolean getCloseWdmTrack() {
        return CLOSE_WDM_TRACK;
    }

    @NonNull
    public static String getCurPageOrDefault() {
        String str = curPage;
        if (str != null) {
            return str;
        }
        C21415i.m68740b().m68743e(new UnknownUtPageException("curPage is null"));
        return "Unknown";
    }

    @Nullable
    private static String[] getKVString(@Nullable Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!AbstractC8194m.m30883d(entry.getKey())) {
                arrayList.add(entry.getKey() + "=" + AbstractC8194m.m30881b(entry.getValue()));
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.fragment.app.Fragment getLastValidFragment(@androidx.annotation.NonNull androidx.fragment.app.FragmentManager r5) {
        /*
            java.util.List r5 = r5.m9705F0()
            r0 = 0
            if (r5 == 0) goto L62
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto Le
            goto L62
        Le:
            int r1 = r5.size()
            int r1 = r1 + (-1)
        L14:
            if (r1 < 0) goto L62
            java.lang.Object r2 = r5.get(r1)
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            if (r2 == 0) goto L5f
            boolean r3 = r2.m9586g3()
            if (r3 != 0) goto L25
            goto L5f
        L25:
            boolean r3 = r2 instanceof com.alibaba.aliexpress.masonry.track.InterfaceC4085d
            if (r3 == 0) goto L47
            r3 = r2
            com.alibaba.aliexpress.masonry.track.d r3 = (com.alibaba.aliexpress.masonry.track.InterfaceC4085d) r3
            boolean r4 = r3.needTrack()
            if (r4 == 0) goto L47
            java.lang.String r3 = r3.getPage()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L47
            java.lang.Object r2 = r5.get(r1)
            boolean r3 = r2 instanceof androidx.fragment.app.Fragment
            if (r3 == 0) goto L5f
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            return r2
        L47:
            androidx.fragment.app.FragmentManager r3 = r2.m9591i2()
            java.util.List r3 = r3.m9705F0()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L56
            goto L5f
        L56:
            androidx.fragment.app.FragmentManager r5 = r2.m9591i2()
            androidx.fragment.app.Fragment r5 = getLastValidFragment(r5)
            return r5
        L5f:
            int r1 = r1 + (-1)
            goto L14
        L62:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpress.masonry.track.TrackUtil.getLastValidFragment(androidx.fragment.app.FragmentManager):androidx.fragment.app.Fragment");
    }

    @NonNull
    public static Map<String, String> getPageIdMap(@Nullable Map<String, String> map) {
        Map<String, String> mutableMap = toMutableMap(map);
        try {
            Map<String, String> map2 = affMap;
            if (map2 != null && !map2.isEmpty()) {
                mutableMap.putAll(map2);
                if (map2.get("affi_params") != null) {
                    mutableMap.put("affi_params", map2.get("affi_params").replace("|", "_"));
                }
            }
            Map<String, String> map3 = pushMap;
            if (map3 != null && !map3.isEmpty()) {
                mutableMap.putAll(pushMap);
            }
            String str = advertId;
            if (str != null && !TextUtils.isEmpty(str)) {
                mutableMap.put("adId", advertId);
            }
            String appLang = getAppLang();
            if (!TextUtils.isEmpty(appLang)) {
                mutableMap.put("_lang", appLang);
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("TrackUtil", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
        String str2 = (String) AbstractC4087f.m17173a(sPageIdStack);
        if (str2 != null) {
            mutableMap.put("pageId", normalizedPageId(curPage, str2));
            if (sReferIdMap.containsKey(str2)) {
                mutableMap.put("referPageId", sReferIdMap.get(str2));
            }
        }
        return mutableMap;
    }

    @NonNull
    private static String getPageNameWithPrefix(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("page_") || lowerCase.startsWith("page")) {
            return str;
        }
        return "Page_" + str;
    }

    @Nullable
    public static Map<String, String> getPushMap() {
        return pushMap;
    }

    public static void injectSpmUrl2Intent(@NonNull Intent intent, @Nullable InterfaceC4085d interfaceC4085d) {
        if (intent == null) {
            return;
        }
        InterfaceC4085d interfaceC4085dM17158d = C4086e.m17158d(interfaceC4085d);
        tryAppendSpmUrl2Intent(intent, interfaceC4085dM17158d);
        String spmUrlFromIntent = parseSpmUrlFromIntent(intent);
        if (!TextUtils.isEmpty(spmUrlFromIntent)) {
            spmUrlFromIntent = spmUrlFromIntent.trim();
        } else if (interfaceC4085dM17158d != null) {
            spmUrlFromIntent = interfaceC4085dM17158d.mo17156r1().m17163f().trim();
        }
        if (TextUtils.isEmpty(spmUrlFromIntent)) {
            return;
        }
        if (interfaceC4085dM17158d != null && interfaceC4085dM17158d.mo17156r1() != null) {
            if (validateSpm(spmUrlFromIntent)) {
                interfaceC4085dM17158d.mo17156r1().m17167j(spmUrlFromIntent);
            }
            String spmC = parseSpmC(intent);
            String spmD = parseSpmD(intent);
            if (spmC != null && !spmC.isEmpty()) {
                interfaceC4085dM17158d.mo17156r1().m17169m(spmC);
            }
            if (spmD != null && !spmD.isEmpty()) {
                interfaceC4085dM17158d.mo17156r1().m17172p(spmD);
            }
            spmUrlFromIntent = interfaceC4085dM17158d.mo17156r1().m17163f();
        }
        if (spmUrlFromIntent != null) {
            tryUpdateNextPageSpmUrl(spmUrlFromIntent);
            intent.putExtra("spm", spmUrlFromIntent);
        }
    }

    public static void injectSpmUrlToParams(@NonNull Uri uri, @NonNull Map<String, Object> map, @Nullable Activity activity) {
        InterfaceC4085d interfaceC4085dM17157c = C4086e.m17157c(activity);
        tryAppendSpmUrl2Params(map, interfaceC4085dM17157c);
        String spmUrlFromParams = parseSpmUrlFromParams(map);
        if (!TextUtils.isEmpty(spmUrlFromParams)) {
            spmUrlFromParams = spmUrlFromParams.trim();
        } else if (interfaceC4085dM17157c != null) {
            spmUrlFromParams = interfaceC4085dM17157c.mo17156r1().m17163f().trim();
        }
        if (TextUtils.isEmpty(spmUrlFromParams)) {
            return;
        }
        if (interfaceC4085dM17157c != null && interfaceC4085dM17157c.mo17156r1() != null) {
            if (validateSpm(spmUrlFromParams)) {
                interfaceC4085dM17157c.mo17156r1().m17167j(spmUrlFromParams);
            }
            String spmC = parseSpmC(uri, map);
            String spmD = parseSpmD(uri, map);
            if (spmC != null && !spmC.isEmpty()) {
                interfaceC4085dM17157c.mo17156r1().m17169m(spmC);
            }
            if (spmD != null && !spmD.isEmpty()) {
                interfaceC4085dM17157c.mo17156r1().m17172p(spmD);
            }
            spmUrlFromParams = interfaceC4085dM17157c.mo17156r1().m17163f();
        }
        tryUpdateNextPageSpmUrl(spmUrlFromParams);
        map.put("spm", spmUrlFromParams);
    }

    private static void insertPageNameToParamMap(@NonNull Map<String, String> map, @NonNull String str) {
        if (AbstractC8194m.m30883d(str)) {
            return;
        }
        map.put("pageName", removePagePrefixIfExists(str));
    }

    private static boolean isCloseTrack() {
        return CLOSE_WDM_TRACK;
    }

    @Nullable
    public static String normalizedPageId(@Nullable String str, @Nullable String str2) {
        if (str == null) {
            str = "";
        }
        if (TextUtils.isEmpty(str2)) {
            AbstractC8190i.m30863a("TrackUtil", "pageId is Empty\npageName is: " + str + "\ncurPage is: " + curPage, new Object[0]);
            return null;
        }
        if (str2.length() == str.length() || str2.endsWith("_")) {
            AbstractC8190i.m30863a("TrackUtil", "uuid may absent\npageName is: " + str + "\ncurPage is: " + curPage, new Object[0]);
        }
        String strRemovePagePrefixIfExists = removePagePrefixIfExists(str2);
        String strRemovePagePrefixIfExists2 = removePagePrefixIfExists(str);
        String strRemovePagePrefixIfExists3 = removePagePrefixIfExists(curPage);
        if (strRemovePagePrefixIfExists.toLowerCase().startsWith(strRemovePagePrefixIfExists2.toLowerCase())) {
            return strRemovePagePrefixIfExists;
        }
        if (!TextUtils.isEmpty(strRemovePagePrefixIfExists2)) {
            return strRemovePagePrefixIfExists2 + "_" + strRemovePagePrefixIfExists;
        }
        if (!TextUtils.isEmpty(strRemovePagePrefixIfExists3) && !strRemovePagePrefixIfExists.toLowerCase().startsWith(strRemovePagePrefixIfExists3)) {
            return strRemovePagePrefixIfExists3 + "_" + strRemovePagePrefixIfExists;
        }
        AbstractC8190i.m30863a("TrackUtil", "Unable to normalize pageId\npageName is: " + str + "\ncurPage is: " + curPage + "\npageId is: " + str2, new Object[0]);
        return str2;
    }

    public static void onActivityCreate(@NonNull InterfaceC4085d interfaceC4085d) {
        sActiveActivityNum++;
    }

    public static void onActivityDestory() {
        sActiveActivityNum--;
        if (sActiveActivityNum == 0) {
            clearPageStack();
        }
    }

    public static void onCommitEvent(@Nullable String str, @Nullable Map<String, String> map) {
        synchronized (MUTEX) {
            if (isCloseTrack()) {
                return;
            }
            try {
                Properties properties = new Properties();
                if (map != null) {
                    for (Map.Entry<String, String> entry : getPageIdMap(map).entrySet()) {
                        if (entry.getValue() != null) {
                            properties.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                if (properties.size() <= 0) {
                    properties.put("1", "1");
                }
                commitEvent(str, properties);
            } catch (Exception e11) {
                AbstractC8190i.m30866d("TrackUtil", e11, new Object[0]);
                C21415i.m68740b().m68743e(e11);
            }
        }
    }

    @Nullable
    public static Map<String, String> onFakePageEnter(@NonNull InterfaceC4083b interfaceC4083b, @Nullable Map<String, String> map) {
        try {
            String strPeek = sPageIdStack.isEmpty() ? null : sPageIdStack.peek();
            sPageStack.offer(interfaceC4083b.getPage());
            String strNormalizedPageId = normalizedPageId(interfaceC4083b.getPage(), interfaceC4083b.mo17148S0());
            if (sPageIdStack.contains(strNormalizedPageId)) {
                sReferIdMap.remove(strNormalizedPageId);
                while (!sPageIdStack.pop().equals(strNormalizedPageId)) {
                }
            }
            interfaceC4083b.mo17150w1();
            String strNormalizedPageId2 = normalizedPageId(interfaceC4083b.getPage(), interfaceC4083b.mo17148S0());
            sPageIdStack.push(strNormalizedPageId2);
            if (AbstractC8194m.m30886g(strPeek)) {
                sReferIdMap.put(strNormalizedPageId2, strPeek);
            }
            Map<String, String> pageIdMap = getPageIdMap(map);
            if (pageIdMap != null) {
                pageIdMap.put("pageId", strNormalizedPageId2);
            }
            return pageIdMap;
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
            return map;
        }
    }

    public static void onPageDestroy(@NonNull InterfaceC4083b interfaceC4083b, boolean z11) {
        if (isCloseTrack()) {
            return;
        }
        try {
            if (!interfaceC4083b.needTrack() && !z11) {
                return;
            }
            forceUpload();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
    }

    public static void onPageEnter(@Nullable InterfaceC4083b interfaceC4083b, boolean z11, @Nullable Map<String, String> map) {
        if (interfaceC4083b == null || isCloseTrack()) {
            return;
        }
        try {
            String strPeek = sPageIdStack.isEmpty() ? null : sPageIdStack.peek();
            if (!interfaceC4083b.needTrack() && !z11) {
                return;
            }
            sPageStack.offer(interfaceC4083b.getPage());
            String strNormalizedPageId = normalizedPageId(interfaceC4083b.getPage(), interfaceC4083b.mo17148S0());
            if (sPageIdStack.contains(strNormalizedPageId)) {
                sReferIdMap.remove(strNormalizedPageId);
                while (!sPageIdStack.pop().equals(strNormalizedPageId)) {
                }
            }
            interfaceC4083b.mo17150w1();
            String strNormalizedPageId2 = normalizedPageId(interfaceC4083b.getPage(), interfaceC4083b.mo17148S0());
            sPageIdStack.push(strNormalizedPageId2);
            if (AbstractC8194m.m30886g(strPeek)) {
                sReferIdMap.put(strNormalizedPageId2, strPeek);
            }
            Map<String, String> pageIdMap = getPageIdMap(map);
            if (pageIdMap != null) {
                pageIdMap.put("pageId", strNormalizedPageId2);
            }
            Map<String, String> map2 = affMap;
            if (map2 != null) {
                map2.remove(TM_URL_AFF_KEY);
            }
            UTAnalytics.getInstance().getDefaultTracker().pageAppearDonotSkip(interfaceC4083b.mo17149n1(), interfaceC4083b.getPage());
            if (pageIdMap != null && !pageIdMap.containsKey("spm-cnt") && (interfaceC4083b instanceof InterfaceC4085d)) {
                tryUpdateSpmCnt(interfaceC4083b.mo17149n1(), (InterfaceC4085d) interfaceC4083b);
            }
            if (pageIdMap != null && pageIdMap.size() > 0) {
                UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(interfaceC4083b.mo17149n1(), pageIdMap);
            }
            forceUpload();
            AbstractC8190i.m30867e("Route." + interfaceC4083b.getPage(), "onPageEnter", new Object[0]);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
    }

    public static void onPageLeave(@NonNull InterfaceC4083b interfaceC4083b, boolean z11) {
        if (isCloseTrack()) {
            return;
        }
        try {
            if (!interfaceC4083b.needTrack() && !z11) {
                return;
            }
            String page = interfaceC4083b.getPage();
            if (page != null && !page.startsWith("Page_")) {
                page = "Page_" + interfaceC4083b.getPage();
            }
            UTAnalytics.getInstance().getDefaultTracker().updatePageName(interfaceC4083b.mo17149n1(), page);
            if ((interfaceC4083b instanceof InterfaceC4085d) && ((InterfaceC4085d) interfaceC4083b).mo17156r1() != null) {
                tryUpdateNextPageSpmUrl((InterfaceC4085d) interfaceC4083b);
                tryUpdateNextPageSpmPre();
            }
            UTAnalytics.getInstance().getDefaultTracker().pageDisAppear(interfaceC4083b.mo17149n1());
            if ((interfaceC4083b instanceof InterfaceC4085d) && ((InterfaceC4085d) interfaceC4083b).mo17156r1() != null) {
                ((InterfaceC4085d) interfaceC4083b).mo17156r1().m17161b();
            }
            forceUpload();
            AbstractC8190i.m30867e("Route." + page, "onPageLeave", new Object[0]);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
    }

    public static void onPageUpdatePageProperties(@NonNull InterfaceC4083b interfaceC4083b, boolean z11, @Nullable Map<String, String> map) {
        if (isCloseTrack()) {
            return;
        }
        try {
            if ((interfaceC4083b.needTrack() || z11) && map != null && map.size() > 0) {
                UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(interfaceC4083b.mo17149n1(), map);
            }
            forceUpload();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
    }

    public static void onUserClick(@Nullable String str, @Nullable String str2, @NonNull Map<String, String> map) {
        try {
            if (isCloseTrack()) {
                return;
            }
            onUserClick(str, EnumC12977CT.Button, str2, map);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
    }

    public static void onUserItemSelected(String str, String str2, int i11, Map<String, String> map) {
        if (isCloseTrack()) {
            return;
        }
        onUserItemSelected(str, EnumC12977CT.List, str2, i11, map);
    }

    public static void onUserLogin(@NonNull String str) {
        if (isCloseTrack()) {
            return;
        }
        try {
            TBS.updateUserAccount(str);
            forceUpload();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
    }

    public static void onUserRegister(@NonNull String str) {
        if (isCloseTrack()) {
            return;
        }
        try {
            TBS.userRegister(str);
            forceUpload();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
    }

    @Nullable
    private static String parseSpmC(@NonNull Intent intent) {
        String strM17176b;
        return (intent.getData() == null || (strM17176b = AbstractC4088g.m17176b(intent.getData(), "spmC")) == null) ? intent.getStringExtra("spmC") : strM17176b;
    }

    @Nullable
    private static String parseSpmComponent(@NonNull Uri uri, @NonNull Map<String, Object> map, @NonNull String str) {
        String strM17176b = AbstractC4088g.m17176b(uri, str);
        return strM17176b != null ? strM17176b : safeToString(map.get(str));
    }

    @Nullable
    private static String parseSpmD(@NonNull Intent intent) {
        String strM17176b;
        return (intent.getData() == null || (strM17176b = AbstractC4088g.m17176b(intent.getData(), "spmD")) == null) ? intent.getStringExtra("spmD") : strM17176b;
    }

    @Nullable
    public static String parseSpmUrlFromIntent(@NonNull Intent intent) {
        String stringExtra;
        Uri uri;
        if (intent == null) {
            return null;
        }
        try {
            stringExtra = intent.getStringExtra("url");
        } catch (Exception e11) {
            AbstractC8190i.m30866d("TrackUtil", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
        if (!TextUtils.isEmpty(stringExtra) && (uri = Uri.parse(stringExtra)) != null && AbstractC4088g.m17176b(uri, "spm") != null) {
            return AbstractC4088g.m17176b(uri, "spm");
        }
        if (intent.getStringExtra("spm") != null) {
            return intent.getStringExtra("spm");
        }
        return null;
    }

    @Nullable
    private static String parseSpmUrlFromParams(@NonNull Map<String, Object> map) {
        Uri uri;
        String strM17176b;
        try {
            String strSafeToString = safeToString(map.get("url"));
            if (!TextUtils.isEmpty(strSafeToString) && (uri = Uri.parse(strSafeToString)) != null && (strM17176b = AbstractC4088g.m17176b(uri, "spm")) != null) {
                return strM17176b;
            }
            String strSafeToString2 = safeToString(map.get("spm"));
            if (strSafeToString2 != null) {
                return strSafeToString2;
            }
            return null;
        } catch (Exception e11) {
            AbstractC8190i.m30866d("TrackUtil", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
            return null;
        }
    }

    @NonNull
    private static String removePagePrefixIfExists(@NonNull String str) {
        if (!TextUtils.isEmpty(str)) {
            String[] strArr = {"page_", "Page_", "page", "Page"};
            for (int i11 = 0; i11 < 4; i11++) {
                String str2 = strArr[i11];
                if (str.startsWith(str2)) {
                    AbstractC8190i.m30863a("TrackUtil", "prefix " + str2 + " was detected, will be automatically fixed.\nincoming string is: " + str + "\ncurPage is: " + curPage, new Object[0]);
                    return str.replace(str2, "");
                }
            }
        }
        return str;
    }

    private static void reportClick(@Nullable String str, @Nullable EnumC12977CT enumC12977CT, @Nullable String str2, @Nullable String... strArr) {
        if (enumC12977CT == null) {
            TBS.Ext.commitEvent(str, CLICK_EVENT_ID, _calControlNameWithoutType(str, str2), null, null, strArr);
        } else {
            TBS.Adv.ctrlClicked(str, enumC12977CT, str2, strArr);
        }
    }

    @Nullable
    private static String safeToString(@Nullable Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static void setAffMap(@NonNull Map<String, String> map) {
        affMap = map;
    }

    public static void setCloseWdmTrack(boolean z11) {
        CLOSE_WDM_TRACK = z11;
    }

    public static void setForceUpload(boolean z11) {
        FORCEUPLOAD = z11;
    }

    public static void setPushmap(@NonNull Map<String, String> map) {
        pushMap = map;
    }

    public static void setTrackAppLanguageInfo(InterfaceC4081a interfaceC4081a) {
        mTrackLanguageInfo = interfaceC4081a;
    }

    @NonNull
    private static Map<String, String> toMutableMap(@Nullable Map<String, String> map) {
        return map == null ? new HashMap() : !(map instanceof HashMap) ? new HashMap(map) : map;
    }

    public static String tryAppendSpm2Url(@NonNull String str, @NonNull InterfaceC4085d interfaceC4085d) {
        return (TextUtils.isEmpty(str) || interfaceC4085d == null || interfaceC4085d.mo17156r1() == null || !interfaceC4085d.needTrack()) ? str : tryAppendSpm2Url(str, interfaceC4085d.mo17156r1().m17162e());
    }

    public static void tryAppendSpmUrl2Intent(@NonNull Intent intent, @Nullable InterfaceC4085d interfaceC4085d) {
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("spm");
        String stringExtra2 = intent.getStringExtra("url");
        if (TextUtils.isEmpty(stringExtra2)) {
            return;
        }
        if (stringExtra2.startsWith("https") || stringExtra2.startsWith(OConstant.HTTP) || stringExtra2.startsWith(WVUtils.URL_SEPARATOR)) {
            if (!TextUtils.isEmpty(stringExtra)) {
                stringExtra2 = tryAppendSpm2Url(stringExtra2, stringExtra);
            } else if (interfaceC4085d != null) {
                stringExtra2 = tryAppendSpm2Url(stringExtra2, interfaceC4085d);
            }
            intent.putExtra("url", stringExtra2);
        }
    }

    private static void tryAppendSpmUrl2Params(@NonNull Map<String, Object> map, @Nullable InterfaceC4085d interfaceC4085d) {
        String strSafeToString = safeToString(map.get("spm"));
        String strSafeToString2 = safeToString(map.get("url"));
        if (TextUtils.isEmpty(strSafeToString2)) {
            return;
        }
        if (strSafeToString2.startsWith("https") || strSafeToString2.startsWith(OConstant.HTTP) || strSafeToString2.startsWith(WVUtils.URL_SEPARATOR)) {
            if (!TextUtils.isEmpty(strSafeToString)) {
                strSafeToString2 = tryAppendSpm2Url(strSafeToString2, strSafeToString);
            } else if (interfaceC4085d != null) {
                strSafeToString2 = tryAppendSpm2Url(strSafeToString2, interfaceC4085d);
            }
            map.put("url", strSafeToString2);
        }
    }

    public static void trySkipPage(@Nullable InterfaceC4085d interfaceC4085d) {
        if (interfaceC4085d != null) {
            UTAnalytics.getInstance().getDefaultTracker().skipPage(interfaceC4085d);
        }
    }

    public static void tryUpdateCurrentPageSpmUrl(@NonNull InterfaceC4085d interfaceC4085d, @NonNull String str) {
        if (TextUtils.isEmpty(str) || interfaceC4085d == null || interfaceC4085d.mo17149n1() == null) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("spm-url", str);
            Intent intent = interfaceC4085d.mo17147N1().getIntent();
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null && AbstractC4088g.m17176b(data, "spm") == null) {
                    Uri.Builder builderBuildUpon = data.buildUpon();
                    builderBuildUpon.appendQueryParameter("spm", str);
                    intent.setData(builderBuildUpon.build());
                } else if (data != null && AbstractC4088g.m17176b(data, "spm") != null) {
                    Uri.Builder builder = new Uri.Builder();
                    builder.scheme(data.getScheme());
                    builder.authority(data.getAuthority());
                    builder.path(data.getPath());
                    builder.fragment(data.getFragment());
                    Set<String> setM17175a = AbstractC4088g.m17175a(data);
                    if (setM17175a != null) {
                        for (String str2 : setM17175a) {
                            if (!"spm".equals(str2)) {
                                builder.appendQueryParameter(str2, AbstractC4088g.m17176b(data, str2));
                            }
                        }
                    }
                    builder.appendQueryParameter("spm", str);
                    intent.setData(builder.build());
                }
            }
            UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(interfaceC4085d.mo17149n1(), map);
        } catch (Throwable th2) {
            AbstractC8190i.m30866d("TrackUtil", th2, new Object[0]);
            C21415i.m68740b().m68743e(th2);
        }
    }

    public static void tryUpdateNextPageSpmPre() throws NoSuchFieldException, SecurityException {
        String str;
        Map<String, String> backupPropertiesByReflection = getBackupPropertiesByReflection();
        if (backupPropertiesByReflection == null || (str = backupPropertiesByReflection.get("spm-url")) == null) {
            return;
        }
        tryUpdateNextPageSpmPre(str);
    }

    public static void tryUpdateNextPageSpmUrl(@NonNull InterfaceC4085d interfaceC4085d) {
        if (interfaceC4085d == null || !interfaceC4085d.needTrack() || !interfaceC4085d.mo17155I0() || interfaceC4085d.mo17156r1() == null) {
            return;
        }
        tryUpdateNextPageSpmUrl(interfaceC4085d.mo17156r1().m17162e());
    }

    public static void tryUpdateSpmCnt(@NonNull Object obj, @NonNull InterfaceC4085d interfaceC4085d) {
        if (obj == null || interfaceC4085d == null || !interfaceC4085d.needTrack() || interfaceC4085d.mo17156r1() == null || !interfaceC4085d.mo17155I0()) {
            return;
        }
        interfaceC4085d.mo17156r1().m17170n();
        tryUpdateSpmCnt(obj, interfaceC4085d.mo17156r1().m17163f(), interfaceC4085d);
    }

    public static void updateCurPage(@NonNull InterfaceC4083b interfaceC4083b) {
        if (interfaceC4083b.needTrack()) {
            curPage = interfaceC4083b.getPage();
        }
    }

    public static void updatePageId(@NonNull String str, @Nullable Map<String, String> map) {
        if (sPageIdStack.peek().equals(str)) {
            return;
        }
        String strPop = sPageIdStack.pop();
        sPageIdStack.push(str);
        String str2 = sReferIdMap.get(strPop);
        if (str2 != null) {
            sReferIdMap.remove(strPop);
            sReferIdMap.put(str, str2);
        }
        toMutableMap(map).put("pageId", normalizedPageId(curPage, str));
    }

    public static void updateSpm(@Nullable Activity activity, @NonNull InterfaceC4085d interfaceC4085d) {
        if (activity == null || interfaceC4085d == null || interfaceC4085d.mo17156r1() == null) {
            return;
        }
        tryUpdateSpmCnt(activity, interfaceC4085d);
    }

    public static boolean validateSpm(@Nullable String str) {
        String str2;
        String str3;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length >= 4 && (str2 = strArrSplit[0]) != null && !"".equals(str2) && !"0".equals(strArrSplit[0]) && (str3 = strArrSplit[1]) != null && !"".equals(str3) && !"0".equals(strArrSplit[1])) {
                return true;
            }
        }
        return false;
    }

    public static void commitClickEvent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, String> map) {
        if (isCloseTrack()) {
            return;
        }
        try {
            Map<String, String> mutableMap = toMutableMap(map);
            Properties properties = new Properties();
            if (!mutableMap.isEmpty()) {
                properties.putAll(getPageIdMap(mutableMap));
            }
            if (!TextUtils.isEmpty(str3)) {
                mutableMap.put("pageId", normalizedPageId(str, str3));
            }
            if (properties.size() <= 0) {
                properties.put("1", "1");
            }
            String pageNameWithPrefix = TextUtils.isEmpty(str) ? getPageNameWithPrefix(curPage) : getPageNameWithPrefix(str);
            insertPageNameToParamMap(mutableMap, pageNameWithPrefix);
            if (properties.size() > 0) {
                if (exposureDownLevel) {
                    commitEvent(str2, properties);
                } else {
                    UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(pageNameWithPrefix, CLICK_EVENT_ID, str2, "", "", mutableMap).build());
                }
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("TrackUtil", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
    }

    public static boolean commitExposureEventForResult(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, String> map) {
        return commitExposure(str, str2, str3, map);
    }

    public static void onUserItemSelected(@Nullable String str, @Nullable EnumC12977CT enumC12977CT, @Nullable String str2, int i11, @Nullable Map<String, String> map) {
        if (isCloseTrack()) {
            return;
        }
        try {
            String[] kVString = getKVString(getPageIdMap(map));
            if (kVString != null) {
                if (AbstractC8194m.m30883d(str)) {
                    TBS.Adv.itemSelected(EnumC12977CT.List, str2, i11, kVString);
                } else {
                    TBS.Adv.itemSelected(str, EnumC12977CT.List, str2, i11, kVString);
                }
            } else if (AbstractC8194m.m30883d(str)) {
                TBS.Adv.itemSelected(EnumC12977CT.List, str2, i11, new String[0]);
            } else {
                TBS.Adv.itemSelected(str, EnumC12977CT.List, str2, i11);
            }
            AbstractC8190i.m30867e("Route.Click", str + "->" + str2, new Object[0]);
            forceUpload();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
    }

    public static void updateSpm(@Nullable Activity activity, @Nullable String str, @NonNull InterfaceC4085d interfaceC4085d) {
        if (activity == null || interfaceC4085d == null || interfaceC4085d.mo17156r1() == null) {
            return;
        }
        tryUpdateSpmCnt(activity, str, interfaceC4085d);
    }

    @Nullable
    private static String parseSpmC(@NonNull Uri uri, @NonNull Map<String, Object> map) {
        return parseSpmComponent(uri, map, "spmC");
    }

    @Nullable
    private static String parseSpmD(@NonNull Uri uri, @NonNull Map<String, Object> map) {
        return parseSpmComponent(uri, map, "spmD");
    }

    public static String tryAppendSpm2Url(@NonNull String str, @NonNull String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        if (!TextUtils.isEmpty(AbstractC4088g.m17176b(uri, "spm"))) {
            return str;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("spm", str2);
        return builderBuildUpon.toString();
    }

    public static void tryUpdateNextPageSpmPre(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("spm-pre", str);
        UTAnalytics.getInstance().getDefaultTracker().updateNextPageProperties(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void onUserClick(@NonNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z11, @Nullable Map<String, String> map) {
        if (context instanceof InterfaceC4085d) {
            onUserClick((InterfaceC4085d) context, str, str2, str3, z11, map);
        }
    }

    public static void tryUpdateNextPageSpmUrl(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("spm-url", str);
        UTAnalytics.getInstance().getDefaultTracker().updateNextPageProperties(map);
    }

    public static void tryUpdateSpmCnt(@NonNull Object obj, @Nullable String str, @NonNull InterfaceC4085d interfaceC4085d) {
        if (obj == null || interfaceC4085d == null || !interfaceC4085d.needTrack() || interfaceC4085d.mo17156r1() == null) {
            return;
        }
        HashMap map = new HashMap();
        if (str != null) {
            interfaceC4085d.mo17156r1().m17167j(str);
            map.put("spm-cnt", str);
        }
        UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(obj, map);
    }

    public static void onUserClick(@Nullable InterfaceC4085d interfaceC4085d, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z11, @Nullable Map<String, String> map) {
        String strM17164g;
        String page;
        try {
            if (isCloseTrack()) {
                return;
            }
            InterfaceC4085d interfaceC4085dM17158d = C4086e.m17158d(interfaceC4085d);
            if (interfaceC4085dM17158d == null || !interfaceC4085dM17158d.needTrack()) {
                strM17164g = null;
                page = null;
            } else {
                if (str2 == null && str != null) {
                    str2 = str.toLowerCase();
                }
                strM17164g = interfaceC4085dM17158d.mo17156r1().m17164g(str2, str3, z11);
                page = interfaceC4085dM17158d.getPage();
            }
            if (page != null) {
                Map<String, String> mutableMap = toMutableMap(map);
                if (!TextUtils.isEmpty(strM17164g)) {
                    mutableMap.put("spm-cnt", strM17164g);
                }
                onUserClick(page, EnumC12977CT.Button, str, mutableMap);
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
    }

    public static void commitExposureEvent(@Nullable String str, @Nullable String str2, @Nullable Map<String, String> map) {
        commitExposureEventForResult(str, str2, map);
    }

    public static void commitExposureEvent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, String> map) {
        commitExposureEventForResult(str, str2, str3, map);
    }

    public static void commitExposureEvent(@Nullable String str, @Nullable Properties properties) {
        if (isCloseTrack()) {
            return;
        }
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(getPageNameWithPrefix(curPage), 2201, str, "", "", AbstractC17463m.m57068b(properties)).build());
    }

    public static void onUserClick(@Nullable String str, @Nullable String str2) {
        try {
            if (isCloseTrack()) {
                return;
            }
            onUserClick(str, EnumC12977CT.Button, str2, new HashMap());
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    public static void onUserClick(@Nullable String str, @Nullable EnumC12977CT enumC12977CT, @Nullable String str2, @NonNull Map<String, String> map) {
        String pageNameWithPrefix;
        try {
            Map<String, String> mutableMap = toMutableMap(map);
            if (isCloseTrack()) {
                return;
            }
            AbstractC8190i.m30867e("Route.Click", str + "->" + str2, new Object[0]);
            Map<String, String> pageIdMap = getPageIdMap(mutableMap);
            if (TextUtils.isEmpty(str)) {
                insertPageNameToParamMap(mutableMap, curPage);
                pageNameWithPrefix = getPageNameWithPrefix(curPage);
            } else {
                insertPageNameToParamMap(mutableMap, str);
                pageNameWithPrefix = getPageNameWithPrefix(str);
            }
            if (!TextUtils.isEmpty(pageNameWithPrefix)) {
                String str3 = pageIdMap.get("pageId");
                if (!TextUtils.isEmpty(str3)) {
                    mutableMap.put("pageId", normalizedPageId(pageNameWithPrefix, str3));
                }
            }
            String[] kVString = getKVString(pageIdMap);
            if (AbstractC8194m.m30883d(pageNameWithPrefix)) {
                pageNameWithPrefix = null;
            }
            reportClick(pageNameWithPrefix, enumC12977CT, str2, kVString);
            forceUpload();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            C21415i.m68740b().m68743e(e11);
        }
    }
}
