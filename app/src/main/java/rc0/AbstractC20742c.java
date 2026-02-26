package rc0;

import java.util.List;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oc0.C19634h;

/* renamed from: rc0.c */
/* loaded from: classes3.dex */
public abstract class AbstractC20742c {

    /* renamed from: a */
    public static final a f61320a = new a(null);

    /* renamed from: rc0.c$a */
    public static final class a {
        public a() {
        }

        /* renamed from: a */
        public final AbstractC20742c m66427a(X509TrustManager trustManager) {
            Intrinsics.checkNotNullParameter(trustManager, "trustManager");
            return C19634h.f57590c.m62712g().mo62667c(trustManager);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: a */
    public abstract List mo64557a(List list, String str);
}
