package org.android.spdy;

import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public interface Intenalcb {
    void bioPingRecvCallback(SpdySession spdySession, int i11);

    byte[] getSSLMeta(SpdySession spdySession);

    int putSSLMeta(SpdySession spdySession, byte[] bArr);

    void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i11, int i12);

    void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i11, int i12, int i13, int i14, byte[] bArr);

    void spdyDataChunkRecvCB(SpdySession spdySession, boolean z11, long j11, SpdyByteArray spdyByteArray, int i11);

    void spdyDataRecvCallback(SpdySession spdySession, boolean z11, long j11, int i11, int i12);

    void spdyDataSendCallback(SpdySession spdySession, boolean z11, long j11, int i11, int i12);

    void spdyOnStreamResponse(SpdySession spdySession, long j11, Map<String, List<String>> map, int i11);

    void spdyPingRecvCallback(SpdySession spdySession, long j11, Object obj);

    void spdyRequestRecvCallback(SpdySession spdySession, long j11, int i11);

    void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i11);

    void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo);

    void spdySessionFailedError(SpdySession spdySession, int i11, Object obj);

    void spdySessionOnWritable(SpdySession spdySession, Object obj, int i11);

    void spdyStreamCloseCallback(SpdySession spdySession, long j11, int i11, int i12, SuperviseData superviseData);
}
