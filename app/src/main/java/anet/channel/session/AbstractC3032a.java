package anet.channel.session;

import org.android.spdy.SpdySession;
import org.android.spdy.Spdycb;

/* renamed from: anet.channel.session.a */
/* loaded from: classes3.dex */
public abstract class AbstractC3032a implements Spdycb {
    @Override // org.android.spdy.Spdycb
    public void spdyDataRecvCallback(SpdySession spdySession, boolean z11, long j11, int i11, Object obj) {
    }

    @Override // org.android.spdy.Spdycb
    public void spdyDataSendCallback(SpdySession spdySession, boolean z11, long j11, int i11, Object obj) {
    }

    @Override // org.android.spdy.Spdycb
    public void spdyRequestRecvCallback(SpdySession spdySession, long j11, Object obj) {
    }
}
