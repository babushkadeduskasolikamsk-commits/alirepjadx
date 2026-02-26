package com.taobao.weaver.prefetch;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.taobao.weaver.prefetch.PerformanceData;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class WMLPrefetch {
    private static final int MAX_CACHE_SIZE = 20;
    private static WMLPrefetch sInstance;
    IExternalUrlObtain externalUrlImpl;
    private final List<PrefetchHandler> mPrefetchHandlerRegistry = new CopyOnWriteArrayList();
    private LruCache<String, PrefetchDataResponse> mPrefetchDataCache = new LruCache<>(20);
    private Map<String, List<GetPrefetchCallback>> mPaddingRequestCallbacks = new ConcurrentHashMap();

    /* loaded from: classes5.dex */
    public abstract class BasePrefetchDataCallback implements PrefetchDataCallback {
        private String storageKey;

        public BasePrefetchDataCallback(String str) {
            this.storageKey = str;
        }

        public String getStorageKey() {
            return this.storageKey;
        }
    }

    /* loaded from: classes5.dex */
    public interface IExternalUrlObtain {
        String getExternalUrl(String str);
    }

    private WMLPrefetch() {
    }

    public static WMLPrefetch getInstance() {
        if (sInstance == null) {
            synchronized (WMLPrefetch.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new WMLPrefetch();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private String getMatchingUrl(String str) {
        Uri uri = Uri.parse(str);
        return uri.getHost() + uri.getPath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storePrefetchData(String str, PrefetchDataResponse prefetchDataResponse) {
        if (prefetchDataResponse != null) {
            prefetchDataResponse.updateExpiredTime();
            this.mPrefetchDataCache.put(str, prefetchDataResponse);
        }
    }

    public void getData(String str, GetPrefetchCallback getPrefetchCallback) {
        List<GetPrefetchCallback> list;
        if (this.externalUrlImpl != null) {
            String[] strArrSplit = str.split("#");
            String externalUrl = this.externalUrlImpl.getExternalUrl(strArrSplit[0]);
            if (!TextUtils.isEmpty(externalUrl)) {
                str = getMatchingUrl(externalUrl).concat("#").concat(strArrSplit[1]);
            }
        }
        PrefetchDataResponse prefetchDataResponse = this.mPrefetchDataCache.get(str);
        if (prefetchDataResponse == null) {
            if (this.mPaddingRequestCallbacks.containsKey(str) && (list = this.mPaddingRequestCallbacks.get(str)) != null) {
                list.add(getPrefetchCallback);
                return;
            }
            PrefetchDataResponse prefetchDataResponse2 = new PrefetchDataResponse();
            PerformanceData performanceData = new PerformanceData();
            prefetchDataResponse2.performanceData = performanceData;
            performanceData.url = str;
            performanceData.status = PerformanceData.PFResult.NO_PREFETCH_DATA;
            getPrefetchCallback.onError(prefetchDataResponse2);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (prefetchDataResponse.performanceData == null) {
            prefetchDataResponse.performanceData = new PerformanceData();
        }
        prefetchDataResponse.performanceData.url = str;
        if (prefetchDataResponse.hasExpired() || prefetchDataResponse.overLimit()) {
            prefetchDataResponse.performanceData.status = PerformanceData.PFResult.DATA_EXPIRED;
            getPrefetchCallback.onError(prefetchDataResponse);
            this.mPrefetchDataCache.remove(str);
            return;
        }
        PerformanceData performanceData2 = prefetchDataResponse.performanceData;
        performanceData2.status = PerformanceData.PFResult.SUCCESS;
        performanceData2.readTime = System.currentTimeMillis() - jCurrentTimeMillis;
        getPrefetchCallback.onComplete(prefetchDataResponse);
        prefetchDataResponse.markHit();
        if (prefetchDataResponse.overLimit()) {
            this.mPrefetchDataCache.remove(str);
        }
    }

    public String prefetchData(final String str, Map<String, Object> map) {
        final PrefetchHandler prefetchHandler;
        WMLPrefetchDecision wMLPrefetchDecision = null;
        for (PrefetchHandler prefetchHandler2 : this.mPrefetchHandlerRegistry) {
            WMLPrefetchDecision wMLPrefetchDecisionIsSupported = prefetchHandler2.isSupported(str, map);
            PrefetchType prefetchType = wMLPrefetchDecisionIsSupported.status;
            if (prefetchType != PrefetchType.NOT_SUPPORTED) {
                if (prefetchType == PrefetchType.CUSTOMIZED) {
                    prefetchHandler = null;
                } else if (prefetchType == PrefetchType.SUPPORTED) {
                    prefetchHandler = prefetchHandler2;
                }
                wMLPrefetchDecision = wMLPrefetchDecisionIsSupported;
                break;
            }
            wMLPrefetchDecision = wMLPrefetchDecisionIsSupported;
        }
        prefetchHandler = null;
        if (prefetchHandler == null || wMLPrefetchDecision == null) {
            return null;
        }
        String matchingUrl = getMatchingUrl(str);
        if (!TextUtils.isEmpty(wMLPrefetchDecision.externalKey)) {
            matchingUrl = matchingUrl + "#" + wMLPrefetchDecision.externalKey;
        }
        String str2 = matchingUrl;
        this.mPaddingRequestCallbacks.put(str2, new CopyOnWriteArrayList());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        return prefetchHandler.prefetchData(str, map, new BasePrefetchDataCallback(str2) { // from class: com.taobao.weaver.prefetch.WMLPrefetch.1
            @Override // com.taobao.weaver.prefetch.PrefetchDataCallback
            public void onComplete(PrefetchDataResponse prefetchDataResponse) {
                WMLPrefetch.this.storePrefetchData(getStorageKey(), prefetchDataResponse);
                PerformanceData performanceData = new PerformanceData();
                performanceData.handler = prefetchHandler.getClass().getSimpleName();
                performanceData.requestTime = System.currentTimeMillis() - jCurrentTimeMillis;
                prefetchDataResponse.performanceData = performanceData;
                List list = (List) WMLPrefetch.this.mPaddingRequestCallbacks.remove(getStorageKey());
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        WMLPrefetch.this.getData(getStorageKey(), (GetPrefetchCallback) it.next());
                    }
                }
            }

            @Override // com.taobao.weaver.prefetch.PrefetchDataCallback
            public void onError(String str3, String str4) {
                List<GetPrefetchCallback> list = (List) WMLPrefetch.this.mPaddingRequestCallbacks.remove(getStorageKey());
                if (list != null) {
                    for (GetPrefetchCallback getPrefetchCallback : list) {
                        PrefetchDataResponse prefetchDataResponse = new PrefetchDataResponse();
                        PerformanceData performanceData = new PerformanceData();
                        prefetchDataResponse.performanceData = performanceData;
                        performanceData.url = str;
                        PerformanceData.PFResult pFResult = PerformanceData.PFResult.EXCEPT;
                        performanceData.status = pFResult;
                        pFResult.setCode(str3);
                        prefetchDataResponse.performanceData.status.setMsg(str4);
                        getPrefetchCallback.onError(prefetchDataResponse);
                    }
                }
            }
        });
    }

    public void registerHandler(PrefetchHandler prefetchHandler) {
        this.mPrefetchHandlerRegistry.add(prefetchHandler);
    }

    public void removeHandler(PrefetchHandler prefetchHandler) {
        this.mPrefetchHandlerRegistry.remove(prefetchHandler);
    }

    public void setExternalUrlImpl(IExternalUrlObtain iExternalUrlObtain) {
        this.externalUrlImpl = iExternalUrlObtain;
    }
}
