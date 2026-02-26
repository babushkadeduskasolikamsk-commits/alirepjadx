package okhttp3.internal.connection;

import java.net.Proxy;

/* renamed from: okhttp3.internal.connection.f */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC19714f {

    /* renamed from: a */
    public static final /* synthetic */ int[] f58078a;

    static {
        int[] iArr = new int[Proxy.Type.values().length];
        f58078a = iArr;
        iArr[Proxy.Type.DIRECT.ordinal()] = 1;
        iArr[Proxy.Type.HTTP.ordinal()] = 2;
    }
}
