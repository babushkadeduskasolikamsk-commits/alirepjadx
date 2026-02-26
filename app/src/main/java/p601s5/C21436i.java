package p601s5;

import java.net.Inet6Address;

/* renamed from: s5.i */
/* loaded from: classes.dex */
public class C21436i {

    /* renamed from: a */
    public int f63472a;

    /* renamed from: b */
    public Inet6Address f63473b;

    public C21436i(Inet6Address inet6Address, int i11) {
        this.f63472a = i11;
        this.f63473b = inet6Address;
    }

    public String toString() {
        return this.f63473b.getHostAddress() + "/" + this.f63472a;
    }
}
