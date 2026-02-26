package j60;

import com.yandex.authsdk.YandexAuthOptions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: j60.d */
/* loaded from: classes5.dex */
public final class C17443d implements InterfaceC17441b {

    /* renamed from: b */
    public final YandexAuthOptions f50460b;

    public C17443d(YandexAuthOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.f50460b = options;
    }

    @Override // j60.InterfaceC17441b
    public C17442c getContract() {
        return new C17442c(this.f50460b);
    }
}
