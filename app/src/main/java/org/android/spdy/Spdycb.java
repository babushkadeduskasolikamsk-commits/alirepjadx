package org.android.spdy;

import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public interface Spdycb {
    void spdyDataChunkRecvCB(SpdySession spdySession, boolean z11, long j11, SpdyByteArray spdyByteArray, Object obj);

    void spdyDataRecvCallback(SpdySession spdySession, boolean z11, long j11, int i11, Object obj);

    void spdyDataSendCallback(SpdySession spdySession, boolean z11, long j11, int i11, Object obj);

    void spdyOnStreamResponse(SpdySession spdySession, long j11, Map<String, List<String>> map, Object obj);

    void spdyRequestRecvCallback(SpdySession spdySession, long j11, Object obj);

    void spdyStreamCloseCallback(SpdySession spdySession, long j11, int i11, Object obj, SuperviseData superviseData);
}
