package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okhttp3.p */
/* loaded from: classes3.dex */
public interface InterfaceC19726p {

    /* renamed from: b */
    public static final a f58148b = new a(null);

    /* renamed from: a */
    public static final InterfaceC19726p f58147a = new a.C23800a();

    /* renamed from: okhttp3.p$a */
    public static final class a {

        /* renamed from: okhttp3.p$a$a, reason: collision with other inner class name */
        public static final class C23800a implements InterfaceC19726p {
            @Override // okhttp3.InterfaceC19726p
            /* renamed from: a */
            public List mo29864a(String hostname) throws UnknownHostException {
                Intrinsics.checkNotNullParameter(hostname, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(hostname);
                    Intrinsics.checkNotNullExpressionValue(allByName, "InetAddress.getAllByName(hostname)");
                    return ArraysKt.toList(allByName);
                } catch (NullPointerException e11) {
                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + hostname);
                    unknownHostException.initCause(e11);
                    throw unknownHostException;
                }
            }
        }

        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: a */
    List mo29864a(String str);
}
