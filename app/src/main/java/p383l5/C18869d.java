package p383l5;

import anet.channel.util.ALog;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdySession;

/* renamed from: l5.d */
/* loaded from: classes3.dex */
public class C18869d implements InterfaceC18866a {

    /* renamed from: d */
    public static final C18869d f55044d = new C18869d(null, 0, null);

    /* renamed from: a */
    public final int f55045a;

    /* renamed from: b */
    public final SpdySession f55046b;

    /* renamed from: c */
    public final String f55047c;

    public C18869d(SpdySession spdySession, int i11, String str) {
        this.f55046b = spdySession;
        this.f55045a = i11;
        this.f55047c = str;
    }

    @Override // p383l5.InterfaceC18866a
    public void cancel() {
        int i11;
        try {
            if (this.f55046b == null || (i11 = this.f55045a) == 0) {
                return;
            }
            ALog.m14360f("awcn.TnetCancelable", "cancel tnet request", this.f55047c, "streamId", Integer.valueOf(i11));
            this.f55046b.streamReset(this.f55045a, 5);
        } catch (SpdyErrorException e11) {
            ALog.m14358d("awcn.TnetCancelable", "request cancel failed.", this.f55047c, e11, "errorCode", Integer.valueOf(e11.SpdyErrorGetCode()));
        }
    }
}
