package mtopsdk.mtop.common;

import ab0.C0172a;
import android.os.Handler;
import fb0.InterfaceC14463a;
import hb0.AbstractC15092a;
import mb0.InterfaceC19086a;
import xb0.InterfaceC22958b;

/* loaded from: classes3.dex */
public class ApiID implements InterfaceC19086a {
    private static final String TAG = "mtopsdk.ApiID";
    private volatile InterfaceC22958b call;
    private volatile boolean isCancelled = false;
    private C0172a mtopContext;

    public ApiID(InterfaceC22958b interfaceC22958b, C0172a c0172a) {
        this.call = interfaceC22958b;
        this.mtopContext = c0172a;
    }

    public boolean cancelApiCall() {
        if (this.call != null) {
            this.call.cancel();
            this.isCancelled = true;
        }
        return true;
    }

    public InterfaceC22958b getCall() {
        return this.call;
    }

    public C0172a getMtopContext() {
        return this.mtopContext;
    }

    public boolean isCancelled() {
        return this.isCancelled;
    }

    public ApiID retryApiCall(Handler handler) {
        C0172a c0172a = this.mtopContext;
        if (c0172a == null) {
            return null;
        }
        c0172a.f432d.handler = handler;
        InterfaceC14463a interfaceC14463a = c0172a.f429a.m61607h().f56974K;
        if (interfaceC14463a != null) {
            interfaceC14463a.mo50923a(null, this.mtopContext);
        }
        AbstractC15092a.m52686a(interfaceC14463a, this.mtopContext);
        return new ApiID(null, this.mtopContext);
    }

    public void setCall(InterfaceC22958b interfaceC22958b) {
        this.call = interfaceC22958b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append("ApiID [call=");
        sb2.append(this.call);
        sb2.append(", mtopContext=");
        sb2.append(this.mtopContext);
        sb2.append("]");
        return sb2.toString();
    }

    public ApiID retryApiCall() {
        return retryApiCall(null);
    }
}
