package j60;

import com.yandex.authsdk.YandexAuthOptions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: j60.b */
/* loaded from: classes5.dex */
public interface InterfaceC17441b {

    /* renamed from: a */
    public static final a f50456a = a.f50457a;

    /* renamed from: j60.b$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f50457a = new a();

        /* renamed from: a */
        public final InterfaceC17441b m56979a(YandexAuthOptions options) {
            Intrinsics.checkNotNullParameter(options, "options");
            return new C17443d(options);
        }
    }

    C17442c getContract();
}
