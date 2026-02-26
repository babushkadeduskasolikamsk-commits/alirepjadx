package com.taobao.tao.remotebusiness;

import ab0.C0172a;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.tao.remotebusiness.handler.HandlerMgr;
import com.taobao.tao.remotebusiness.handler.HandlerParam;
import hb0.AbstractC15092a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import ya0.AbstractC23171c;

/* loaded from: classes5.dex */
public class RequestPool {
    private static final String DEFAULT_BIZINFO = "DEFAULT";
    public static final String TAG = "mtopsdk.RequestPool";
    private Map<String, List<MtopBusiness>> requestPool = new HashMap();
    private Lock lock = new ReentrantLock();

    private String getRequestPoolKey(@NonNull Mtop mtop, @Nullable String str) {
        if (AbstractC23171c.m73456c(str)) {
            str = "DEFAULT";
        }
        return AbstractC23171c.m73454a(mtop.m61606g(), str);
    }

    public void addToRequestPool(@NonNull Mtop mtop, @Nullable String str, MtopBusiness mtopBusiness) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> arrayList = this.requestPool.get(requestPoolKey);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(mtopBusiness);
            this.requestPool.put(requestPoolKey, arrayList);
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                StringBuilder sb2 = new StringBuilder(64);
                sb2.append(requestPoolKey);
                sb2.append(" [addToRequestPool] add mtopBuilder to RequestPool.");
                TBSdkLog.m61547e(TAG, mtopBusiness.getMtopContext() != null ? mtopBusiness.getMtopContext().f436h : null, sb2.toString());
            }
            this.lock.unlock();
        } catch (Throwable th2) {
            this.lock.unlock();
            throw th2;
        }
    }

    public void failAllRequest(@NonNull Mtop mtop, @Nullable String str, String str2, String str3) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> listRemove = this.requestPool.remove(requestPoolKey);
            if (listRemove != null && !listRemove.isEmpty()) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                    StringBuilder sb2 = new StringBuilder(64);
                    sb2.append(requestPoolKey);
                    sb2.append(" [failAllRequest]fail all request,current size=");
                    sb2.append(listRemove.size());
                    TBSdkLog.m61546d(TAG, sb2.toString());
                }
                for (MtopBusiness mtopBusiness : listRemove) {
                    MtopRequest mtopRequest = mtopBusiness.request;
                    MtopResponse mtopResponse = mtopRequest != null ? new MtopResponse(mtopRequest.getApiName(), mtopBusiness.request.getVersion(), str2, str3) : new MtopResponse(str2, str3);
                    C0172a mtopContext = mtopBusiness.getMtopContext();
                    if (mtopContext == null) {
                        mtopContext = mtopBusiness.createMtopContext(mtopBusiness.listener);
                    }
                    mtopContext.f431c = mtopResponse;
                    try {
                        AbstractC15092a.f44658b.mo15106a(mtopContext);
                        AbstractC15092a.f44657a.mo15106a(mtopContext);
                    } catch (Exception e11) {
                        TBSdkLog.m61549g(TAG, "[failAllRequest] do ErrorCode Mapping error.apiKey=" + mtopResponse.getFullKey(), e11);
                    }
                    HandlerParam handlerMsg = HandlerMgr.getHandlerMsg(null, null, mtopBusiness);
                    handlerMsg.mtopResponse = mtopResponse;
                    HandlerMgr.instance().obtainMessage(3, handlerMsg).sendToTarget();
                }
            }
        } finally {
            this.lock.unlock();
        }
    }

    public void removeRequest(@NonNull Mtop mtop, @Nullable String str, MtopBusiness mtopBusiness) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> list = this.requestPool.get(requestPoolKey);
            if (list != null && !list.isEmpty()) {
                StringBuilder sb2 = new StringBuilder(64);
                sb2.append(requestPoolKey);
                sb2.append(" [removeRequest] remove single request.");
                TBSdkLog.m61547e(TAG, mtopBusiness.getMtopContext() != null ? mtopBusiness.getMtopContext().f436h : null, sb2.toString());
                list.remove(mtopBusiness);
            }
        } finally {
            this.lock.unlock();
        }
    }

    public void retryAllRequest(@NonNull Mtop mtop, @Nullable String str) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> listRemove = this.requestPool.remove(requestPoolKey);
            if (listRemove != null && !listRemove.isEmpty()) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                    StringBuilder sb2 = new StringBuilder(64);
                    sb2.append(requestPoolKey);
                    sb2.append(" [retryAllRequest] retry all request,current size=");
                    sb2.append(listRemove.size());
                    TBSdkLog.m61546d(TAG, sb2.toString());
                }
                for (MtopBusiness mtopBusiness : listRemove) {
                    if (!mtopBusiness.isTaskCanceled()) {
                        mtopBusiness.retryRequest();
                    }
                }
            }
        } finally {
            this.lock.unlock();
        }
    }

    public void retryRequest(@NonNull Mtop mtop, @Nullable String str, MtopBusiness mtopBusiness) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> list = this.requestPool.get(requestPoolKey);
            if (list != null && !list.isEmpty()) {
                StringBuilder sb2 = new StringBuilder(64);
                sb2.append(requestPoolKey);
                sb2.append(" [retrySingleRequest] retry single request.");
                TBSdkLog.m61547e(TAG, mtopBusiness.getMtopContext() != null ? mtopBusiness.getMtopContext().f436h : null, sb2.toString());
                if (!mtopBusiness.isTaskCanceled() && list.contains(mtopBusiness)) {
                    mtopBusiness.retryRequest();
                    list.remove(mtopBusiness);
                }
            }
        } finally {
            this.lock.unlock();
        }
    }
}
