package com.taobao.orange;

import android.content.Context;
import android.content.IntentFilter;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import com.p118ta.utdid2.device.UTDevice;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import com.taobao.orange.accssupport.OrangeAccsService;
import com.taobao.orange.aidl.OrangeConfigListenerStub;
import com.taobao.orange.aidl.ParcelableConfigListener;
import com.taobao.orange.cache.ConfigCache;
import com.taobao.orange.cache.IndexCache;
import com.taobao.orange.candidate.MultiAnalyze;
import com.taobao.orange.inner.OInitListener;
import com.taobao.orange.model.CandidateDO;
import com.taobao.orange.model.ConfigAckDO;
import com.taobao.orange.model.ConfigDO;
import com.taobao.orange.model.CustomConfigDO;
import com.taobao.orange.model.IndexAckDO;
import com.taobao.orange.model.IndexDO;
import com.taobao.orange.model.NameSpaceDO;
import com.taobao.orange.receiver.OrangeReceiver;
import com.taobao.orange.sync.BaseAuthRequest;
import com.taobao.orange.sync.BaseCdnRequest;
import com.taobao.orange.sync.BaseRequest;
import com.taobao.orange.sync.IndexUpdateHandler;
import com.taobao.orange.sync.NetworkInterceptor;
import com.taobao.orange.util.FileUtil;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeMonitor;
import com.taobao.orange.util.OrangeMonitorData;
import com.taobao.orange.util.OrangeUtils;
import com.taobao.orange.util.ReportAckUtils;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import p052c6.AbstractC3616c;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class ConfigCenter {
    static final int BASE_ACKDELAY_INTERVAL = 10;
    private static final long FAIL_LOAD_INDEX_UPD_INTERVAL = 180000;
    private static final long FAIL_LOAD_INDEX_UPD_NUM = 10;
    private static final long MAX_LISTENER_NUM = 10;
    static final String TAG = "ConfigCenter";
    private static volatile long failLastIndexUpdTime;
    static ConfigCenter mInstance = new ConfigCenter();
    public AtomicBoolean mIsOrangeInit = new AtomicBoolean(false);
    final Map<String, Long> mLoadingConfigMap = new ConcurrentHashMap();
    final Set<String> mFailRequestsSet = new HashSet();
    final Map<String, Set<ParcelableConfigListener>> mListeners = new HashMap();
    final Set<ParcelableConfigListener> mGlobalListeners = Collections.synchronizedSet(new HashSet());
    final ConcurrentLinkedQueue<NameSpaceDO> mConfigWaitingNetworkQueue = new ConcurrentLinkedQueue<>();
    volatile OInitListener mInitListener = null;
    public AtomicBoolean isAfterIdle = new AtomicBoolean(false);
    volatile boolean mIsFirstInstall = false;
    private AtomicInteger mRequestCount = new AtomicInteger(0);
    private Map<String, Long> mDowngradeConfigMap = new ConcurrentHashMap();
    Set<String> failCandidateSet = new HashSet();
    IndexCache mIndexCache = new IndexCache();
    ConfigCache mConfigCache = new ConfigCache();

    /* renamed from: com.taobao.orange.ConfigCenter$1 */
    public class RunnableC128951 implements Runnable {
        final /* synthetic */ OConfig val$config;
        final /* synthetic */ Context val$context;

        public RunnableC128951(Context context, OConfig oConfig) {
            this.val$context = context;
            this.val$config = oConfig;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConfigCenter.this) {
                try {
                    if (ConfigCenter.this.mIsOrangeInit.get()) {
                        OLog.m46636w(ConfigCenter.TAG, "already init", new Object[0]);
                    } else {
                        GlobalOrange.deviceId = UTDevice.getUtdid(this.val$context);
                        if (OLog.isPrintLog(2)) {
                            SimplePropertyPreFilter simplePropertyPreFilter = new SimplePropertyPreFilter(OConfig.class, new String[0]);
                            simplePropertyPreFilter.getExcludes().add("appSecret");
                            OLog.m46633i(ConfigCenter.TAG, "init start", Constants.KEY_SDK_VERSION, "1.5.5", "utdid", GlobalOrange.deviceId, "config", JSON.toJSONString(this.val$config, simplePropertyPreFilter, SerializerFeature.PrettyFormat, SerializerFeature.WriteMapNullValue, SerializerFeature.SortField));
                        }
                        GlobalOrange.context = this.val$context.getApplicationContext();
                        OConfig oConfig = this.val$config;
                        GlobalOrange.appKey = oConfig.appKey;
                        GlobalOrange.appVersion = oConfig.appVersion;
                        GlobalOrange.userId = oConfig.userId;
                        GlobalOrange.appSecret = oConfig.appSecret;
                        GlobalOrange.authCode = oConfig.authCode;
                        GlobalOrange.reportUpdateAck = oConfig.reportAck;
                        OConfig oConfig2 = this.val$config;
                        GlobalOrange.statUsedConfig = oConfig2.statUsedConfig;
                        GlobalOrange.indexUpdMode = OConstant.UPDMODE.valueOf(oConfig2.indexUpdateMode);
                        GlobalOrange.env = OConstant.ENV.valueOf(this.val$config.env);
                        GlobalOrange.randomDelayAckInterval = ConfigCenter.this.updateRandomDelayAckInterval(10L);
                        GlobalOrange.probeHosts.addAll(Arrays.asList(this.val$config.probeHosts));
                        OConfig oConfig3 = this.val$config;
                        GlobalOrange.dcHost = oConfig3.dcHost;
                        String[] strArr = oConfig3.dcVips;
                        if (strArr != null) {
                            GlobalOrange.dcVips.addAll(Arrays.asList(strArr));
                        }
                        OConfig oConfig4 = this.val$config;
                        GlobalOrange.ackHost = oConfig4.ackHost;
                        String[] strArr2 = oConfig4.ackVips;
                        if (strArr2 != null) {
                            GlobalOrange.ackVips.addAll(Arrays.asList(strArr2));
                        }
                        ConfigCenter.this.mListeners.put(OConstant.ORANGE, new HashSet<ParcelableConfigListener>() { // from class: com.taobao.orange.ConfigCenter.1.1
                            {
                                add(new ParcelableConfigListener.Stub() { // from class: com.taobao.orange.ConfigCenter.1.1.1
                                    @Override // com.taobao.orange.aidl.ParcelableConfigListener
                                    public void onConfigUpdate(String str, Map map) throws RemoteException {
                                        ConfigCenter.this.updateSystemConfig(map);
                                    }
                                });
                            }
                        });
                        MultiAnalyze.initBuildInCandidates();
                        ConfigCenter.this.loadCaches();
                        ConfigCenter.this.mIsFirstInstall = !new File(FileUtil.getOrangeConfigDir(), IndexCache.INDEX_STORE_NAME).exists();
                        OrangeMonitor.init();
                        try {
                            CopyOnWriteArrayList copyOnWriteArrayList = AbstractC3616c.f12429a;
                            AbstractC3616c.m15750a(new NetworkInterceptor());
                            OLog.m46633i(ConfigCenter.TAG, UCCore.LEGACY_EVENT_INIT, "add orange interceptor success to networksdk");
                        } catch (ClassNotFoundException e11) {
                            OLog.m46635w(ConfigCenter.TAG, UCCore.LEGACY_EVENT_INIT, e11, "add orange interceptor fail as not found networksdk");
                        }
                        ConfigCenter.this.mIsOrangeInit.set(true);
                        ConfigCenter.this.forceCheckUpdate();
                        OrangeAccsService.complete();
                        if (ConfigCenter.this.mInitListener != null) {
                            ConfigCenter.this.mInitListener.complete();
                        }
                        if (this.val$config.time >= 0) {
                            OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ConfigCenter.this.delayLoadConfig();
                                }
                            }, this.val$config.time);
                        }
                        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.1.3
                            @Override // java.lang.Runnable
                            public void run() {
                                OrangeMonitorData orangeMonitorData = new OrangeMonitorData();
                                orangeMonitorData.performance.bootType = ConfigCenter.this.mIsFirstInstall;
                                orangeMonitorData.performance.downgradeType = GlobalOrange.downgrade;
                                OrangeMonitorData.PerformanceStat performanceStat = orangeMonitorData.performance;
                                performanceStat.monitorType = 2;
                                performanceStat.requestCount = ConfigCenter.this.mRequestCount.get();
                                orangeMonitorData.performance.persistCount = FileUtil.persistCount.get();
                                orangeMonitorData.performance.restoreCount = FileUtil.restoreCount.get();
                                orangeMonitorData.performance.persistTime = FileUtil.persistTime.get();
                                orangeMonitorData.performance.restoreTime = FileUtil.restoreTime.get();
                                orangeMonitorData.performance.ioTime = FileUtil.ioTime.get();
                                OrangeMonitor.commitBootPerformanceInfo(orangeMonitorData);
                                OrangeMonitor.mPerformanceInfoRecordDone = true;
                            }
                        }, 90000L);
                        OLog.m46633i(ConfigCenter.TAG, "init completed", new Object[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private ConfigCenter() {
    }

    private void addFail(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.mFailRequestsSet) {
            try {
                if (this.mFailRequestsSet.add(str) && OLog.isPrintLog(2)) {
                    OLog.m46633i(TAG, "addFail", "namespace", str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private boolean checkLoading(String str, boolean z11) {
        if (this.mLoadingConfigMap.get(str) != null) {
            OLog.m46630d(TAG, "config", str, "is loading");
            return true;
        }
        if (z11) {
            this.mLoadingConfigMap.put(str, Long.valueOf(System.currentTimeMillis()));
        }
        return false;
    }

    private <T> T getConfigObj(String str) {
        if (TextUtils.isEmpty(str)) {
            OLog.m46632e(TAG, "getConfigObj error, namespace is empty", new Object[0]);
            return null;
        }
        if (OConstant.ORANGE.equals(str) || IndexCache.INDEX_STORE_NAME.equals(str)) {
            OLog.m46632e(TAG, "getConfigObj error, namespace is occupied by sdk", new Object[0]);
            return null;
        }
        T t11 = (T) this.mConfigCache.getConfigObj(str);
        if (t11 == null) {
            if (OLog.isPrintLog(0)) {
                OLog.m46634v(TAG, "getConfigObj", "namespace", str, "...null");
            }
            final NameSpaceDO nameSpace = this.mIndexCache.getNameSpace(str);
            if (nameSpace == null || !this.mIsOrangeInit.get()) {
                addFail(str);
            } else if (!checkLoading(str, false)) {
                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (OLog.isPrintLog(0)) {
                            OLog.m46630d(ConfigCenter.TAG, "getConfigObj force to load", "namespace", nameSpace.name);
                        }
                        ConfigCenter.this.loadConfigLazy(nameSpace);
                    }
                });
                return t11;
            }
        }
        return t11;
    }

    public static ConfigCenter getInstance() {
        return mInstance;
    }

    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    private boolean loadIndex(final IndexUpdateHandler.IndexUpdateInfo indexUpdateInfo) {
        BaseRequest baseRequest;
        IndexDO indexDOSyncRequest;
        String str;
        ?? r19;
        boolean z11;
        if (indexUpdateInfo == null || !indexUpdateInfo.checkValid()) {
            OLog.m46632e(TAG, "updateIndex param is null", new Object[0]);
            return false;
        }
        if (!TextUtils.isEmpty(this.mIndexCache.getIndex().md5) && this.mIndexCache.getIndex().md5.equals(indexUpdateInfo.md5)) {
            OLog.m46636w(TAG, "loadIndex fail", "cdnMd5 is match");
            return false;
        }
        if (GlobalOrange.indexContinueFailsNum.get() >= 10) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (failLastIndexUpdTime == 0) {
                failLastIndexUpdTime = jCurrentTimeMillis;
                if (OLog.isPrintLog(3)) {
                    OLog.m46636w(TAG, "updateIndex continuous fail numbers exceed 10", new Object[0]);
                }
                return false;
            }
            if (jCurrentTimeMillis - failLastIndexUpdTime <= FAIL_LOAD_INDEX_UPD_INTERVAL) {
                return false;
            }
            GlobalOrange.indexContinueFailsNum.set(0);
            failLastIndexUpdTime = 0L;
            if (OLog.isPrintLog(3)) {
                OLog.m46636w(TAG, "updateIndex continuous fail already wait 100s", new Object[0]);
            }
        }
        GlobalOrange.indexContinueFailsNum.incrementAndGet();
        if (OLog.isPrintLog(2)) {
            OLog.m46633i(TAG, "loadIndex start", "cdn", indexUpdateInfo.cdn, "resource", indexUpdateInfo.resourceId, "md5", indexUpdateInfo.md5);
        }
        try {
            baseRequest = new BaseCdnRequest<IndexDO>(GlobalOrange.schema + "://" + indexUpdateInfo.cdn + File.separator + indexUpdateInfo.resourceId, indexUpdateInfo.md5) { // from class: com.taobao.orange.ConfigCenter.7
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.taobao.orange.sync.BaseCdnRequest
                public IndexDO parseResContent(String str2) {
                    return (IndexDO) JSON.parseObject(str2, IndexDO.class);
                }
            };
            indexDOSyncRequest = baseRequest.syncRequest();
            if (!OrangeMonitor.mPerformanceInfoRecordDone) {
                this.mRequestCount.incrementAndGet();
            }
            if (GlobalOrange.fallbackAvoid) {
                str = OConstant.MONITOR_PRIVATE_MODULE;
                r19 = 1;
                OrangeMonitor.commitCount(str, OConstant.POINT_FALLBACK_AVOID, indexUpdateInfo.resourceId, 1.0d);
            } else if (indexDOSyncRequest == null || !indexDOSyncRequest.checkValid()) {
                if (OLog.isPrintLog(0)) {
                    z11 = true;
                    OLog.m46634v(TAG, "loadIndex cdnReq fail downgrade to authReq", "code", baseRequest.getCode(), "msg", baseRequest.getMessage());
                } else {
                    z11 = true;
                }
                String str2 = indexUpdateInfo.md5;
                String str3 = OConstant.REQTYPE_DOWNLOAD_RESOURCE;
                str = OConstant.MONITOR_PRIVATE_MODULE;
                BaseRequest baseRequest2 = new BaseAuthRequest<IndexDO>(str2, false, str3) { // from class: com.taobao.orange.ConfigCenter.8
                    @Override // com.taobao.orange.sync.BaseAuthRequest
                    public Map<String, String> getReqParams() {
                        HashMap map = new HashMap();
                        map.put("resourceId", indexUpdateInfo.resourceId);
                        return map;
                    }

                    @Override // com.taobao.orange.sync.BaseAuthRequest
                    public String getReqPostBody() {
                        return null;
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.taobao.orange.sync.BaseAuthRequest
                    public IndexDO parseResContent(String str4) {
                        return (IndexDO) JSON.parseObject(str4, IndexDO.class);
                    }
                };
                baseRequest = baseRequest2;
                indexDOSyncRequest = (IndexDO) baseRequest2.syncRequest();
                r19 = z11;
            } else {
                str = OConstant.MONITOR_PRIVATE_MODULE;
                r19 = 1;
            }
        } catch (Throwable th2) {
            OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_INDEX_RATE, indexUpdateInfo.resourceId, "0", th2.getMessage());
            OLog.m46631e(TAG, "loadIndex fail", th2, new Object[0]);
        }
        if (indexDOSyncRequest == null || !indexDOSyncRequest.checkValid()) {
            if (!"-200".equals(baseRequest.getCode())) {
                if (indexDOSyncRequest != null && !indexDOSyncRequest.checkValid()) {
                    baseRequest.setCode(-5);
                    baseRequest.setMessage("index is invaild");
                }
                OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_INDEX_RATE, indexUpdateInfo.resourceId, baseRequest.getCode(), baseRequest.getMessage());
            }
            OLog.m46632e(TAG, "loadIndex fail", "code", baseRequest.getCode(), "msg", baseRequest.getMessage());
            return false;
        }
        GlobalOrange.indexContinueFailsNum.set(0);
        if (indexDOSyncRequest.f38552id.equals(this.mIndexCache.getIndex().f38552id) || indexDOSyncRequest.version.equals(this.mIndexCache.getIndex().version)) {
            OLog.m46636w(TAG, "loadIndex fail", "id or version is match");
            return false;
        }
        indexDOSyncRequest.md5 = indexUpdateInfo.md5;
        List<String> listCache = this.mIndexCache.cache(indexDOSyncRequest);
        OrangeMonitor.commitSuccess(OConstant.MONITOR_MODULE, OConstant.POINT_INDEX_RATE, indexUpdateInfo.resourceId);
        OrangeMonitor.commitIndexUpdateMonitor(indexDOSyncRequest.appIndexVersion, indexDOSyncRequest.baseVersion, GlobalOrange.indexResponseHeader);
        if (OLog.isPrintLog(r19)) {
            String indexDO = OrangeUtils.formatIndexDO(indexDOSyncRequest);
            Object[] objArr = new Object[2];
            objArr[0] = "indexDO";
            objArr[r19] = indexDO;
            OLog.m46630d(TAG, "loadIndex success", objArr);
        }
        try {
            ReportAckUtils.reportIndexAck(new IndexAckDO(indexDOSyncRequest.f38552id, OrangeUtils.getCurFormatTime(), indexUpdateInfo.md5));
        } catch (Exception e11) {
            OLog.m46635w(TAG, "loadIndex", e11, new Object[0]);
        }
        if (listCache.size() > 0) {
            if (OLog.isPrintLog(2)) {
                Object[] objArr2 = new Object[2];
                objArr2[0] = "removeNamespaces";
                objArr2[r19] = listCache;
                OLog.m46633i(TAG, "loadIndex remove diff namespace", objArr2);
            }
            for (String str4 : listCache) {
                OrangeMonitor.commitCount(str, OConstant.POINT_CONFIG_REMOVE_COUNTS, str4, 1.0d);
                this.mConfigCache.remove(str4);
            }
        }
        return r19;
    }

    private void removeLoading(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mLoadingConfigMap.remove(str);
    }

    public void addFails(String[] strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        synchronized (this.mFailRequestsSet) {
            try {
                if (this.mFailRequestsSet.addAll(arrayList) && OLog.isPrintLog(2)) {
                    OLog.m46633i(TAG, "addFails", "namespaces", arrayList);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean addGlobalListener(OConfigListener oConfigListener) {
        if (oConfigListener != null) {
            return this.mGlobalListeners.add(new OrangeConfigListenerStub(oConfigListener));
        }
        return false;
    }

    public void delayLoadConfig() {
        OLog.m46630d(TAG, "delayLoadConfig", new Object[0]);
        if (!this.mIsOrangeInit.get()) {
            this.isAfterIdle.compareAndSet(false, true);
            OLog.m46636w(TAG, "delayLoadConfig fail as not finish orange init", new Object[0]);
            return;
        }
        if (this.isAfterIdle.compareAndSet(false, true)) {
            OrangeMonitorData orangeMonitorData = new OrangeMonitorData();
            orangeMonitorData.performance.bootType = this.mIsFirstInstall;
            orangeMonitorData.performance.downgradeType = GlobalOrange.downgrade;
            OrangeMonitorData.PerformanceStat performanceStat = orangeMonitorData.performance;
            performanceStat.monitorType = 0;
            performanceStat.requestCount = this.mRequestCount.get();
            orangeMonitorData.performance.persistCount = FileUtil.persistCount.get();
            orangeMonitorData.performance.restoreCount = FileUtil.restoreCount.get();
            orangeMonitorData.performance.persistTime = FileUtil.persistTime.get();
            orangeMonitorData.performance.restoreTime = FileUtil.restoreTime.get();
            orangeMonitorData.performance.ioTime = FileUtil.ioTime.get();
            if (getConfigWaitingNetworkQueue() != null) {
                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.10
                    @Override // java.lang.Runnable
                    public void run() {
                        HashSet<NameSpaceDO> hashSet = new HashSet();
                        while (!ConfigCenter.this.getConfigWaitingNetworkQueue().isEmpty()) {
                            NameSpaceDO nameSpaceDOPoll = ConfigCenter.this.getConfigWaitingNetworkQueue().poll();
                            if (nameSpaceDOPoll != null) {
                                hashSet.add(nameSpaceDOPoll);
                            }
                        }
                        for (NameSpaceDO nameSpaceDO : hashSet) {
                            if (nameSpaceDO != null) {
                                if (OLog.isPrintLog(0)) {
                                    OLog.m46630d(ConfigCenter.TAG, "idle load config", "namespace", nameSpaceDO.name);
                                }
                                ConfigCenter.this.loadConfig(nameSpaceDO);
                            }
                        }
                    }
                });
            }
            Iterator<String> it = getConfigCache().getConfigMap().keySet().iterator();
            while (it.hasNext()) {
                final ConfigDO configDO = getConfigCache().getConfigMap().get(it.next());
                if (configDO != null && !configDO.persisted) {
                    OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.ConfigCenter.11
                        @Override // java.lang.Runnable
                        public void run() {
                            if (OLog.isPrintLog(0)) {
                                OLog.m46630d(ConfigCenter.TAG, "idle persist config", "namespace", configDO.name);
                            }
                            ConfigDO configDO2 = configDO;
                            configDO2.persisted = true;
                            FileUtil.persistObject(configDO2, configDO2.name);
                        }
                    });
                }
            }
            OrangeMonitor.commitBootPerformanceInfo(orangeMonitorData);
        }
    }

    public void forceCheckUpdate() {
        if (!this.mIsOrangeInit.get()) {
            OLog.m46636w(TAG, "forceCheckUpdate fail as not finish orange init", new Object[0]);
        } else if (GlobalOrange.indexUpdMode == OConstant.UPDMODE.O_XMD) {
            OLog.m46636w(TAG, "forceCheckUpdate fail as not allow in O_XMD mode", new Object[0]);
        } else {
            OLog.m46633i(TAG, "forceCheckUpdate start", new Object[0]);
            IndexUpdateHandler.checkIndexUpdate(this.mIndexCache.getAppIndexVersion(), this.mIndexCache.getVersionIndexVersion());
        }
    }

    public JSONObject getAllConfigs() {
        try {
            return new JSONObject(JSON.toJSONString(OrangeUtils.sortMapByKey(this.mConfigCache.getConfigMap(), true)));
        } catch (Exception e11) {
            OLog.m46631e(TAG, "getAllConfigs", e11, new Object[0]);
            return null;
        }
    }

    public String getConfig(String str, String str2, String str3) {
        String str4;
        Map<String, String> configs = getConfigs(str);
        return (configs == null || (str4 = configs.get(str2)) == null) ? str3 : str4;
    }

    public ConfigCache getConfigCache() {
        return this.mConfigCache;
    }

    public ConcurrentLinkedQueue<NameSpaceDO> getConfigWaitingNetworkQueue() {
        return this.mConfigWaitingNetworkQueue;
    }

    public Map<String, String> getConfigs(String str) {
        try {
            return (Map) getConfigObj(str);
        } catch (Throwable th2) {
            OLog.m46635w(TAG, "getConfigs error", th2, "namespace", str);
            return null;
        }
    }

    public String getCustomConfig(String str, String str2) {
        try {
            String str3 = (String) getConfigObj(str);
            return str3 == null ? str2 : str3;
        } catch (Throwable th2) {
            OLog.m46635w(TAG, "getCustomConfig error", th2, "namespace", str);
            return str2;
        }
    }

    public JSONObject getIndex() {
        try {
            IndexDO indexDO = new IndexDO(this.mIndexCache.getIndex());
            Collections.sort(indexDO.mergedNamespaces, new Comparator<NameSpaceDO>() { // from class: com.taobao.orange.ConfigCenter.12
                @Override // java.util.Comparator
                public int compare(NameSpaceDO nameSpaceDO, NameSpaceDO nameSpaceDO2) {
                    return nameSpaceDO.name.compareTo(nameSpaceDO2.name);
                }
            });
            return new JSONObject(JSON.toJSONString(indexDO));
        } catch (Exception e11) {
            OLog.m46631e(TAG, "getIndex", e11, new Object[0]);
            return null;
        }
    }

    public JSONObject getIndexAndConfigs() {
        try {
            HashMap map = new HashMap();
            map.put("index", getIndex());
            map.put("config", getAllConfigs());
            return new JSONObject(map);
        } catch (Exception e11) {
            OLog.m46631e(TAG, "getIndexAndConfigs", e11, new Object[0]);
            return null;
        }
    }

    public void init(Context context, OConfig oConfig) {
        if (context == null || TextUtils.isEmpty(oConfig.appKey) || TextUtils.isEmpty(oConfig.appVersion)) {
            OLog.m46632e(TAG, "init start", "input param error");
        } else {
            OThreadFactory.execute(new RunnableC128951(context, oConfig));
        }
    }

    public void loadCaches() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            OLog.m46633i(TAG, "loadCaches", "start index");
            this.mIndexCache.load();
            Set<NameSpaceDO> allNameSpaces = this.mIndexCache.getAllNameSpaces();
            OLog.m46633i(TAG, "loadCaches", "start restore configs", Integer.valueOf(allNameSpaces.size()));
            Set<NameSpaceDO> setLoad = this.mConfigCache.load(allNameSpaces);
            OLog.m46633i(TAG, "loadCaches", "finish restore configs", Integer.valueOf(allNameSpaces.size()), "cost(ms)", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            if (setLoad != null && !setLoad.isEmpty()) {
                OLog.m46633i(TAG, "loadCaches", "start load notMatchNamespaces", Integer.valueOf(setLoad.size()));
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                for (NameSpaceDO nameSpaceDO : setLoad) {
                    OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_CONFIG_NOTMATCH_COUNTS, nameSpaceDO.name, 1.0d);
                    loadConfig(nameSpaceDO);
                    jCurrentTimeMillis2 = jCurrentTimeMillis2;
                }
                OLog.m46633i(TAG, "loadCaches", "finish load notMatchNamespaces", Integer.valueOf(setLoad.size()), "cost(ms)", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            GlobalOrange.context.registerReceiver(new OrangeReceiver(), intentFilter);
        } catch (Throwable th2) {
            OLog.m46631e(TAG, "loadCaches", th2, new Object[0]);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            th2.printStackTrace(new PrintStream(byteArrayOutputStream));
            OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_EXCEPTION, "0", OConstant.CODE_POINT_EXP_LOAD_CACHE, byteArrayOutputStream.toString());
        }
    }

    public void loadConfig(final NameSpaceDO nameSpaceDO) {
        Class cls;
        int i11;
        String str;
        String str2;
        String str3;
        char c11;
        int i12;
        String str4;
        Object obj;
        char c12;
        if (nameSpaceDO == null) {
            OLog.m46632e(TAG, "loadConfig fail", "nameSpaceDO is null");
            return;
        }
        if (NameSpaceDO.TYPE_STANDARD.equals(nameSpaceDO.type)) {
            cls = ConfigDO.class;
        } else {
            if (!NameSpaceDO.TYPE_CUSTOM.equals(nameSpaceDO.type)) {
                OLog.m46632e(TAG, "loadConfig fail not support type", "namespace", nameSpaceDO.name, "type", nameSpaceDO.type);
                return;
            }
            cls = CustomConfigDO.class;
        }
        final Class cls2 = cls;
        if (checkLoading(nameSpaceDO.name, true)) {
            if (OLog.isPrintLog(3)) {
                OLog.m46636w(TAG, "loadConfig break as is loading", "namespace", nameSpaceDO.name);
                return;
            }
            return;
        }
        try {
            String cdnUrl = this.mIndexCache.getCdnUrl();
            if (TextUtils.isEmpty(cdnUrl)) {
                OLog.m46632e(TAG, "loadConfig fail", "cdnUrl is null");
                addFail(nameSpaceDO.name);
                removeLoading(nameSpaceDO.name);
                return;
            }
            if (OLog.isPrintLog(1)) {
                OLog.m46630d(TAG, "loadConfig start", nameSpaceDO);
            }
            if (!nameSpaceDO.checkValid(this.mConfigCache.getConfigMap().get(nameSpaceDO.name))) {
                removeFail(nameSpaceDO.name);
                removeLoading(nameSpaceDO.name);
                return;
            }
            CandidateDO candidateDO = nameSpaceDO.curCandidateDO;
            if (candidateDO != null) {
                str = candidateDO.resourceId;
                str2 = candidateDO.md5;
                str3 = candidateDO.version;
            } else {
                str = nameSpaceDO.resourceId;
                str2 = nameSpaceDO.md5;
                str3 = nameSpaceDO.version;
            }
            if (OLog.isPrintLog(0)) {
                i11 = 0;
                try {
                    c11 = 3;
                    i12 = 2;
                    try {
                        OLog.m46634v(TAG, "loadConfig check", "config", nameSpaceDO.name, "version", str3);
                    } catch (Throwable th2) {
                        th = th2;
                        addFail(nameSpaceDO.name);
                        removeLoading(nameSpaceDO.name);
                        OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_CFG_RATE, nameSpaceDO.name, "0", th.getMessage());
                        String str5 = nameSpaceDO.name;
                        Object[] objArr = new Object[2];
                        objArr[i11] = "namespace";
                        objArr[1] = str5;
                        OLog.m46631e(TAG, "loadConfig fail", th, objArr);
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    addFail(nameSpaceDO.name);
                    removeLoading(nameSpaceDO.name);
                    OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_CFG_RATE, nameSpaceDO.name, "0", th.getMessage());
                    String str52 = nameSpaceDO.name;
                    Object[] objArr2 = new Object[2];
                    objArr2[i11] = "namespace";
                    objArr2[1] = str52;
                    OLog.m46631e(TAG, "loadConfig fail", th, objArr2);
                    return;
                }
            } else {
                i11 = 0;
                c11 = 3;
                i12 = 2;
            }
            BaseRequest baseRequest = new BaseCdnRequest<ConfigDO>(cdnUrl + File.separator + str, str2) { // from class: com.taobao.orange.ConfigCenter.3
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.taobao.orange.sync.BaseCdnRequest
                public ConfigDO parseResContent(String str6) {
                    return (ConfigDO) JSON.parseObject(str6, cls2);
                }
            };
            ConfigDO configDOSyncRequest = baseRequest.syncRequest();
            if (!OrangeMonitor.mPerformanceInfoRecordDone) {
                this.mRequestCount.incrementAndGet();
            }
            if (GlobalOrange.fallbackAvoid) {
                str4 = str3;
                obj = "code";
                c12 = 4;
                OrangeMonitor.commitCount(OConstant.MONITOR_PRIVATE_MODULE, OConstant.POINT_FALLBACK_AVOID, nameSpaceDO.name, 1.0d);
            } else {
                if (configDOSyncRequest == null || !configDOSyncRequest.checkValid()) {
                    if (OLog.isPrintLog(i11)) {
                        String code = baseRequest.getCode();
                        String message = baseRequest.getMessage();
                        Object[] objArr3 = new Object[4];
                        objArr3[i11] = "code";
                        objArr3[1] = code;
                        objArr3[i12] = "msg";
                        objArr3[c11] = message;
                        OLog.m46634v(TAG, "loadConfig cdnReq fail downgrade to authReq", objArr3);
                    }
                    str4 = str3;
                    BaseRequest baseRequest2 = new BaseAuthRequest<ConfigDO>(nameSpaceDO.md5, false, OConstant.REQTYPE_DOWNLOAD_RESOURCE) { // from class: com.taobao.orange.ConfigCenter.4
                        @Override // com.taobao.orange.sync.BaseAuthRequest
                        public Map<String, String> getReqParams() {
                            HashMap map = new HashMap();
                            map.put("resourceId", nameSpaceDO.resourceId);
                            return map;
                        }

                        @Override // com.taobao.orange.sync.BaseAuthRequest
                        public String getReqPostBody() {
                            return null;
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // com.taobao.orange.sync.BaseAuthRequest
                        public ConfigDO parseResContent(String str6) {
                            return (ConfigDO) JSON.parseObject(str6, cls2);
                        }
                    };
                    baseRequest = baseRequest2;
                    configDOSyncRequest = (ConfigDO) baseRequest2.syncRequest();
                } else {
                    str4 = str3;
                }
                obj = "code";
                c12 = 4;
            }
            if (configDOSyncRequest != null && configDOSyncRequest.checkValid() && configDOSyncRequest.version.equals(str4) && configDOSyncRequest.name.equals(nameSpaceDO.name)) {
                removeFail(nameSpaceDO.name);
                removeLoading(nameSpaceDO.name);
                OrangeMonitor.commitSuccess(OConstant.MONITOR_MODULE, OConstant.POINT_CFG_RATE, nameSpaceDO.name);
                OrangeMonitor.commitConfigMonitor(OConstant.POINT_CONFIG_UPDATE, nameSpaceDO.name, str4);
                configDOSyncRequest.candidate = nameSpaceDO.curCandidateDO;
                this.mConfigCache.cache(configDOSyncRequest);
                if (OLog.isPrintLog(i12)) {
                    Object[] objArr4 = new Object[1];
                    objArr4[i11] = configDOSyncRequest;
                    OLog.m46633i(TAG, "loadConfig success", objArr4);
                }
                try {
                    ReportAckUtils.reportConfigAck(new ConfigAckDO(configDOSyncRequest.name, configDOSyncRequest.f38551id, OrangeUtils.getCurFormatTime(), configDOSyncRequest.version));
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            addFail(nameSpaceDO.name);
            removeLoading(nameSpaceDO.name);
            if (!"-200".equals(baseRequest.getCode())) {
                if (configDOSyncRequest != null && !configDOSyncRequest.checkValid()) {
                    baseRequest.setCode(-5);
                    baseRequest.setMessage("config is invaild");
                }
                OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, OConstant.POINT_CFG_RATE, nameSpaceDO.name, baseRequest.getCode(), baseRequest.getMessage());
            }
            String str6 = nameSpaceDO.name;
            String code2 = baseRequest.getCode();
            String message2 = baseRequest.getMessage();
            Object[] objArr5 = new Object[6];
            objArr5[i11] = "namespace";
            objArr5[1] = str6;
            objArr5[i12] = obj;
            objArr5[c11] = code2;
            objArr5[c12] = "msg";
            objArr5[5] = message2;
            OLog.m46632e(TAG, "loadConfig fail", objArr5);
        } catch (Throwable th4) {
            th = th4;
            i11 = 0;
        }
    }

    public void loadConfigLazy(NameSpaceDO nameSpaceDO) {
        if (nameSpaceDO == null) {
            OLog.m46632e(TAG, "loadConfigLazy fail", "nameSpaceDO is null");
            return;
        }
        if (OConstant.ORANGE.equals(nameSpaceDO.name)) {
            loadConfig(nameSpaceDO);
            return;
        }
        if (GlobalOrange.downgrade > 0) {
            OLog.m46636w(TAG, "loadConfigLazy downgrade, back to old strategy", nameSpaceDO.name, nameSpaceDO.loadLevel, Integer.valueOf(GlobalOrange.downgrade));
            loadConfig(nameSpaceDO);
            if (OrangeMonitor.mAppMonitorValid && this.mDowngradeConfigMap.get(nameSpaceDO.name) == null) {
                this.mDowngradeConfigMap.put(nameSpaceDO.name, Long.valueOf(System.currentTimeMillis()));
                OrangeMonitor.commitCount(OConstant.MONITOR_MODULE, OConstant.POINT_DOWNGRADE, nameSpaceDO.name, 1.0d);
                return;
            }
            return;
        }
        OLog.m46630d(TAG, "loadConfigLazy", nameSpaceDO.name, nameSpaceDO.loadLevel, nameSpaceDO.highLazy);
        if (nameSpaceDO.highLazy.intValue() == 0 || !this.mIsFirstInstall) {
            loadConfig(nameSpaceDO);
        } else if (this.isAfterIdle.get()) {
            loadConfig(nameSpaceDO);
        } else {
            getConfigWaitingNetworkQueue().offer(nameSpaceDO);
            OLog.m46630d(TAG, "offer a namespace", nameSpaceDO.name, "to network queue");
        }
    }

    public void notifyListeners(String str, String str2, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("fromCache", String.valueOf(z11));
        map.put("configVersion", str2);
        if (!z11 && !this.mGlobalListeners.isEmpty()) {
            Iterator<ParcelableConfigListener> it = this.mGlobalListeners.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onConfigUpdate(str, map);
                } catch (Throwable th2) {
                    OLog.m46635w(TAG, "notifyGlobalListeners", th2, new Object[0]);
                }
            }
        }
        HashSet hashSet = new HashSet();
        synchronized (this.mListeners) {
            try {
                Set<ParcelableConfigListener> set = this.mListeners.get(str);
                if (set != null && set.size() > 0) {
                    hashSet.addAll(set);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (hashSet.size() > 0) {
            if (OLog.isPrintLog(1)) {
                OLog.m46630d(TAG, "notifyListeners ", "namespace", str, "args", map, "listenerSet.size", Integer.valueOf(hashSet.size()));
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                try {
                    ((ParcelableConfigListener) it2.next()).onConfigUpdate(str, map);
                } catch (Throwable th4) {
                    OLog.m46635w(TAG, "notifyListeners", th4, new Object[0]);
                }
            }
        }
    }

    public void registerListener(final String str, ParcelableConfigListener parcelableConfigListener, boolean z11) {
        if (TextUtils.isEmpty(str) || parcelableConfigListener == null) {
            return;
        }
        synchronized (this.mListeners) {
            try {
                Set<ParcelableConfigListener> setNewSetFromMap = this.mListeners.get(str);
                if (setNewSetFromMap == null) {
                    setNewSetFromMap = Collections.newSetFromMap(new LinkedHashMap<ParcelableConfigListener, Boolean>() { // from class: com.taobao.orange.ConfigCenter.5
                        @Override // java.util.LinkedHashMap
                        public boolean removeEldestEntry(Map.Entry<ParcelableConfigListener, Boolean> entry) {
                            return ((long) size()) > 10;
                        }
                    });
                    this.mListeners.put(str, setNewSetFromMap);
                }
                if (setNewSetFromMap.contains(parcelableConfigListener)) {
                    return;
                }
                if (z11) {
                    setNewSetFromMap.add(parcelableConfigListener);
                    if (OLog.isPrintLog(1)) {
                        OLog.m46630d(TAG, "registerListener append", "namespace", str, "size", Integer.valueOf(setNewSetFromMap.size()));
                    }
                } else {
                    if (OLog.isPrintLog(1)) {
                        OLog.m46630d(TAG, "registerListener cover", "namespace", str);
                    }
                    setNewSetFromMap.clear();
                    setNewSetFromMap.add(parcelableConfigListener);
                }
                ConfigDO configDO = this.mConfigCache.getConfigMap().get(str);
                if (configDO == null) {
                    IndexCache indexCache = this.mIndexCache;
                    if (indexCache == null || indexCache.getNameSpace(str) == null || !this.mIsOrangeInit.get()) {
                        addFail(str);
                        return;
                    } else {
                        if (checkLoading(str, false)) {
                            return;
                        }
                        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.6
                            @Override // java.lang.Runnable
                            public void run() {
                                ConfigCenter configCenter = ConfigCenter.this;
                                configCenter.loadConfigLazy(configCenter.mIndexCache.getNameSpace(str));
                            }
                        });
                        return;
                    }
                }
                String curVersion = configDO.getCurVersion();
                if (OLog.isPrintLog(0)) {
                    OLog.m46634v(TAG, "registerListener onConfigUpdate", "namespace", str, "version", curVersion);
                }
                try {
                    HashMap map = new HashMap();
                    map.put("fromCache", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                    map.put("configVersion", curVersion);
                    parcelableConfigListener.onConfigUpdate(str, map);
                } catch (Throwable th2) {
                    OLog.m46635w(TAG, "registerListener", th2, new Object[0]);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void rematchNamespace(final Set<String> set) {
        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.ConfigCenter.9
            @Override // java.lang.Runnable
            public void run() {
                Map<String, Set<String>> map;
                synchronized (ConfigCenter.this) {
                    try {
                        Set set2 = set;
                        if (set2 != null && !set2.isEmpty() && (map = ConfigCenter.this.mIndexCache.candidateNamespace) != null && !map.isEmpty()) {
                            set.addAll(ConfigCenter.this.failCandidateSet);
                            ConfigCenter.this.failCandidateSet.clear();
                            if (OLog.isPrintLog(1)) {
                                OLog.m46630d(ConfigCenter.TAG, "rematchNamespace", "<<<<<<<<<<<<<< START >>>>>>>>>>>>>>");
                            }
                            if (OLog.isPrintLog(1)) {
                                OLog.m46630d(ConfigCenter.TAG, "rematchNamespace", "candidateKeys", set);
                            }
                            HashSet<String> hashSet = new HashSet();
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                Set<String> set3 = ConfigCenter.this.mIndexCache.candidateNamespace.get((String) it.next());
                                if (set3 != null) {
                                    hashSet.addAll(set3);
                                }
                            }
                            if (OLog.isPrintLog(1)) {
                                OLog.m46630d(ConfigCenter.TAG, "rematchNamespace", "specialNamespaces", hashSet);
                            }
                            for (String str : hashSet) {
                                if (ConfigCenter.this.mConfigCache.getConfigMap().containsKey(str)) {
                                    ConfigCenter configCenter = ConfigCenter.this;
                                    configCenter.loadConfig(configCenter.mIndexCache.getNameSpace(str));
                                } else {
                                    OLog.m46636w(ConfigCenter.TAG, "rematchNamespace break as not used DEFAULT", "namespace", str);
                                }
                            }
                            if (OLog.isPrintLog(1)) {
                                OLog.m46630d(ConfigCenter.TAG, "rematchNamespace", "<<<<<<<<<<<<<< END >>>>>>>>>>>>>>");
                            }
                            return;
                        }
                        if (OLog.isPrintLog(3)) {
                            OLog.m46636w(ConfigCenter.TAG, "rematchNamespace fail", new Object[0]);
                        }
                        ConfigCenter.this.failCandidateSet.addAll(set);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
    }

    public void removeFail(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.mFailRequestsSet) {
            try {
                if (this.mFailRequestsSet.remove(str) && OLog.isPrintLog(2)) {
                    OLog.m46633i(TAG, "removeFail", "namespace", str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean removeGlobalListener(OConfigListener oConfigListener) {
        if (oConfigListener != null) {
            return this.mGlobalListeners.remove(new OrangeConfigListenerStub(oConfigListener));
        }
        return false;
    }

    public synchronized void retryFailRequests() {
        try {
            HashSet hashSet = new HashSet();
            synchronized (this.mFailRequestsSet) {
                try {
                    Iterator<String> it = this.mFailRequestsSet.iterator();
                    while (it.hasNext()) {
                        NameSpaceDO nameSpace = this.mIndexCache.getNameSpace(it.next());
                        if (nameSpace != null) {
                            hashSet.add(nameSpace);
                        }
                    }
                } finally {
                }
            }
            if (!hashSet.isEmpty()) {
                OLog.m46633i(TAG, "retryFailRequests", "start load retryNamespaces", Integer.valueOf(hashSet.size()));
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    loadConfig((NameSpaceDO) it2.next());
                }
                OLog.m46633i(TAG, "retryFailRequests", "finish load retryNamespaces", Integer.valueOf(hashSet.size()), "cost(ms)", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } else if (OLog.isPrintLog(1)) {
                OLog.m46630d(TAG, "retryFailRequests no any", new Object[0]);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Deprecated
    public void setGlobalListener(OConfigListener oConfigListener) {
        this.mGlobalListeners.add(new OrangeConfigListenerStub(oConfigListener));
    }

    public void setInitListener(OInitListener oInitListener) {
        this.mInitListener = oInitListener;
    }

    public void unregisterListener(String str, ParcelableConfigListener parcelableConfigListener) {
        if (TextUtils.isEmpty(str) || parcelableConfigListener == null) {
            return;
        }
        synchronized (this.mListeners) {
            try {
                Set<ParcelableConfigListener> set = this.mListeners.get(str);
                if (set != null && set.size() > 0 && set.remove(parcelableConfigListener) && OLog.isPrintLog(1)) {
                    OLog.m46630d(TAG, "unregisterListener", "namespace", str, "size", Integer.valueOf(set.size()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void unregisterListeners(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.mListeners) {
            this.mListeners.remove(str);
        }
    }

    public synchronized void updateIndex(IndexUpdateHandler.IndexUpdateInfo indexUpdateInfo) {
        if (!loadIndex(indexUpdateInfo)) {
            if (OLog.isPrintLog(0)) {
                OLog.m46634v(TAG, "updateIndex", "no need update or update fail index file");
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet((int) ((this.mConfigCache.getConfigMap().size() + this.mFailRequestsSet.size()) * 1.4d));
        hashSet.addAll(this.mConfigCache.getConfigMap().keySet());
        synchronized (this.mFailRequestsSet) {
            hashSet.addAll(this.mFailRequestsSet);
        }
        Set<NameSpaceDO> updateNameSpaces = this.mIndexCache.getUpdateNameSpaces(hashSet);
        OLog.m46633i(TAG, "updateIndex", "start load updateNameSpaces", Integer.valueOf(updateNameSpaces.size()));
        Iterator<NameSpaceDO> it = updateNameSpaces.iterator();
        while (it.hasNext()) {
            loadConfigLazy(it.next());
        }
        OLog.m46633i(TAG, "updateIndex", "finish load updateNameSpaces", Integer.valueOf(updateNameSpaces.size()), "cost(ms)", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public long updateRandomDelayAckInterval(long j11) {
        if (j11 == 0) {
            return 0L;
        }
        return OrangeUtils.hash(GlobalOrange.deviceId) % (j11 * 1000);
    }

    public void updateSystemConfig(Map map) {
        char c11;
        List array;
        List array2;
        JSONArray array3;
        try {
            Map map2 = (Map) this.mConfigCache.getConfigObj(OConstant.ORANGE);
            if (OLog.isPrintLog(2)) {
                try {
                    OLog.m46633i(TAG, "updateSystemConfig", "args", map, "orangeConfigs", map2);
                } catch (Throwable th2) {
                    th = th2;
                    OLog.m46631e(TAG, "updateSystemConfig", th, new Object[0]);
                    return;
                }
            }
            if (map2 == null || map2.isEmpty()) {
                return;
            }
            String str = (String) map2.get("indexDiff");
            if (TextUtils.isEmpty(str)) {
                c11 = 0;
            } else {
                GlobalOrange.indexDiff = Integer.parseInt(str);
                c11 = 0;
                OLog.m46633i(TAG, "updateSystemConfig", "indexDiff", Integer.valueOf(GlobalOrange.indexDiff));
            }
            String str2 = (String) map2.get(OConstant.SYSKEY_FALLBACK_AVOID);
            if (!TextUtils.isEmpty(str2)) {
                GlobalOrange.fallbackAvoid = Boolean.parseBoolean(str2);
                Boolean boolValueOf = Boolean.valueOf(GlobalOrange.fallbackAvoid);
                Object[] objArr = new Object[2];
                objArr[c11] = OConstant.SYSKEY_FALLBACK_AVOID;
                objArr[1] = boolValueOf;
                OLog.m46633i(TAG, "updateSystemConfig", objArr);
            }
            String str3 = (String) map2.get(OConstant.SYSKEY_REQ_RETRY_NUM);
            if (!TextUtils.isEmpty(str3)) {
                int i11 = Integer.parseInt(str3);
                if (i11 > 5) {
                    i11 = 5;
                }
                GlobalOrange.reqRetryNum = i11;
                Integer numValueOf = Integer.valueOf(GlobalOrange.reqRetryNum);
                Object[] objArr2 = new Object[2];
                objArr2[c11] = OConstant.SYSKEY_REQ_RETRY_NUM;
                objArr2[1] = numValueOf;
                OLog.m46633i(TAG, "updateSystemConfig", objArr2);
            }
            String str4 = (String) map2.get(OConstant.SYSKEY_REPORT_UPDACK);
            if (!TextUtils.isEmpty(str4)) {
                GlobalOrange.reportUpdateAck = Integer.parseInt(str4) == 1;
                Boolean boolValueOf2 = Boolean.valueOf(GlobalOrange.reportUpdateAck);
                Object[] objArr3 = new Object[2];
                objArr3[c11] = OConstant.SYSKEY_REPORT_UPDACK;
                objArr3[1] = boolValueOf2;
                OLog.m46633i(TAG, "updateSystemConfig", objArr3);
            }
            String str5 = (String) map2.get(OConstant.SYSKEY_DELAYACK_INTERVAL);
            if (!TextUtils.isEmpty(str5)) {
                long j11 = Long.parseLong(str5);
                Long lValueOf = Long.valueOf(j11);
                Object[] objArr4 = new Object[2];
                objArr4[c11] = OConstant.SYSKEY_DELAYACK_INTERVAL;
                objArr4[1] = lValueOf;
                OLog.m46633i(TAG, "updateSystemConfig", objArr4);
                if (j11 > 0) {
                    GlobalOrange.randomDelayAckInterval = updateRandomDelayAckInterval(j11);
                    Long lValueOf2 = Long.valueOf(GlobalOrange.randomDelayAckInterval);
                    Object[] objArr5 = new Object[2];
                    objArr5[c11] = "randomDelayAckInterval";
                    objArr5[1] = lValueOf2;
                    OLog.m46633i(TAG, "updateSystemConfig", objArr5);
                }
            }
            String str6 = (String) map2.get(OConstant.SYSKEY_INDEXUPD_MODE);
            if (!TextUtils.isEmpty(str6)) {
                GlobalOrange.indexUpdMode = OConstant.UPDMODE.valueOf(Integer.parseInt(str6));
                Object[] objArr6 = new Object[2];
                objArr6[c11] = "indexUpdMode";
                objArr6[1] = GlobalOrange.indexUpdMode;
                OLog.m46633i(TAG, "updateSystemConfig", objArr6);
            }
            String str7 = (String) map2.get(OConstant.SYSKEY_DOWNGRADE);
            if (!TextUtils.isEmpty(str7)) {
                if (Boolean.valueOf(str7).booleanValue()) {
                    GlobalOrange.downgrade = 2;
                }
                Integer numValueOf2 = Integer.valueOf(GlobalOrange.downgrade);
                Object[] objArr7 = new Object[2];
                objArr7[c11] = OConstant.SYSKEY_DOWNGRADE;
                objArr7[1] = numValueOf2;
                OLog.m46633i(TAG, "updateSystemConfig", objArr7);
            }
            String str8 = (String) map2.get(OConstant.SYSKEY_PROBE_HOSTS);
            if (!TextUtils.isEmpty(str8) && (array3 = JSON.parseArray(str8)) != null && array3.size() >= 0) {
                ArrayList arrayList = new ArrayList(array3.size());
                for (int i12 = 0; i12 < array3.size(); i12++) {
                    String string = array3.getJSONObject(i12).getString(Constants.KEY_HOST);
                    if (!TextUtils.isEmpty(string)) {
                        arrayList.add(string);
                    }
                }
                if (arrayList.size() > 0) {
                    GlobalOrange.probeHosts.clear();
                    GlobalOrange.probeHosts.addAll(arrayList);
                    Object[] objArr8 = new Object[2];
                    objArr8[c11] = "probeHosts";
                    objArr8[1] = GlobalOrange.probeHosts;
                    OLog.m46633i(TAG, "updateSystemConfig", objArr8);
                }
            }
            String str9 = (String) map2.get(OConstant.SYSKEY_DCVIPS);
            if (!TextUtils.isEmpty(str9) && (array2 = JSON.parseArray(str9, String.class)) != null && array2.size() > 0) {
                GlobalOrange.dcVips.clear();
                GlobalOrange.dcVips.addAll(array2);
                Object[] objArr9 = new Object[2];
                objArr9[c11] = OConstant.SYSKEY_DCVIPS;
                objArr9[1] = GlobalOrange.dcVips;
                OLog.m46633i(TAG, "updateSystemConfig", objArr9);
            }
            String str10 = (String) map2.get(OConstant.SYSKEY_ACKVIPS);
            if (TextUtils.isEmpty(str10) || (array = JSON.parseArray(str10, String.class)) == null || array.size() <= 0) {
                return;
            }
            GlobalOrange.ackVips.clear();
            GlobalOrange.ackVips.addAll(array);
            Object[] objArr10 = new Object[2];
            objArr10[c11] = OConstant.SYSKEY_ACKVIPS;
            objArr10[1] = GlobalOrange.ackVips;
            OLog.m46633i(TAG, "updateSystemConfig", objArr10);
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
