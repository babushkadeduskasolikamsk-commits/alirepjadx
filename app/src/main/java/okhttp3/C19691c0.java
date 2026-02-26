package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okhttp3.c0 */
/* loaded from: classes3.dex */
public final class C19691c0 {

    /* renamed from: a */
    public final C19686a f57763a;

    /* renamed from: b */
    public final Proxy f57764b;

    /* renamed from: c */
    public final InetSocketAddress f57765c;

    public C19691c0(C19686a address, Proxy proxy, InetSocketAddress socketAddress) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(socketAddress, "socketAddress");
        this.f57763a = address;
        this.f57764b = proxy;
        this.f57765c = socketAddress;
    }

    /* renamed from: a */
    public final C19686a m62930a() {
        return this.f57763a;
    }

    /* renamed from: b */
    public final Proxy m62931b() {
        return this.f57764b;
    }

    /* renamed from: c */
    public final boolean m62932c() {
        return this.f57763a.m62848k() != null && this.f57764b.type() == Proxy.Type.HTTP;
    }

    /* renamed from: d */
    public final InetSocketAddress m62933d() {
        return this.f57765c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C19691c0)) {
            return false;
        }
        C19691c0 c19691c0 = (C19691c0) obj;
        return Intrinsics.areEqual(c19691c0.f57763a, this.f57763a) && Intrinsics.areEqual(c19691c0.f57764b, this.f57764b) && Intrinsics.areEqual(c19691c0.f57765c, this.f57765c);
    }

    public int hashCode() {
        return ((((527 + this.f57763a.hashCode()) * 31) + this.f57764b.hashCode()) * 31) + this.f57765c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f57765c + '}';
    }
}
