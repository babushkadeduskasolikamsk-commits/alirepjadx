package com.taobao.tao.remotebusiness.listener;

import com.taobao.tao.remotebusiness.IRemoteParserListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.handler.HandlerMgr;
import com.taobao.tao.remotebusiness.handler.HandlerParam;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopCallback$MtopFinishListener;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.AbstractC19228b;
import mtopsdk.mtop.util.AbstractC19229c;
import mtopsdk.mtop.util.C19231e;

/* loaded from: classes.dex */
class MtopFinishListenerImpl extends MtopBaseListener implements MtopCallback$MtopFinishListener {
    private static final String TAG = "mtopsdk.MtopFinishListenerImpl";

    public MtopFinishListenerImpl(MtopBusiness mtopBusiness, InterfaceC19218b interfaceC19218b) {
        super(mtopBusiness, interfaceC19218b);
    }

    private void commitFullTrace(MtopFinishEvent mtopFinishEvent, String str) {
        C19231e mtopStat;
        if (mtopFinishEvent != null) {
            try {
                MtopResponse mtopResponse = mtopFinishEvent.getMtopResponse();
                if (mtopResponse == null || (mtopStat = mtopResponse.getMtopStat()) == null) {
                    return;
                }
                mtopStat.f56260v = true;
                AbstractC19228b.m61675j(mtopStat);
                AbstractC19228b.m61674i(mtopStat);
                mtopStat.m61691d();
            } catch (Throwable th2) {
                TBSdkLog.m61548f(TAG, str, "commitFullTrace error.", th2);
            }
        }
    }

    @Override // mtopsdk.mtop.common.MtopCallback$MtopFinishListener
    public void onFinished(MtopFinishEvent mtopFinishEvent, Object obj) {
        long jCurrentTimeMillis;
        C19231e.c cVarM61701q;
        Class<?> cls;
        String seqNo = this.mtopBusiness.getSeqNo();
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61551i(TAG, seqNo, "Mtop onFinished event received.");
        }
        if (this.mtopBusiness.isTaskCanceled()) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m61547e(TAG, seqNo, "The request of MtopBusiness is canceled.");
            }
            commitFullTrace(mtopFinishEvent, seqNo);
            return;
        }
        if (this.listener == null) {
            TBSdkLog.m61547e(TAG, seqNo, "The listener of MtopBusiness is null.");
            return;
        }
        if (mtopFinishEvent == null) {
            TBSdkLog.m61547e(TAG, seqNo, "MtopFinishEvent is null.");
            return;
        }
        MtopResponse mtopResponse = mtopFinishEvent.getMtopResponse();
        if (mtopResponse == null) {
            TBSdkLog.m61547e(TAG, seqNo, "The MtopResponse of MtopFinishEvent is null.");
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        InterfaceC19218b interfaceC19218b = this.listener;
        if (interfaceC19218b instanceof IRemoteParserListener) {
            try {
                ((IRemoteParserListener) interfaceC19218b).parseResponse(mtopResponse);
            } catch (Exception e11) {
                TBSdkLog.m61548f(TAG, seqNo, "listener parseResponse callback error.", e11);
            }
        }
        HandlerParam handlerMsg = HandlerMgr.getHandlerMsg(this.listener, mtopFinishEvent, this.mtopBusiness);
        handlerMsg.mtopResponse = mtopResponse;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (!mtopResponse.isApiSuccess() || (cls = this.mtopBusiness.clazz) == null) {
            jCurrentTimeMillis = jCurrentTimeMillis3;
        } else {
            handlerMsg.pojo = AbstractC19229c.m61681e(mtopResponse, cls);
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.mtopBusiness.onBgFinishTime = jCurrentTimeMillis;
        C19231e mtopStat = mtopResponse.getMtopStat();
        if (mtopStat != null) {
            cVarM61701q = mtopStat.m61701q();
            MtopBusiness mtopBusiness = this.mtopBusiness;
            long j11 = mtopBusiness.sendStartTime;
            long j12 = mtopBusiness.reqStartTime;
            cVarM61701q.f56273b = j11 - j12;
            cVarM61701q.f56272a = jCurrentTimeMillis2 - j11;
            long j13 = mtopBusiness.onBgFinishTime;
            cVarM61701q.f56274c = j13 - jCurrentTimeMillis2;
            cVarM61701q.f56279h = jCurrentTimeMillis3 - jCurrentTimeMillis2;
            long j14 = jCurrentTimeMillis - jCurrentTimeMillis3;
            cVarM61701q.f56277f = j14;
            cVarM61701q.f56278g = j14;
            long j15 = j13 - j12;
            cVarM61701q.f56275d = j15;
            cVarM61701q.f56276e = j15;
            cVarM61701q.f56281j = mtopStat.m61695j() - mtopStat.f56191H;
        } else {
            cVarM61701q = null;
        }
        if (this.mtopBusiness.mtopProp.handler == null) {
            if (mtopStat != null) {
                AbstractC19228b.m61673h(mtopStat);
            }
            HandlerMgr.instance().obtainMessage(3, handlerMsg).sendToTarget();
            return;
        }
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.m61552j(logEnable)) {
            TBSdkLog.m61551i(TAG, seqNo, "onReceive: ON_FINISHED in self-defined handler.");
        }
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        if (mtopStat != null) {
            AbstractC19228b.m61675j(mtopStat);
        }
        handlerMsg.mtopBusiness.doFinish(handlerMsg.mtopResponse, handlerMsg.pojo);
        if (mtopStat != null) {
            AbstractC19228b.m61674i(mtopStat);
            mtopStat.m61691d();
        }
        if (TBSdkLog.m61552j(logEnable)) {
            long length = handlerMsg.mtopResponse.getBytedata() != null ? handlerMsg.mtopResponse.getBytedata().length : 0L;
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("onReceive: ON_FINISHED in self-defined handler.");
            sb2.append("doFinishTime=");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis4);
            sb2.append(", dataSize=");
            sb2.append(length);
            sb2.append("; ");
            if (cVarM61701q != null) {
                sb2.append(cVarM61701q.toString());
            }
            TBSdkLog.m61551i(TAG, seqNo, sb2.toString());
        }
        if (mtopStat != null) {
            mtopStat.m61694h(true);
        }
    }
}
