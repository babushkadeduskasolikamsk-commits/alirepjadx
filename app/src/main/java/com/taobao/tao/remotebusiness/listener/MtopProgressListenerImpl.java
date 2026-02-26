package com.taobao.tao.remotebusiness.listener;

import com.taobao.tao.remotebusiness.IRemoteProcessListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.handler.HandlerMgr;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopCallback$MtopHeaderListener;
import mtopsdk.mtop.common.MtopCallback$MtopProgressListener;
import mtopsdk.mtop.common.MtopHeaderEvent;
import mtopsdk.mtop.common.MtopProgressEvent;

/* loaded from: classes5.dex */
class MtopProgressListenerImpl extends MtopBaseListener implements MtopCallback$MtopProgressListener, MtopCallback$MtopHeaderListener {
    private static final String TAG = "mtopsdk.MtopProgressListenerImpl";

    public MtopProgressListenerImpl(MtopBusiness mtopBusiness, InterfaceC19218b interfaceC19218b) {
        super(mtopBusiness, interfaceC19218b);
    }

    @Override // mtopsdk.mtop.common.MtopCallback$MtopProgressListener
    public void onDataReceived(MtopProgressEvent mtopProgressEvent, Object obj) {
        String seqNo = this.mtopBusiness.getSeqNo();
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.m61552j(logEnable)) {
            TBSdkLog.m61551i(TAG, seqNo, "Mtop onDataReceived event received.");
        }
        if (this.mtopBusiness.isTaskCanceled()) {
            if (TBSdkLog.m61552j(logEnable)) {
                TBSdkLog.m61551i(TAG, seqNo, "The request of MtopBusiness is cancelled.");
                return;
            }
            return;
        }
        InterfaceC19218b interfaceC19218b = this.listener;
        if (interfaceC19218b instanceof IRemoteProcessListener) {
            MtopBusiness mtopBusiness = this.mtopBusiness;
            if (mtopBusiness.mtopProp.handler == null) {
                HandlerMgr.instance().obtainMessage(1, HandlerMgr.getHandlerMsg(interfaceC19218b, mtopProgressEvent, mtopBusiness)).sendToTarget();
                return;
            }
            if (TBSdkLog.m61552j(logEnable)) {
                TBSdkLog.m61551i(TAG, seqNo, "onReceive: ON_DATA_RECEIVED in self-defined handler.");
            }
            try {
                ((IRemoteProcessListener) this.listener).onDataReceived(mtopProgressEvent, obj);
            } catch (Throwable th2) {
                TBSdkLog.m61548f(TAG, seqNo, "listener onDataReceived callback error in self-defined handler.", th2);
            }
        }
    }

    @Override // mtopsdk.mtop.common.MtopCallback$MtopHeaderListener
    public void onHeader(MtopHeaderEvent mtopHeaderEvent, Object obj) {
        String seqNo = this.mtopBusiness.getSeqNo();
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.m61552j(logEnable)) {
            TBSdkLog.m61551i(TAG, seqNo, "Mtop onHeader event received.");
        }
        if (this.mtopBusiness.isTaskCanceled()) {
            if (TBSdkLog.m61552j(logEnable)) {
                TBSdkLog.m61551i(TAG, seqNo, "The request of MtopBusiness is cancelled.");
                return;
            }
            return;
        }
        InterfaceC19218b interfaceC19218b = this.listener;
        if (interfaceC19218b instanceof IRemoteProcessListener) {
            MtopBusiness mtopBusiness = this.mtopBusiness;
            if (mtopBusiness.mtopProp.handler == null) {
                HandlerMgr.instance().obtainMessage(2, HandlerMgr.getHandlerMsg(interfaceC19218b, mtopHeaderEvent, mtopBusiness)).sendToTarget();
                return;
            }
            if (TBSdkLog.m61552j(logEnable)) {
                TBSdkLog.m61551i(TAG, seqNo, "onReceive: ON_HEADER in self-defined handler.");
            }
            try {
                ((IRemoteProcessListener) this.listener).onHeader(mtopHeaderEvent, obj);
            } catch (Throwable th2) {
                TBSdkLog.m61548f(TAG, seqNo, "listener onHeader callback error in self-defined handler.", th2);
            }
        }
    }
}
