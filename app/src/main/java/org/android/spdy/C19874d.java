package org.android.spdy;

import java.util.Map;

/* renamed from: org.android.spdy.d */
/* loaded from: classes6.dex */
public final class C19874d implements Intenalcb {
    @Override // org.android.spdy.Intenalcb
    public void bioPingRecvCallback(SpdySession spdySession, int i11) {
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.bioPingRecvCallback] - ", spdySession);
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb != null) {
            sessionCb.bioPingRecvCallback(spdySession, i11);
        } else {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.bioPingRecvCallback] - no sessionCallBack.");
        }
    }

    @Override // org.android.spdy.Intenalcb
    public byte[] getSSLMeta(SpdySession spdySession) {
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.getSSLMeta] - ", spdySession);
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb != null) {
            return sessionCb.getSSLMeta(spdySession);
        }
        spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.getSSLMeta] - no sessionCallBack.");
        return null;
    }

    @Override // org.android.spdy.Intenalcb
    public int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.putSSLMeta] - ", spdySession);
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb != null) {
            return sessionCb.putSSLMeta(spdySession, bArr);
        }
        spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.putSSLMeta] - no sessionCallBack.");
        return -1;
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i11, int i12) {
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyCustomControlFrameFailCallback] - ", spdySession);
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb != null) {
            sessionCb.spdyCustomControlFrameFailCallback(spdySession, obj, i11, i12);
        } else {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyCustomControlFrameFailCallback] - no sessionCallBack.");
        }
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i11, int i12, int i13, int i14, byte[] bArr) {
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyCustomControlFrameRecvCallback] - ", spdySession);
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb != null) {
            sessionCb.spdyCustomControlFrameRecvCallback(spdySession, obj, i11, i12, i13, i14, bArr);
        } else {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyCustomControlFrameRecvCallback] - no sessionCallBack.");
        }
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyDataChunkRecvCB(SpdySession spdySession, boolean z11, long j11, SpdyByteArray spdyByteArray, int i11) {
        Spdycb spdycb;
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyDataChunkRecvCB] - ", spdySession);
        long jBegin = NetTimeGaurd.begin();
        SpdyStreamContext spdyStream = spdySession.getSpdyStream(i11);
        if (spdyStream == null || (spdycb = spdyStream.callBack) == null) {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyDataChunkRecvCB] - no sessionCallBack.");
        } else {
            spdycb.spdyDataChunkRecvCB(spdySession, z11, j11, spdyByteArray, spdyStream.streamContext);
        }
        NetTimeGaurd.end("spdyDataChunkRecvCB", 3, jBegin);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyDataRecvCallback(SpdySession spdySession, boolean z11, long j11, int i11, int i12) {
        Spdycb spdycb;
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyDataRecvCallback] - ", spdySession);
        long jBegin = NetTimeGaurd.begin();
        SpdyStreamContext spdyStream = spdySession.getSpdyStream(i12);
        if (spdyStream == null || (spdycb = spdyStream.callBack) == null) {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyDataRecvCallback] - no sessionCallBack.");
        } else {
            spdycb.spdyDataRecvCallback(spdySession, z11, j11, i11, spdyStream.streamContext);
        }
        NetTimeGaurd.end("spdyDataRecvCallback", 3, jBegin);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyDataSendCallback(SpdySession spdySession, boolean z11, long j11, int i11, int i12) {
        Spdycb spdycb;
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyDataSendCallback] - ");
        SpdyStreamContext spdyStream = spdySession.getSpdyStream(i12);
        if (spdyStream == null || (spdycb = spdyStream.callBack) == null) {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyDataSendCallback] - no sessionCallBack.");
        } else {
            spdycb.spdyDataSendCallback(spdySession, z11, j11, i11, spdyStream.streamContext);
        }
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyOnStreamResponse(SpdySession spdySession, long j11, Map map, int i11) {
        Spdycb spdycb;
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyOnStreamResponse] - ", spdySession);
        NetTimeGaurd.start(3);
        long jBegin = NetTimeGaurd.begin();
        SpdyStreamContext spdyStream = spdySession.getSpdyStream(i11);
        if (spdyStream == null || (spdycb = spdyStream.callBack) == null) {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyOnStreamResponse] - no sessionCallBack.");
        } else {
            spdycb.spdyOnStreamResponse(spdySession, j11, map, spdyStream.streamContext);
        }
        NetTimeGaurd.end("spdyOnStreamResponse", 3, jBegin);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyPingRecvCallback(SpdySession spdySession, long j11, Object obj) {
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyPingRecvCallback] - ", spdySession);
        NetTimeGaurd.start(1);
        if (spdySession.sessionCallBack != null) {
            long jBegin = NetTimeGaurd.begin();
            spdySession.sessionCallBack.spdyPingRecvCallback(spdySession, j11, obj);
            NetTimeGaurd.end("spdyPingRecvCallback", 1, jBegin);
        } else {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyPingRecvCallback] - no sessionCallBack.");
        }
        NetTimeGaurd.finish(1);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyRequestRecvCallback(SpdySession spdySession, long j11, int i11) {
        Spdycb spdycb;
        spduLog.Logd("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyOnStreamResponse] - ", spdySession.toString());
        long jBegin = NetTimeGaurd.begin();
        SpdyStreamContext spdyStream = spdySession.getSpdyStream(i11);
        if (spdyStream == null || (spdycb = spdyStream.callBack) == null) {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyRequestRecvCallback] - no sessionCallBack.");
        } else {
            spdycb.spdyRequestRecvCallback(spdySession, j11, spdyStream.streamContext);
        }
        NetTimeGaurd.end("spdyPingRecvCallback", 3, jBegin);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i11) {
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdySessionCloseCallback] - ", spdySession);
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb != null) {
            sessionCb.spdySessionCloseCallback(spdySession, obj, superviseConnectInfo, i11);
        } else {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdySessionCloseCallback] - no sessionCallBack.");
        }
    }

    @Override // org.android.spdy.Intenalcb
    public void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdySessionConnectCB] - ", spdySession);
        NetTimeGaurd.start(0);
        if (spdySession.sessionCallBack != null) {
            long jBegin = NetTimeGaurd.begin();
            spdySession.sessionCallBack.spdySessionConnectCB(spdySession, superviseConnectInfo);
            NetTimeGaurd.end("spdySessionConnectCB", 0, jBegin);
        } else {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdySessionConnectCB] - no sessionCallBack.");
        }
        NetTimeGaurd.finish(0);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdySessionFailedError(SpdySession spdySession, int i11, Object obj) {
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdySessionFailedError] - ", spdySession);
        NetTimeGaurd.start(2);
        if (spdySession.sessionCallBack != null) {
            long jBegin = NetTimeGaurd.begin();
            spdySession.sessionCallBack.spdySessionFailedError(spdySession, i11, obj);
            spdySession.clearAllStreamCb();
            NetTimeGaurd.end("spdySessionFailedError", 2, jBegin);
        } else {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdySessionFailedError] - no sessionCallBack.");
        }
        NetTimeGaurd.finish(2);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdySessionOnWritable(SpdySession spdySession, Object obj, int i11) {
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdySessionOnWritable] - ", spdySession);
        NetTimeGaurd.start(2);
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb == null || !(sessionCb instanceof SessionExtraCb)) {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdySessionOnWritable] - no sessionCallBack.");
        } else {
            long jBegin = NetTimeGaurd.begin();
            ((SessionExtraCb) spdySession.sessionCallBack).spdySessionOnWritable(spdySession, obj, i11);
            NetTimeGaurd.end("spdySessionOnWritable", 2, jBegin);
        }
        NetTimeGaurd.finish(2);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyStreamCloseCallback(SpdySession spdySession, long j11, int i11, int i12, SuperviseData superviseData) {
        Spdycb spdycb;
        spduLog.Logi("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyStreamCloseCallback] - ", spdySession);
        long jBegin = NetTimeGaurd.begin();
        SpdyStreamContext spdyStream = spdySession.getSpdyStream(i12);
        if (spdyStream == null || (spdycb = spdyStream.callBack) == null) {
            spduLog.Loge("tnetsdk.SpdySessionCallBack", "[SpdySessionCallBack.spdyStreamCloseCallback] - no sessionCallBack.");
        } else {
            spdycb.spdyStreamCloseCallback(spdySession, j11, i11, spdyStream.streamContext, superviseData);
            spdySession.removeSpdyStream(i12);
        }
        NetTimeGaurd.end("spdyStreamCloseCallback", 3, jBegin);
        NetTimeGaurd.finish(3);
    }
}
