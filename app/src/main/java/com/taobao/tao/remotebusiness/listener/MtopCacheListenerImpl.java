package com.taobao.tao.remotebusiness.listener;

import com.taobao.tao.remotebusiness.IRemoteCacheListener;
import com.taobao.tao.remotebusiness.IRemoteListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.handler.HandlerMgr;
import com.taobao.tao.remotebusiness.handler.HandlerParam;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.AbstractC19229c;
import mtopsdk.mtop.util.C19231e;

/* loaded from: classes5.dex */
class MtopCacheListenerImpl extends MtopBaseListener implements MtopCallback$MtopCacheListener {
    private static final String TAG = "mtopsdk.MtopCacheListenerImpl";

    public MtopCacheListenerImpl(MtopBusiness mtopBusiness, InterfaceC19218b interfaceC19218b) {
        super(mtopBusiness, interfaceC19218b);
    }

    @Override // mtopsdk.mtop.common.MtopCallback$MtopCacheListener
    public void onCached(MtopCacheEvent mtopCacheEvent, Object obj) {
        C19231e.c cVarM61701q;
        Class<?> cls;
        String seqNo = this.mtopBusiness.getSeqNo();
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.m61552j(logEnable)) {
            TBSdkLog.m61551i(TAG, seqNo, "Mtop onCached event received. apiKey=" + this.mtopBusiness.request.getKey());
        }
        if (this.mtopBusiness.isTaskCanceled()) {
            if (TBSdkLog.m61552j(logEnable)) {
                TBSdkLog.m61551i(TAG, seqNo, "The request of MtopBusiness is cancelled.");
                return;
            }
            return;
        }
        if (this.listener == null) {
            TBSdkLog.m61547e(TAG, seqNo, "The listener of MtopBusiness is null.");
            return;
        }
        if (mtopCacheEvent == null) {
            TBSdkLog.m61547e(TAG, seqNo, "MtopCacheEvent is null.");
            return;
        }
        MtopResponse mtopResponse = mtopCacheEvent.getMtopResponse();
        if (mtopResponse == null) {
            TBSdkLog.m61547e(TAG, seqNo, "The MtopResponse of MtopCacheEvent is null.");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        BaseOutDo baseOutDoM61681e = (!mtopResponse.isApiSuccess() || (cls = this.mtopBusiness.clazz) == null) ? null : AbstractC19229c.m61681e(mtopResponse, cls);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        this.mtopBusiness.onBgFinishTime = jCurrentTimeMillis3;
        C19231e mtopStat = mtopResponse.getMtopStat();
        if (mtopStat != null) {
            cVarM61701q = mtopStat.m61701q();
            long j11 = jCurrentTimeMillis3 - jCurrentTimeMillis2;
            cVarM61701q.f56277f = j11;
            cVarM61701q.f56278g = j11;
            cVarM61701q.f56283l = 1;
            MtopBusiness mtopBusiness = this.mtopBusiness;
            cVarM61701q.f56272a = jCurrentTimeMillis - mtopBusiness.sendStartTime;
            long j12 = mtopBusiness.onBgFinishTime - mtopBusiness.reqStartTime;
            cVarM61701q.f56275d = j12;
            cVarM61701q.f56276e = j12;
        } else {
            cVarM61701q = null;
        }
        HandlerParam handlerMsg = HandlerMgr.getHandlerMsg(this.listener, mtopCacheEvent, this.mtopBusiness);
        handlerMsg.pojo = baseOutDoM61681e;
        handlerMsg.mtopResponse = mtopResponse;
        MtopBusiness mtopBusiness2 = this.mtopBusiness;
        mtopBusiness2.isCached = true;
        if (mtopBusiness2.mtopProp.handler == null) {
            HandlerMgr.instance().obtainMessage(4, handlerMsg).sendToTarget();
            return;
        }
        if (TBSdkLog.m61552j(logEnable)) {
            TBSdkLog.m61551i(TAG, seqNo, "onReceive: ON_CACHED in self-defined handler.");
        }
        if (mtopStat != null) {
            if (cVarM61701q != null && TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m61545c(TAG, seqNo, cVarM61701q.toString());
            }
            mtopStat.m61694h(true);
        }
        try {
            if (handlerMsg.listener instanceof IRemoteCacheListener) {
                TBSdkLog.m61551i(TAG, seqNo, "listener onCached callback");
                ((IRemoteCacheListener) handlerMsg.listener).onCached(mtopCacheEvent, handlerMsg.pojo, obj);
            } else {
                TBSdkLog.m61551i(TAG, seqNo, "listener onCached transfer to onSuccess callback");
                ((IRemoteListener) handlerMsg.listener).onSuccess(handlerMsg.mtopBusiness.getRequestType(), handlerMsg.mtopResponse, handlerMsg.pojo, obj);
            }
        } catch (Throwable th2) {
            TBSdkLog.m61548f(TAG, seqNo, "listener onCached callback error in self-defined handler.", th2);
        }
    }
}
