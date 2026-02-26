package com.p129ut.mini;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.alibaba.fastjson.JSON;
import com.p129ut.mini.extend.JTrackExtend;
import com.p129ut.mini.extend.UTExtendSwitch;
import com.p129ut.mini.module.UTOperationStack;
import com.p129ut.mini.module.trackerlistener.UTTrackerListenerMgr;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17472v;

/* loaded from: classes.dex */
public class UTPageHitHelper {
    private static final String FORCE_SPM_CNT = "force-spm-cnt";
    private static final String FORCE_SPM_URL = "force-spm-url";
    private static final int MAX_SKIP_CLEAR_PAGE_OBJECT_CACHE_CAPACITY = 100;
    private static final int MAX_SPM_OBJECT_CACHE_CAPACITY = 50;
    static final String SKIPBK = "skipbk";
    private static final String TAG = "UTPageHitHelper";
    static final String UTPARAM_CNT = "utparam-cnt";
    static final String UTPARAM_URL = "utparam-url";
    private static UTPageHitHelper s_instance = new UTPageHitHelper();
    private static ArrayList<PageChangeListener> mPageChangerListeners = new ArrayList<>();
    private Map<String, UTPageStateObject> mPageStateObjects = new HashMap();
    private Queue<String> mClearUTPageStateObjectList = new LinkedList();
    private String mLastCacheKey = null;
    private String mLastCacheKeySpmUrl = null;
    private String mLastCacheKeyScmUrl = null;
    private String mLastCacheKeyUtParam = null;
    private String mLastCacheKeyUtParamCnt = null;
    private boolean mIsTurnOff = false;
    private Map<String, String> mPageProperties = new HashMap();
    private Map<String, UTPageEventObject> mPageEventObjects = new HashMap();
    private String mCurrentPageCacheKey = null;
    private Map<String, String> mNextPageProperties = new HashMap();
    private boolean mNextPageSkipBack = false;
    private Map<String, String> mBackupNextPageProperties = null;
    private String mCurPage = null;
    private Queue<UTPageEventObject> mSkipClearPageObjectList = new LinkedList();
    private Map<String, String> mSPMObjectMap = new HashMap();
    private Queue<String> mSPMObjectList = new LinkedList();

    /* loaded from: classes5.dex */
    public interface PageChangeListener {
        void onPageAppear(Object obj);

        void onPageDisAppear(Object obj);
    }

    public static class UTPageEventObject {
        private Map<String, String> mPageProperties = new HashMap();
        private long mPageAppearTimestamp = 0;
        private long mPageStayTimstamp = 0;
        private Uri mPageUrl = null;
        private String mPageName = null;
        private String mRefPage = null;
        private UTPageStatus mPageStatus = null;
        private boolean mIsPageAppearCalled = false;
        private boolean mIsSkipPage = false;
        private boolean mIsH5Called = false;
        private String mCacheKey = null;
        private int mPageStatusCode = 0;
        private Map<String, String> mNextPageProperties = null;

        public String getCacheKey() {
            return this.mCacheKey;
        }

        public Map<String, String> getNextPageProperties() {
            return this.mNextPageProperties;
        }

        public long getPageAppearTimestamp() {
            return this.mPageAppearTimestamp;
        }

        public String getPageName() {
            return this.mPageName;
        }

        public Map<String, String> getPageProperties() {
            return this.mPageProperties;
        }

        public UTPageStatus getPageStatus() {
            return this.mPageStatus;
        }

        public int getPageStatusCode() {
            return this.mPageStatusCode;
        }

        public long getPageStayTimstamp() {
            return this.mPageStayTimstamp;
        }

        public Uri getPageUrl() {
            return this.mPageUrl;
        }

        public String getRefPage() {
            return this.mRefPage;
        }

        public boolean isH5Called() {
            return this.mIsH5Called;
        }

        public boolean isPageAppearCalled() {
            return this.mIsPageAppearCalled;
        }

        public boolean isSkipPage() {
            return this.mIsSkipPage;
        }

        public void resetPropertiesWithoutSkipFlagAndH5Flag() {
            this.mPageProperties = new HashMap();
            this.mPageAppearTimestamp = 0L;
            this.mPageStayTimstamp = 0L;
            this.mPageUrl = null;
            this.mPageName = null;
            this.mRefPage = null;
            UTPageStatus uTPageStatus = this.mPageStatus;
            if (uTPageStatus == null || uTPageStatus != UTPageStatus.UT_H5_IN_WebView) {
                this.mPageStatus = null;
            }
            this.mIsPageAppearCalled = false;
            this.mIsH5Called = false;
            this.mPageStatusCode = 0;
            this.mNextPageProperties = null;
        }

        public void setCacheKey(String str) {
            this.mCacheKey = str;
        }

        public void setH5Called() {
            this.mIsH5Called = true;
        }

        public void setNextPageProperties(Map<String, String> map) {
            this.mNextPageProperties = map;
        }

        public void setPageAppearCalled() {
            this.mIsPageAppearCalled = true;
        }

        public void setPageAppearTimestamp(long j11) {
            this.mPageAppearTimestamp = j11;
        }

        public void setPageName(String str) {
            this.mPageName = str;
        }

        public void setPageProperties(Map<String, String> map) {
            this.mPageProperties = map;
        }

        public void setPageStatus(UTPageStatus uTPageStatus) {
            this.mPageStatus = uTPageStatus;
        }

        public void setPageStatusCode(int i11) {
            this.mPageStatusCode = i11;
        }

        public void setPageStayTimstamp(long j11) {
            this.mPageStayTimstamp = j11;
        }

        public void setPageUrl(Uri uri) {
            this.mPageUrl = uri;
        }

        public void setRefPage(String str) {
            this.mRefPage = str;
        }

        public void setToSkipPage() {
            this.mIsSkipPage = true;
        }
    }

    /* loaded from: classes5.dex */
    public static class UTPageStateObject {
        public String mSpmCnt = null;
        public String mSpmUrl = null;
        public String mSpmPre = null;
        public boolean mIsBack = false;
        public boolean mIsFrame = false;
        public boolean mIsSwitchBackground = false;
        public String mUtparamCnt = null;
        public String mUtparamUrl = null;
        public String mUtparamPre = null;
        public String mScmUrl = null;
        public String mScmPre = null;
        boolean mIsSkipBack = false;
        boolean mIsSkipBackForever = false;
        public boolean mIsH5Page = false;

        public Map<String, String> getPageStatMap(boolean z11) {
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(this.mSpmCnt)) {
                map.put("spm-cnt", this.mSpmCnt);
            }
            if (!TextUtils.isEmpty(this.mSpmUrl)) {
                map.put("spm-url", this.mSpmUrl);
            }
            if (!TextUtils.isEmpty(this.mSpmPre)) {
                map.put("spm-pre", this.mSpmPre);
            }
            if (!TextUtils.isEmpty(this.mScmPre)) {
                map.put("scm-pre", this.mScmPre);
            }
            if (this.mIsSwitchBackground) {
                map.put("isbf", "1");
            } else if (this.mIsFrame && z11) {
                map.put("isfm", "1");
            } else if (this.mIsBack) {
                map.put("ut_isbk", "1");
            }
            if (!TextUtils.isEmpty(this.mUtparamCnt)) {
                map.put(UTPageHitHelper.UTPARAM_CNT, this.mUtparamCnt);
            }
            if (!TextUtils.isEmpty(this.mUtparamUrl)) {
                map.put(UTPageHitHelper.UTPARAM_URL, this.mUtparamUrl);
            }
            if (!TextUtils.isEmpty(this.mUtparamPre)) {
                map.put("utparam-pre", this.mUtparamPre);
            }
            return map;
        }
    }

    private void _clearPageDisAppearContext() {
        this.mPageProperties = new HashMap();
        this.mCurrentPageCacheKey = null;
        this.mCurPage = null;
        this.mBackupNextPageProperties = null;
        UTVariables.getInstance().setBackupH5Url(null);
    }

    private synchronized void _clearUTPageEventObjectCache(UTPageEventObject uTPageEventObject) {
        if (this.mPageEventObjects.containsKey(uTPageEventObject.getCacheKey())) {
            this.mPageEventObjects.remove(uTPageEventObject.getCacheKey());
        }
    }

    private synchronized UTPageEventObject _getOrNewAUTPageEventObject(Object obj) {
        String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(obj);
        if (this.mPageEventObjects.containsKey(str_getPageEventObjectCacheKey)) {
            return this.mPageEventObjects.get(str_getPageEventObjectCacheKey);
        }
        UTPageEventObject uTPageEventObject = new UTPageEventObject();
        this.mPageEventObjects.put(str_getPageEventObjectCacheKey, uTPageEventObject);
        uTPageEventObject.setCacheKey(str_getPageEventObjectCacheKey);
        return uTPageEventObject;
    }

    private static String _getOutsideTTID(Uri uri) {
        List<String> queryParameters;
        if (uri == null || (queryParameters = uri.getQueryParameters("ttid")) == null) {
            return null;
        }
        for (String str : queryParameters) {
            if (!str.contains("@") && !str.contains("%40")) {
                return str;
            }
        }
        return null;
    }

    private String _getPageEventObjectCacheKey(Object obj) {
        return (obj instanceof String ? (String) obj : obj.getClass().getSimpleName()) + obj.hashCode();
    }

    private static String _getPageName(Object obj) {
        String simpleName = obj.getClass().getSimpleName();
        return simpleName.toLowerCase().endsWith("activity") ? simpleName.substring(0, simpleName.length() - 8) : simpleName;
    }

    private String _getSpmByUri(Uri uri) {
        String queryParameter = uri.getQueryParameter("spm");
        if (AbstractC17472v.m57098f(queryParameter)) {
            try {
                uri = Uri.parse(URLDecoder.decode(uri.toString(), Constants.ENCODING));
                queryParameter = uri.getQueryParameter("spm");
            } catch (Exception e11) {
                AbstractC17461k.m57062s("", e11, new Object[0]);
            }
        }
        if (!AbstractC17472v.m57098f(queryParameter)) {
            return queryParameter;
        }
        String queryParameter2 = uri.getQueryParameter("spm_url");
        if (!AbstractC17472v.m57098f(queryParameter2)) {
            return queryParameter2;
        }
        try {
            return Uri.parse(URLDecoder.decode(uri.toString(), Constants.ENCODING)).getQueryParameter("spm_url");
        } catch (Exception e12) {
            AbstractC17461k.m57062s("", e12, new Object[0]);
            return queryParameter2;
        }
    }

    private synchronized void _putUTPageEventObjectToCache(String str, UTPageEventObject uTPageEventObject) {
        this.mPageEventObjects.put(str, uTPageEventObject);
    }

    private synchronized void _releaseUTPageStateObject() {
        if (this.mClearUTPageStateObjectList.size() > 100) {
            for (int i11 = 0; i11 < 50; i11++) {
                String strPoll = this.mClearUTPageStateObjectList.poll();
                if (strPoll != null && this.mPageStateObjects.containsKey(strPoll)) {
                    this.mPageStateObjects.remove(strPoll);
                }
            }
        }
    }

    private synchronized void _removeUTPageEventObject(Object obj) {
        String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(obj);
        if (this.mPageEventObjects.containsKey(str_getPageEventObjectCacheKey)) {
            this.mPageEventObjects.remove(str_getPageEventObjectCacheKey);
        }
    }

    public static synchronized void addPageChangerListener(PageChangeListener pageChangeListener) {
        if (pageChangeListener == null) {
            return;
        }
        if (!mPageChangerListeners.contains(pageChangeListener)) {
            mPageChangerListeners.add(pageChangeListener);
        }
    }

    private void clearUTPageStateObject(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        map.remove("spm-cnt");
        map.remove("spm-url");
        map.remove("spm-pre");
        map.remove(UTPARAM_CNT);
        map.remove(UTPARAM_URL);
        map.remove("utparam-pre");
        map.remove("scm-pre");
    }

    private UTPageStateObject copyUTPageStateObject(UTPageStateObject uTPageStateObject) {
        if (uTPageStateObject == null) {
            return null;
        }
        UTPageStateObject uTPageStateObject2 = new UTPageStateObject();
        uTPageStateObject2.mSpmCnt = uTPageStateObject.mSpmCnt;
        uTPageStateObject2.mSpmUrl = uTPageStateObject.mSpmUrl;
        uTPageStateObject2.mSpmPre = uTPageStateObject.mSpmPre;
        uTPageStateObject2.mIsBack = uTPageStateObject.mIsBack;
        uTPageStateObject2.mIsFrame = uTPageStateObject.mIsFrame;
        uTPageStateObject2.mIsSwitchBackground = uTPageStateObject.mIsSwitchBackground;
        uTPageStateObject2.mUtparamCnt = uTPageStateObject.mUtparamCnt;
        uTPageStateObject2.mUtparamUrl = uTPageStateObject.mUtparamUrl;
        uTPageStateObject2.mUtparamPre = uTPageStateObject.mUtparamPre;
        uTPageStateObject2.mScmUrl = uTPageStateObject.mScmUrl;
        uTPageStateObject2.mScmPre = uTPageStateObject.mScmPre;
        uTPageStateObject2.mIsSkipBack = uTPageStateObject.mIsSkipBack;
        uTPageStateObject2.mIsSkipBackForever = uTPageStateObject.mIsSkipBackForever;
        return uTPageStateObject2;
    }

    public static synchronized void disPathcherPageChangerEvent(int i11, Object obj) {
        try {
            int size = mPageChangerListeners.size();
            for (int i12 = 0; i12 < size; i12++) {
                PageChangeListener pageChangeListener = mPageChangerListeners.get(i12);
                if (pageChangeListener != null) {
                    if (i11 == 0) {
                        pageChangeListener.onPageAppear(obj);
                    } else {
                        pageChangeListener.onPageDisAppear(obj);
                    }
                }
            }
        } finally {
        }
    }

    public static Map<String, String> encodeUtParam(Map<String, String> map) {
        if (map == null) {
            return map;
        }
        try {
            String str = map.get(UTPARAM_CNT);
            if (!TextUtils.isEmpty(str)) {
                map.put(UTPARAM_CNT, URLEncoder.encode(str));
            }
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
        try {
            String str2 = map.get(UTPARAM_URL);
            if (!TextUtils.isEmpty(str2)) {
                map.put(UTPARAM_URL, URLEncoder.encode(str2));
            }
        } catch (Throwable th3) {
            AbstractC17461k.m57051h(null, th3, new Object[0]);
        }
        try {
            String str3 = map.get("utparam-pre");
            if (!TextUtils.isEmpty(str3)) {
                map.put("utparam-pre", URLEncoder.encode(str3));
            }
        } catch (Throwable th4) {
            AbstractC17461k.m57051h(null, th4, new Object[0]);
        }
        return map;
    }

    private void forceSetSpm(UTPageStateObject uTPageStateObject, Map<String, String> map) {
        if (uTPageStateObject == null || map == null) {
            return;
        }
        String str = map.get(FORCE_SPM_CNT);
        if (!TextUtils.isEmpty(str)) {
            uTPageStateObject.mSpmCnt = str;
        }
        String str2 = map.get(FORCE_SPM_URL);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        uTPageStateObject.mSpmUrl = str2;
    }

    public static UTPageHitHelper getInstance() {
        return s_instance;
    }

    private String getSpmUrl(Map<String, String> map, String str) {
        if (map != null) {
            String str2 = map.get("spm-url");
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            String str3 = map.get("spm_url");
            if (!TextUtils.isEmpty(str3)) {
                return str3;
            }
            if (TextUtils.isEmpty(str)) {
                String str4 = map.get("spm");
                return !TextUtils.isEmpty(str4) ? str4 : "";
            }
        }
        return str;
    }

    private static boolean isDefaultActivityName(Object obj, String str) {
        String str_getPageName;
        return (obj instanceof Activity) && (str_getPageName = _getPageName(obj)) != null && str_getPageName.equalsIgnoreCase(str);
    }

    private Map<String, Object> parseJsonToMap(String str) {
        try {
            return (Map) JSON.parseObject(str, Map.class);
        } catch (Exception unused) {
            return null;
        }
    }

    private void refreshUTPageStateObject(UTPageStateObject uTPageStateObject, Map<String, String> map, String str, String str2, String str3) {
        String str4 = map.get("spm-cnt");
        if (TextUtils.isEmpty(str4)) {
            uTPageStateObject.mSpmCnt = map.get("spm_cnt");
        } else {
            uTPageStateObject.mSpmCnt = str4;
        }
        uTPageStateObject.mSpmUrl = getSpmUrl(map, str);
        if (TextUtils.isEmpty(this.mLastCacheKey)) {
            uTPageStateObject.mSpmPre = "";
        } else {
            uTPageStateObject.mSpmPre = this.mLastCacheKeySpmUrl;
        }
        if (TextUtils.isEmpty(str3)) {
            uTPageStateObject.mScmUrl = map.get("scm");
        } else {
            uTPageStateObject.mScmUrl = str3;
        }
        if (TextUtils.isEmpty(this.mLastCacheKey)) {
            uTPageStateObject.mScmPre = "";
        } else {
            uTPageStateObject.mScmPre = this.mLastCacheKeyScmUrl;
        }
        String str5 = map.get(UTPARAM_CNT);
        if (TextUtils.isEmpty(str5)) {
            uTPageStateObject.mUtparamCnt = "";
        } else {
            uTPageStateObject.mUtparamCnt = str5;
        }
        uTPageStateObject.mUtparamUrl = refreshUtParam(str2, refreshUtParam(map.get(UTPARAM_URL), !TextUtils.isEmpty(this.mLastCacheKey) ? this.mLastCacheKeyUtParamCnt : ""));
        if (TextUtils.isEmpty(this.mLastCacheKey)) {
            uTPageStateObject.mUtparamPre = "";
        } else {
            uTPageStateObject.mUtparamPre = this.mLastCacheKeyUtParam;
        }
    }

    public synchronized void _releaseSPMCacheObj(String str) {
        try {
            if (!this.mSPMObjectList.contains(str)) {
                this.mSPMObjectList.add(str);
            }
            if (this.mSPMObjectList.size() > 100) {
                for (int i11 = 0; i11 < 50; i11++) {
                    String strPoll = this.mSPMObjectList.poll();
                    if (strPoll != null && this.mSPMObjectMap.containsKey(strPoll)) {
                        this.mSPMObjectMap.remove(strPoll);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void _releaseSkipFlagAndH5FlagPageObject(UTPageEventObject uTPageEventObject) {
        try {
            uTPageEventObject.resetPropertiesWithoutSkipFlagAndH5Flag();
            if (!this.mSkipClearPageObjectList.contains(uTPageEventObject)) {
                this.mSkipClearPageObjectList.add(uTPageEventObject);
            }
            if (this.mSkipClearPageObjectList.size() > 200) {
                for (int i11 = 0; i11 < 100; i11++) {
                    UTPageEventObject uTPageEventObjectPoll = this.mSkipClearPageObjectList.poll();
                    if (uTPageEventObjectPoll != null && this.mPageEventObjects.containsKey(uTPageEventObjectPoll.getCacheKey())) {
                        this.mPageEventObjects.remove(uTPageEventObjectPoll.getCacheKey());
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public String getCurrentPageName() {
        return this.mCurPage;
    }

    public String getLastCacheKey() {
        return this.mLastCacheKey;
    }

    public String getLastCacheKeyScmUrl() {
        return this.mLastCacheKeyScmUrl;
    }

    public String getLastCacheKeySpmUrl() {
        return this.mLastCacheKeySpmUrl;
    }

    public String getLastCacheKeyUtParam() {
        return this.mLastCacheKeyUtParam;
    }

    public String getLastCacheKeyUtParamCnt() {
        return this.mLastCacheKeyUtParamCnt;
    }

    public synchronized Map<String, String> getNextPageProperties(Object obj) {
        if (obj == null) {
            return null;
        }
        return _getOrNewAUTPageEventObject(obj).getNextPageProperties();
    }

    public synchronized UTPageStateObject getOrNewUTPageStateObject(Object obj) {
        try {
            if (!(obj instanceof Activity)) {
                return null;
            }
            String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(obj);
            if (!this.mClearUTPageStateObjectList.contains(str_getPageEventObjectCacheKey)) {
                this.mClearUTPageStateObjectList.add(str_getPageEventObjectCacheKey);
            }
            if (this.mPageStateObjects.containsKey(str_getPageEventObjectCacheKey)) {
                return this.mPageStateObjects.get(str_getPageEventObjectCacheKey);
            }
            UTPageStateObject uTPageStateObject = new UTPageStateObject();
            this.mPageStateObjects.put(str_getPageEventObjectCacheKey, uTPageStateObject);
            return uTPageStateObject;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized Map<String, String> getPageAllProperties(Activity activity) throws Throwable {
        Throwable th2;
        Intent intent;
        try {
            if (activity != null) {
                try {
                    if (this.mCurrentPageCacheKey != null) {
                        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(activity);
                        try {
                            if (!uTPageEventObject_getOrNewAUTPageEventObject.isPageAppearCalled()) {
                                AbstractC17461k.m57052i("getPagePropertiesWithSpmAndUtparam", "activity isPageAppearCalled is false");
                                return null;
                            }
                            if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
                                AbstractC17461k.m57052i("getPagePropertiesWithSpmAndUtparam", "activity is UT_H5_IN_WebView");
                                return null;
                            }
                            UTPageStateObject uTPageStateObjectCopyUTPageStateObject = copyUTPageStateObject(getOrNewUTPageStateObject(activity));
                            if (uTPageStateObjectCopyUTPageStateObject == null) {
                                AbstractC17461k.m57052i("getPagePropertiesWithSpmAndUtparam", "getOrNewUTPageStateObject is null");
                                return null;
                            }
                            HashMap map = new HashMap();
                            map.putAll(this.mPageProperties);
                            if (uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties() != null) {
                                map.putAll(uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties());
                            }
                            String str_getSpmByUri = "";
                            String queryParameter = "";
                            String queryParameter2 = "";
                            Uri pageUrl = uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl();
                            if (pageUrl == null && (intent = activity.getIntent()) != null) {
                                pageUrl = intent.getData();
                            }
                            Uri uri = pageUrl;
                            if (uri != null) {
                                try {
                                    str_getSpmByUri = _getSpmByUri(uri);
                                } catch (Throwable th3) {
                                    AbstractC17461k.m57051h("getPagePropertiesWithSpmAndUtparam", th3, new Object[0]);
                                }
                                try {
                                    queryParameter = uri.getQueryParameter("utparam");
                                } catch (Throwable th4) {
                                    AbstractC17461k.m57051h("getPagePropertiesWithSpmAndUtparam", th4, new Object[0]);
                                }
                                try {
                                    queryParameter2 = uri.getQueryParameter("scm");
                                } catch (Throwable th5) {
                                    AbstractC17461k.m57051h("getPagePropertiesWithSpmAndUtparam", th5, new Object[0]);
                                }
                            }
                            String str = str_getSpmByUri;
                            String str2 = queryParameter;
                            String str3 = queryParameter2;
                            boolean zEquals = _getPageEventObjectCacheKey(activity).equals(this.mLastCacheKey);
                            if (uTPageStateObjectCopyUTPageStateObject.mIsSwitchBackground) {
                                uTPageStateObjectCopyUTPageStateObject.mIsBack = false;
                                clearUTPageStateObject(map);
                            } else {
                                if ("1".equals(map.get(SKIPBK)) || uTPageStateObjectCopyUTPageStateObject.mIsSkipBackForever || uTPageStateObjectCopyUTPageStateObject.mIsSkipBack) {
                                    uTPageStateObjectCopyUTPageStateObject.mIsBack = false;
                                    uTPageStateObjectCopyUTPageStateObject.mIsSkipBack = false;
                                }
                                if (!uTPageStateObjectCopyUTPageStateObject.mIsBack || (uTPageStateObjectCopyUTPageStateObject.mIsFrame && zEquals)) {
                                    refreshUTPageStateObject(uTPageStateObjectCopyUTPageStateObject, map, str, str2, str3);
                                }
                            }
                            if (uTPageStateObjectCopyUTPageStateObject.mIsBack) {
                                clearUTPageStateObject(map);
                            }
                            forceSetSpm(uTPageStateObjectCopyUTPageStateObject, map);
                            map.putAll(uTPageStateObjectCopyUTPageStateObject.getPageStatMap(zEquals));
                            return map;
                        } catch (Throwable th6) {
                            th2 = th6;
                            throw th2;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    th2 = th;
                    throw th2;
                }
            }
            AbstractC17461k.m57052i("getPagePropertiesWithSpmAndUtparam", "activity or CurrentPageCacheKey is null");
            return null;
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public synchronized Map<String, String> getPageProperties(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            Map<String, String> map2 = this.mPageProperties;
            if (map2 != null) {
                map.putAll(map2);
            }
            Map<String, String> pageProperties = _getOrNewAUTPageEventObject(obj).getPageProperties();
            if (pageProperties != null) {
                map.putAll(pageProperties);
            }
            return map;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized String getPageScmPre(Activity activity) {
        if (activity == null) {
            return "";
        }
        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(activity);
        if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
            return "";
        }
        String str = "";
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(activity);
        if (orNewUTPageStateObject != null) {
            boolean z11 = orNewUTPageStateObject.mIsBack;
            if (orNewUTPageStateObject.mIsSwitchBackground) {
                str = orNewUTPageStateObject.mScmPre;
            } else {
                boolean z12 = false;
                if (orNewUTPageStateObject.mIsSkipBackForever || orNewUTPageStateObject.mIsSkipBack) {
                    z11 = false;
                }
                boolean zEquals = _getPageEventObjectCacheKey(activity).equals(this.mLastCacheKey);
                if (!orNewUTPageStateObject.mIsFrame || !zEquals) {
                    z12 = z11;
                }
                if (z12) {
                    str = orNewUTPageStateObject.mScmPre;
                } else if (!TextUtils.isEmpty(this.mLastCacheKey)) {
                    str = this.mLastCacheKeyScmUrl;
                }
            }
        }
        if (str == null) {
            str = "";
        }
        return str;
    }

    public synchronized String getPageSpmPre(Activity activity) {
        if (activity == null) {
            return "";
        }
        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(activity);
        if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
            return "";
        }
        String str = "";
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(activity);
        if (orNewUTPageStateObject != null) {
            boolean z11 = orNewUTPageStateObject.mIsBack;
            if (orNewUTPageStateObject.mIsSwitchBackground) {
                str = orNewUTPageStateObject.mSpmPre;
            } else {
                boolean z12 = false;
                if (orNewUTPageStateObject.mIsSkipBackForever || orNewUTPageStateObject.mIsSkipBack) {
                    z11 = false;
                }
                boolean zEquals = _getPageEventObjectCacheKey(activity).equals(this.mLastCacheKey);
                if (!orNewUTPageStateObject.mIsFrame || !zEquals) {
                    z12 = z11;
                }
                if (z12) {
                    str = orNewUTPageStateObject.mSpmPre;
                } else if (!TextUtils.isEmpty(this.mLastCacheKey)) {
                    str = this.mLastCacheKeySpmUrl;
                }
            }
        }
        if (str == null) {
            str = "";
        }
        return str;
    }

    public synchronized String getPageSpmUrl(Activity activity) {
        Intent intent;
        if (activity == null) {
            return "";
        }
        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(activity);
        if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
            return "";
        }
        String str_getSpmByUri = "";
        Uri pageUrl = uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl();
        if (pageUrl == null && (intent = activity.getIntent()) != null) {
            pageUrl = intent.getData();
        }
        if (pageUrl != null) {
            try {
                str_getSpmByUri = _getSpmByUri(pageUrl);
            } catch (Throwable unused) {
            }
        }
        if (!TextUtils.isEmpty(str_getSpmByUri)) {
            return str_getSpmByUri;
        }
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(activity);
        if (orNewUTPageStateObject != null) {
            boolean z11 = orNewUTPageStateObject.mIsBack;
            if (orNewUTPageStateObject.mIsSwitchBackground) {
                str_getSpmByUri = orNewUTPageStateObject.mSpmUrl;
            } else {
                boolean z12 = false;
                if (orNewUTPageStateObject.mIsSkipBackForever || orNewUTPageStateObject.mIsSkipBack) {
                    z11 = false;
                }
                boolean zEquals = _getPageEventObjectCacheKey(activity).equals(this.mLastCacheKey);
                if (!orNewUTPageStateObject.mIsFrame || !zEquals) {
                    z12 = z11;
                }
                if (z12) {
                    str_getSpmByUri = orNewUTPageStateObject.mSpmUrl;
                } else {
                    Map<String, String> pageProperties = uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties();
                    String str = pageProperties.get("spm-url");
                    String str2 = pageProperties.get("spm_url");
                    if (TextUtils.isEmpty(str)) {
                        str = !TextUtils.isEmpty(str2) ? str2 : pageProperties.get("spm");
                    }
                    str_getSpmByUri = str;
                }
            }
        }
        if (str_getSpmByUri == null) {
            str_getSpmByUri = "";
        }
        return str_getSpmByUri;
    }

    public synchronized String getPageUrl(Object obj) {
        if (obj == null) {
            return null;
        }
        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
        if (uTPageEventObject_getOrNewAUTPageEventObject == null || uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl() == null) {
            return null;
        }
        return uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl().toString();
    }

    public synchronized boolean isH52001(Object obj) {
        if (obj != null) {
            UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
            if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() == UTPageStatus.UT_H5_IN_WebView) {
                AbstractC17461k.m57049f(TAG, "isH52001:true aPageObject", obj);
                return true;
            }
        }
        AbstractC17461k.m57049f(TAG, "isH52001:false aPageObject", obj);
        return false;
    }

    @Deprecated
    public synchronized void pageAppear(Object obj) {
        pageAppear(obj, null, false);
    }

    public void pageAppearByAuto(Activity activity) {
        if (this.mIsTurnOff) {
            return;
        }
        pageAppear(activity);
    }

    public void pageDestroyed(Activity activity) {
        String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(activity);
        if (this.mPageStateObjects.containsKey(str_getPageEventObjectCacheKey)) {
            this.mPageStateObjects.remove(str_getPageEventObjectCacheKey);
        }
        if (this.mClearUTPageStateObjectList.contains(str_getPageEventObjectCacheKey)) {
            this.mClearUTPageStateObjectList.remove(str_getPageEventObjectCacheKey);
        }
        _releaseUTPageStateObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02a2 A[PHI: r5 r6
  0x02a2: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v23 java.lang.String) binds: [B:113:0x0272, B:123:0x029d] A[DONT_GENERATE, DONT_INLINE]
  0x02a2: PHI (r6v2 java.util.Map<java.lang.String, java.lang.String>) = (r6v1 java.util.Map<java.lang.String, java.lang.String>), (r6v7 java.util.Map<java.lang.String, java.lang.String>) binds: [B:113:0x0272, B:123:0x029d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0353 A[Catch: all -> 0x033f, TryCatch #11 {all -> 0x033f, blocks: (B:155:0x0339, B:160:0x0347, B:162:0x0353, B:163:0x035a, B:165:0x0364, B:166:0x036b, B:168:0x0371), top: B:286:0x0339 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0364 A[Catch: all -> 0x033f, TryCatch #11 {all -> 0x033f, blocks: (B:155:0x0339, B:160:0x0347, B:162:0x0353, B:163:0x035a, B:165:0x0364, B:166:0x036b, B:168:0x0371), top: B:286:0x0339 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0371 A[Catch: all -> 0x033f, TRY_LEAVE, TryCatch #11 {all -> 0x033f, blocks: (B:155:0x0339, B:160:0x0347, B:162:0x0353, B:163:0x035a, B:165:0x0364, B:166:0x036b, B:168:0x0371), top: B:286:0x0339 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x039c A[Catch: all -> 0x0032, TryCatch #1 {, blocks: (B:4:0x0007, B:6:0x0021, B:11:0x0035, B:13:0x003e, B:15:0x0042, B:18:0x004f, B:20:0x0059, B:22:0x007f, B:24:0x0087, B:26:0x008d, B:27:0x00a0, B:29:0x00a6, B:31:0x00ac, B:33:0x00bd, B:34:0x00bf, B:37:0x00c7, B:39:0x00d8, B:41:0x00e1, B:43:0x00ea, B:45:0x00f7, B:46:0x0120, B:48:0x0126, B:50:0x012c, B:52:0x0135, B:55:0x013d, B:58:0x0145, B:65:0x0156, B:68:0x015e, B:61:0x014d, B:69:0x0161, B:71:0x016b, B:74:0x0173, B:76:0x0177, B:77:0x017c, B:109:0x0263, B:111:0x0269, B:112:0x0270, B:114:0x0274, B:117:0x0282, B:119:0x0288, B:121:0x028e, B:122:0x0295, B:126:0x02a5, B:176:0x0385, B:178:0x0396, B:180:0x039c, B:182:0x03a2, B:184:0x03aa, B:186:0x03ae, B:187:0x03b1, B:210:0x0431, B:213:0x0495, B:215:0x04a7, B:219:0x04be, B:221:0x04c4, B:223:0x04d0, B:224:0x04dc, B:226:0x04e4, B:228:0x04ec, B:241:0x052e, B:243:0x0568, B:247:0x05a4, B:249:0x05aa, B:257:0x05c9, B:250:0x05b0, B:252:0x05b8, B:254:0x05c0, B:255:0x05c4, B:244:0x0574, B:245:0x057b, B:231:0x04f4, B:233:0x04fe, B:235:0x0507, B:237:0x050e, B:240:0x0515, B:218:0x04ae, B:188:0x03c2, B:190:0x03d0, B:192:0x03e0, B:194:0x03e4, B:197:0x03ed, B:199:0x03f1, B:206:0x041c, B:208:0x0420, B:209:0x0423, B:204:0x040b, B:196:0x03e8, B:205:0x040f, B:246:0x057c, B:258:0x05cd), top: B:267:0x0007, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04a7 A[Catch: all -> 0x0032, Exception -> 0x04ad, TRY_LEAVE, TryCatch #2 {Exception -> 0x04ad, blocks: (B:213:0x0495, B:215:0x04a7), top: B:268:0x0495, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04c4 A[Catch: all -> 0x0032, TryCatch #1 {, blocks: (B:4:0x0007, B:6:0x0021, B:11:0x0035, B:13:0x003e, B:15:0x0042, B:18:0x004f, B:20:0x0059, B:22:0x007f, B:24:0x0087, B:26:0x008d, B:27:0x00a0, B:29:0x00a6, B:31:0x00ac, B:33:0x00bd, B:34:0x00bf, B:37:0x00c7, B:39:0x00d8, B:41:0x00e1, B:43:0x00ea, B:45:0x00f7, B:46:0x0120, B:48:0x0126, B:50:0x012c, B:52:0x0135, B:55:0x013d, B:58:0x0145, B:65:0x0156, B:68:0x015e, B:61:0x014d, B:69:0x0161, B:71:0x016b, B:74:0x0173, B:76:0x0177, B:77:0x017c, B:109:0x0263, B:111:0x0269, B:112:0x0270, B:114:0x0274, B:117:0x0282, B:119:0x0288, B:121:0x028e, B:122:0x0295, B:126:0x02a5, B:176:0x0385, B:178:0x0396, B:180:0x039c, B:182:0x03a2, B:184:0x03aa, B:186:0x03ae, B:187:0x03b1, B:210:0x0431, B:213:0x0495, B:215:0x04a7, B:219:0x04be, B:221:0x04c4, B:223:0x04d0, B:224:0x04dc, B:226:0x04e4, B:228:0x04ec, B:241:0x052e, B:243:0x0568, B:247:0x05a4, B:249:0x05aa, B:257:0x05c9, B:250:0x05b0, B:252:0x05b8, B:254:0x05c0, B:255:0x05c4, B:244:0x0574, B:245:0x057b, B:231:0x04f4, B:233:0x04fe, B:235:0x0507, B:237:0x050e, B:240:0x0515, B:218:0x04ae, B:188:0x03c2, B:190:0x03d0, B:192:0x03e0, B:194:0x03e4, B:197:0x03ed, B:199:0x03f1, B:206:0x041c, B:208:0x0420, B:209:0x0423, B:204:0x040b, B:196:0x03e8, B:205:0x040f, B:246:0x057c, B:258:0x05cd), top: B:267:0x0007, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04e4 A[Catch: all -> 0x0032, TryCatch #1 {, blocks: (B:4:0x0007, B:6:0x0021, B:11:0x0035, B:13:0x003e, B:15:0x0042, B:18:0x004f, B:20:0x0059, B:22:0x007f, B:24:0x0087, B:26:0x008d, B:27:0x00a0, B:29:0x00a6, B:31:0x00ac, B:33:0x00bd, B:34:0x00bf, B:37:0x00c7, B:39:0x00d8, B:41:0x00e1, B:43:0x00ea, B:45:0x00f7, B:46:0x0120, B:48:0x0126, B:50:0x012c, B:52:0x0135, B:55:0x013d, B:58:0x0145, B:65:0x0156, B:68:0x015e, B:61:0x014d, B:69:0x0161, B:71:0x016b, B:74:0x0173, B:76:0x0177, B:77:0x017c, B:109:0x0263, B:111:0x0269, B:112:0x0270, B:114:0x0274, B:117:0x0282, B:119:0x0288, B:121:0x028e, B:122:0x0295, B:126:0x02a5, B:176:0x0385, B:178:0x0396, B:180:0x039c, B:182:0x03a2, B:184:0x03aa, B:186:0x03ae, B:187:0x03b1, B:210:0x0431, B:213:0x0495, B:215:0x04a7, B:219:0x04be, B:221:0x04c4, B:223:0x04d0, B:224:0x04dc, B:226:0x04e4, B:228:0x04ec, B:241:0x052e, B:243:0x0568, B:247:0x05a4, B:249:0x05aa, B:257:0x05c9, B:250:0x05b0, B:252:0x05b8, B:254:0x05c0, B:255:0x05c4, B:244:0x0574, B:245:0x057b, B:231:0x04f4, B:233:0x04fe, B:235:0x0507, B:237:0x050e, B:240:0x0515, B:218:0x04ae, B:188:0x03c2, B:190:0x03d0, B:192:0x03e0, B:194:0x03e4, B:197:0x03ed, B:199:0x03f1, B:206:0x041c, B:208:0x0420, B:209:0x0423, B:204:0x040b, B:196:0x03e8, B:205:0x040f, B:246:0x057c, B:258:0x05cd), top: B:267:0x0007, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04fe A[Catch: all -> 0x0032, TryCatch #1 {, blocks: (B:4:0x0007, B:6:0x0021, B:11:0x0035, B:13:0x003e, B:15:0x0042, B:18:0x004f, B:20:0x0059, B:22:0x007f, B:24:0x0087, B:26:0x008d, B:27:0x00a0, B:29:0x00a6, B:31:0x00ac, B:33:0x00bd, B:34:0x00bf, B:37:0x00c7, B:39:0x00d8, B:41:0x00e1, B:43:0x00ea, B:45:0x00f7, B:46:0x0120, B:48:0x0126, B:50:0x012c, B:52:0x0135, B:55:0x013d, B:58:0x0145, B:65:0x0156, B:68:0x015e, B:61:0x014d, B:69:0x0161, B:71:0x016b, B:74:0x0173, B:76:0x0177, B:77:0x017c, B:109:0x0263, B:111:0x0269, B:112:0x0270, B:114:0x0274, B:117:0x0282, B:119:0x0288, B:121:0x028e, B:122:0x0295, B:126:0x02a5, B:176:0x0385, B:178:0x0396, B:180:0x039c, B:182:0x03a2, B:184:0x03aa, B:186:0x03ae, B:187:0x03b1, B:210:0x0431, B:213:0x0495, B:215:0x04a7, B:219:0x04be, B:221:0x04c4, B:223:0x04d0, B:224:0x04dc, B:226:0x04e4, B:228:0x04ec, B:241:0x052e, B:243:0x0568, B:247:0x05a4, B:249:0x05aa, B:257:0x05c9, B:250:0x05b0, B:252:0x05b8, B:254:0x05c0, B:255:0x05c4, B:244:0x0574, B:245:0x057b, B:231:0x04f4, B:233:0x04fe, B:235:0x0507, B:237:0x050e, B:240:0x0515, B:218:0x04ae, B:188:0x03c2, B:190:0x03d0, B:192:0x03e0, B:194:0x03e4, B:197:0x03ed, B:199:0x03f1, B:206:0x041c, B:208:0x0420, B:209:0x0423, B:204:0x040b, B:196:0x03e8, B:205:0x040f, B:246:0x057c, B:258:0x05cd), top: B:267:0x0007, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0568 A[Catch: all -> 0x0032, TryCatch #1 {, blocks: (B:4:0x0007, B:6:0x0021, B:11:0x0035, B:13:0x003e, B:15:0x0042, B:18:0x004f, B:20:0x0059, B:22:0x007f, B:24:0x0087, B:26:0x008d, B:27:0x00a0, B:29:0x00a6, B:31:0x00ac, B:33:0x00bd, B:34:0x00bf, B:37:0x00c7, B:39:0x00d8, B:41:0x00e1, B:43:0x00ea, B:45:0x00f7, B:46:0x0120, B:48:0x0126, B:50:0x012c, B:52:0x0135, B:55:0x013d, B:58:0x0145, B:65:0x0156, B:68:0x015e, B:61:0x014d, B:69:0x0161, B:71:0x016b, B:74:0x0173, B:76:0x0177, B:77:0x017c, B:109:0x0263, B:111:0x0269, B:112:0x0270, B:114:0x0274, B:117:0x0282, B:119:0x0288, B:121:0x028e, B:122:0x0295, B:126:0x02a5, B:176:0x0385, B:178:0x0396, B:180:0x039c, B:182:0x03a2, B:184:0x03aa, B:186:0x03ae, B:187:0x03b1, B:210:0x0431, B:213:0x0495, B:215:0x04a7, B:219:0x04be, B:221:0x04c4, B:223:0x04d0, B:224:0x04dc, B:226:0x04e4, B:228:0x04ec, B:241:0x052e, B:243:0x0568, B:247:0x05a4, B:249:0x05aa, B:257:0x05c9, B:250:0x05b0, B:252:0x05b8, B:254:0x05c0, B:255:0x05c4, B:244:0x0574, B:245:0x057b, B:231:0x04f4, B:233:0x04fe, B:235:0x0507, B:237:0x050e, B:240:0x0515, B:218:0x04ae, B:188:0x03c2, B:190:0x03d0, B:192:0x03e0, B:194:0x03e4, B:197:0x03ed, B:199:0x03f1, B:206:0x041c, B:208:0x0420, B:209:0x0423, B:204:0x040b, B:196:0x03e8, B:205:0x040f, B:246:0x057c, B:258:0x05cd), top: B:267:0x0007, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0574 A[Catch: all -> 0x0032, TryCatch #1 {, blocks: (B:4:0x0007, B:6:0x0021, B:11:0x0035, B:13:0x003e, B:15:0x0042, B:18:0x004f, B:20:0x0059, B:22:0x007f, B:24:0x0087, B:26:0x008d, B:27:0x00a0, B:29:0x00a6, B:31:0x00ac, B:33:0x00bd, B:34:0x00bf, B:37:0x00c7, B:39:0x00d8, B:41:0x00e1, B:43:0x00ea, B:45:0x00f7, B:46:0x0120, B:48:0x0126, B:50:0x012c, B:52:0x0135, B:55:0x013d, B:58:0x0145, B:65:0x0156, B:68:0x015e, B:61:0x014d, B:69:0x0161, B:71:0x016b, B:74:0x0173, B:76:0x0177, B:77:0x017c, B:109:0x0263, B:111:0x0269, B:112:0x0270, B:114:0x0274, B:117:0x0282, B:119:0x0288, B:121:0x028e, B:122:0x0295, B:126:0x02a5, B:176:0x0385, B:178:0x0396, B:180:0x039c, B:182:0x03a2, B:184:0x03aa, B:186:0x03ae, B:187:0x03b1, B:210:0x0431, B:213:0x0495, B:215:0x04a7, B:219:0x04be, B:221:0x04c4, B:223:0x04d0, B:224:0x04dc, B:226:0x04e4, B:228:0x04ec, B:241:0x052e, B:243:0x0568, B:247:0x05a4, B:249:0x05aa, B:257:0x05c9, B:250:0x05b0, B:252:0x05b8, B:254:0x05c0, B:255:0x05c4, B:244:0x0574, B:245:0x057b, B:231:0x04f4, B:233:0x04fe, B:235:0x0507, B:237:0x050e, B:240:0x0515, B:218:0x04ae, B:188:0x03c2, B:190:0x03d0, B:192:0x03e0, B:194:0x03e4, B:197:0x03ed, B:199:0x03f1, B:206:0x041c, B:208:0x0420, B:209:0x0423, B:204:0x040b, B:196:0x03e8, B:205:0x040f, B:246:0x057c, B:258:0x05cd), top: B:267:0x0007, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0320 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void pageDisAppear(java.lang.Object r26, com.p129ut.mini.UTTracker r27) {
        /*
            Method dump skipped, instructions count: 1503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p129ut.mini.UTPageHitHelper.pageDisAppear(java.lang.Object, com.ut.mini.UTTracker):void");
    }

    public void pageDisAppearByAuto(Activity activity) {
        if (this.mIsTurnOff) {
            return;
        }
        pageDisAppear(activity, UTAnalytics.getInstance().getDefaultTracker());
    }

    public void pageSwitchBackground() {
        UTPageStateObject uTPageStateObject;
        if (!this.mPageStateObjects.containsKey(this.mLastCacheKey) || (uTPageStateObject = this.mPageStateObjects.get(this.mLastCacheKey)) == null) {
            return;
        }
        uTPageStateObject.mIsSwitchBackground = true;
    }

    public String refreshUtParam(String str, String str2) {
        Map<String, Object> jsonToMap;
        Map<String, Object> jsonToMap2;
        try {
            if (!TextUtils.isEmpty(str) && (jsonToMap = parseJsonToMap(str)) != null && jsonToMap.size() >= 1) {
                if (!TextUtils.isEmpty(str2) && (jsonToMap2 = parseJsonToMap(str2)) != null && jsonToMap2.size() >= 1) {
                    jsonToMap2.putAll(jsonToMap);
                    return JSON.toJSONString(jsonToMap2);
                }
                return str;
            }
            return str2;
        } catch (Exception e11) {
            AbstractC17461k.m57049f("", e11);
            return "";
        }
    }

    public synchronized void setH5Called(Object obj) {
        if (obj != null) {
            UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
            if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null) {
                uTPageEventObject_getOrNewAUTPageEventObject.setH5Called();
            }
        }
    }

    public void setLastCacheKey(String str) {
        this.mLastCacheKey = str;
    }

    public void setLastCacheKeyScmUrl(String str) {
        this.mLastCacheKeyScmUrl = str;
    }

    public void setLastCacheKeySpmUrl(String str) {
        this.mLastCacheKeySpmUrl = str;
    }

    public void setLastCacheKeyUtParam(String str) {
        this.mLastCacheKeyUtParam = str;
    }

    public void setLastCacheKeyUtParamCnt(String str) {
        this.mLastCacheKeyUtParamCnt = str;
    }

    public synchronized void setPageStatusCode(Object obj, int i11) {
        if (obj == null) {
            return;
        }
        _getOrNewAUTPageEventObject(obj).setPageStatusCode(i11);
    }

    public synchronized void skipBack(Object obj) {
        if (obj == null) {
            return;
        }
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
        if (orNewUTPageStateObject != null) {
            orNewUTPageStateObject.mIsSkipBack = true;
        }
    }

    public synchronized void skipBackForever(Object obj, boolean z11) {
        if (obj == null) {
            return;
        }
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
        if (orNewUTPageStateObject != null) {
            orNewUTPageStateObject.mIsSkipBackForever = z11;
        }
    }

    public synchronized void skipNextPageBack() {
        this.mNextPageSkipBack = true;
    }

    public synchronized void skipPage(Object obj) {
        if (obj == null) {
            return;
        }
        _getOrNewAUTPageEventObject(obj).setToSkipPage();
    }

    @Deprecated
    public synchronized void turnOffAutoPageTrack() {
        this.mIsTurnOff = true;
    }

    public synchronized void updateNextPageProperties(Map<String, String> map) {
        if (map != null) {
            try {
                Map<String, String> map2 = this.mNextPageProperties;
                if (map2 == null) {
                    this.mNextPageProperties = new HashMap(map);
                } else {
                    map2.putAll(map);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized void updateNextPageUtparam(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String str2 = "";
                Map<String, String> map = this.mNextPageProperties;
                if (map != null) {
                    str2 = map.get(UTPARAM_URL);
                } else {
                    this.mNextPageProperties = new HashMap();
                }
                String strRefreshUtParam = refreshUtParam(str, str2);
                if (!TextUtils.isEmpty(strRefreshUtParam)) {
                    HashMap map2 = new HashMap();
                    map2.put(UTPARAM_URL, strRefreshUtParam);
                    this.mNextPageProperties.putAll(map2);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void updateNextPageUtparamCnt(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String str2 = "";
                Map<String, String> map = this.mNextPageProperties;
                if (map != null) {
                    str2 = map.get(UTPARAM_CNT);
                } else {
                    this.mNextPageProperties = new HashMap();
                }
                String strRefreshUtParam = refreshUtParam(str, str2);
                if (!TextUtils.isEmpty(strRefreshUtParam)) {
                    HashMap map2 = new HashMap();
                    map2.put(UTPARAM_CNT, strRefreshUtParam);
                    this.mNextPageProperties.putAll(map2);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void updatePageName(Object obj, String str) {
        if (obj != null) {
            if (!AbstractC17472v.m57098f(str)) {
                _getOrNewAUTPageEventObject(obj).setPageName(str);
                this.mCurPage = str;
            }
        }
    }

    @Deprecated
    public synchronized void updatePageProperties(Map<String, String> map) {
        if (map != null) {
            this.mPageProperties.putAll(map);
        }
    }

    public synchronized void updatePageStatus(Object obj, UTPageStatus uTPageStatus) {
        if (obj == null) {
            return;
        }
        _getOrNewAUTPageEventObject(obj).setPageStatus(uTPageStatus);
    }

    public synchronized void updatePageUrl(Object obj, Uri uri) {
        if (obj == null) {
            return;
        }
        _getOrNewAUTPageEventObject(obj).setPageUrl(uri);
    }

    public synchronized void updatePageUtparam(Object obj, String str) {
        if (obj != null) {
            try {
                if (!AbstractC17472v.m57098f(str)) {
                    Map<String, String> pageProperties = getPageProperties(obj);
                    String strRefreshUtParam = refreshUtParam(str, pageProperties != null ? pageProperties.get(UTPARAM_CNT) : "");
                    if (!TextUtils.isEmpty(strRefreshUtParam)) {
                        HashMap map = new HashMap();
                        map.put(UTPARAM_CNT, strRefreshUtParam);
                        updatePageProperties(obj, map);
                    }
                }
            } finally {
            }
        }
    }

    public synchronized void pageAppear(Object obj, String str, boolean z11) {
        UTPageStateObject orNewUTPageStateObject;
        UTPageStateObject orNewUTPageStateObject2;
        AbstractC17461k.m57049f(TAG, "pageAppear aPageObject", obj, "aCustomPageName", str, "aIsDonotSkipFlag", Boolean.valueOf(z11));
        if (!UTAnalytics.getInstance().isInit()) {
            AbstractC17461k.m57052i(TAG, "pageAppear", "Please initialize UT_Analytics first");
            return;
        }
        UTPvidHelper.pageAppear();
        UTTrackerListenerMgr.getInstance().pageAppear(UTAnalytics.getInstance().getDefaultTracker(), obj, str, z11);
        if (obj != null) {
            String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(obj);
            if (str_getPageEventObjectCacheKey != null && str_getPageEventObjectCacheKey.equals(this.mCurrentPageCacheKey)) {
                return;
            }
            if (this.mCurrentPageCacheKey != null) {
                AbstractC17461k.m57052i("lost 2001", "Last page requires leave(" + this.mCurrentPageCacheKey + ").");
            }
            UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
            if (!z11 && uTPageEventObject_getOrNewAUTPageEventObject.isSkipPage()) {
                AbstractC17461k.m57056m("skip page[pageAppear]", "page name:" + obj.getClass().getSimpleName());
                return;
            }
            disPathcherPageChangerEvent(0, obj);
            UTOperationStack.getInstance().addAction("pageAppear:" + obj.getClass().getSimpleName());
            String h5Url = UTVariables.getInstance().getH5Url();
            if (h5Url != null) {
                UTVariables.getInstance().setBackupH5Url(h5Url);
                try {
                    Uri uri = Uri.parse(h5Url);
                    String queryParameter = uri.getQueryParameter("spm");
                    String queryParameter2 = uri.getQueryParameter("scm");
                    this.mPageProperties.put("spm", queryParameter);
                    this.mPageProperties.put("scm", queryParameter2);
                } catch (Throwable th2) {
                    AbstractC17461k.m57049f("", th2);
                }
                UTVariables.getInstance().setH5Url(null);
            }
            String str_getPageName = _getPageName(obj);
            if (UTExtendSwitch.bJTrackExtend) {
                try {
                    String pageName = JTrackExtend.getPageName(obj.getClass().getSimpleName());
                    if (!TextUtils.isEmpty(pageName)) {
                        if (pageName.toLowerCase().endsWith("activity")) {
                            pageName = pageName.substring(0, pageName.length() - 8);
                        }
                        AbstractC17461k.m57056m("JTrack", "getPageName:" + pageName);
                        str_getPageName = pageName;
                    }
                } catch (Throwable unused) {
                }
            }
            if (AbstractC17472v.m57098f(str)) {
                str = str_getPageName;
            }
            if (!AbstractC17472v.m57098f(uTPageEventObject_getOrNewAUTPageEventObject.getPageName())) {
                str = uTPageEventObject_getOrNewAUTPageEventObject.getPageName();
            }
            this.mCurPage = str;
            uTPageEventObject_getOrNewAUTPageEventObject.setPageName(str);
            uTPageEventObject_getOrNewAUTPageEventObject.setPageAppearTimestamp(System.currentTimeMillis());
            uTPageEventObject_getOrNewAUTPageEventObject.setPageStayTimstamp(SystemClock.elapsedRealtime());
            uTPageEventObject_getOrNewAUTPageEventObject.setRefPage(UTVariables.getInstance().getRefPage());
            uTPageEventObject_getOrNewAUTPageEventObject.setPageAppearCalled();
            Map<String, String> map = this.mNextPageProperties;
            if (map != null) {
                this.mBackupNextPageProperties = map;
                uTPageEventObject_getOrNewAUTPageEventObject.setNextPageProperties(map);
                Map<String, String> pageProperties = uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties();
                if (pageProperties == null) {
                    uTPageEventObject_getOrNewAUTPageEventObject.setPageProperties(this.mNextPageProperties);
                } else {
                    HashMap map2 = new HashMap();
                    map2.putAll(pageProperties);
                    map2.putAll(this.mNextPageProperties);
                    uTPageEventObject_getOrNewAUTPageEventObject.setPageProperties(map2);
                }
            }
            this.mNextPageProperties = null;
            this.mCurrentPageCacheKey = _getPageEventObjectCacheKey(obj);
            if (this.mNextPageSkipBack && (orNewUTPageStateObject2 = getOrNewUTPageStateObject(obj)) != null) {
                orNewUTPageStateObject2.mIsSkipBack = true;
                this.mNextPageSkipBack = false;
            }
            _clearUTPageEventObjectCache(uTPageEventObject_getOrNewAUTPageEventObject);
            _putUTPageEventObjectToCache(_getPageEventObjectCacheKey(obj), uTPageEventObject_getOrNewAUTPageEventObject);
            if (z11 && uTPageEventObject_getOrNewAUTPageEventObject.isSkipPage() && (orNewUTPageStateObject = getOrNewUTPageStateObject(obj)) != null) {
                orNewUTPageStateObject.mIsFrame = true;
            }
        } else {
            AbstractC17461k.m57052i("pageAppear", "The page object should not be null");
        }
    }

    public synchronized void updatePageProperties(Object obj, Map<String, String> map) {
        if (obj != null && map != null) {
            try {
                if (map.size() != 0) {
                    HashMap map2 = new HashMap();
                    map2.putAll(map);
                    UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
                    Map<String, String> pageProperties = uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties();
                    if (pageProperties == null) {
                        uTPageEventObject_getOrNewAUTPageEventObject.setPageProperties(map2);
                    } else {
                        HashMap map3 = new HashMap();
                        map3.putAll(pageProperties);
                        map3.putAll(map2);
                        uTPageEventObject_getOrNewAUTPageEventObject.setPageProperties(map3);
                    }
                    return;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AbstractC17461k.m57052i("", "failed to update project properties");
    }

    public synchronized void pageAppear(Object obj, String str) {
        pageAppear(obj, str, false);
    }

    @Deprecated
    public synchronized void pageDisAppear(Object obj) {
        pageDisAppear(obj, UTAnalytics.getInstance().getDefaultTracker());
    }
}
