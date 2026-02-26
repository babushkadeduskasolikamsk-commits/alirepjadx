package coil.decode;

import coil.util.AbstractC3825i;
import okio.ByteString;
import okio.InterfaceC19785g;

/* renamed from: coil.decode.s */
/* loaded from: classes3.dex */
public abstract class AbstractC3755s {

    /* renamed from: a */
    public static final ByteString f12790a;

    /* renamed from: b */
    public static final ByteString f12791b;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        f12790a = companion.m63698d("<svg");
        f12791b = companion.m63698d("<");
    }

    /* renamed from: a */
    public static final boolean m16176a(C3744h c3744h, InterfaceC19785g interfaceC19785g) {
        return interfaceC19785g.mo63820h0(0L, f12791b) && AbstractC3825i.m16526a(interfaceC19785g, f12790a, 0L, 1024L) != -1;
    }
}
