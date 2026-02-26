package p383l5;

import anet.channel.util.ALog;
import java.util.concurrent.Future;

/* renamed from: l5.b */
/* loaded from: classes3.dex */
public class C18867b implements InterfaceC18866a {

    /* renamed from: c */
    public static final C18867b f55007c = new C18867b(null, null);

    /* renamed from: a */
    public final Future f55008a;

    /* renamed from: b */
    public final String f55009b;

    public C18867b(Future future, String str) {
        this.f55008a = future;
        this.f55009b = str;
    }

    @Override // p383l5.InterfaceC18866a
    public void cancel() {
        if (this.f55008a != null) {
            ALog.m14360f("awcn.FutureCancelable", "cancel request", this.f55009b, new Object[0]);
            this.f55008a.cancel(true);
        }
    }
}
