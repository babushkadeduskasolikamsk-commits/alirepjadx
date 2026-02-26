package j60;

import android.content.Context;
import android.content.Intent;
import com.yandex.authsdk.YandexAuthException;
import com.yandex.authsdk.YandexAuthLoginOptions;
import com.yandex.authsdk.YandexAuthOptions;
import com.yandex.authsdk.YandexAuthToken;
import com.yandex.authsdk.internal.AbstractC13388a;
import com.yandex.authsdk.internal.AuthSdkActivity;
import com.yandex.authsdk.internal.C13395h;
import j60.InterfaceC17440a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p350k0.AbstractC17618a;

/* renamed from: j60.c */
/* loaded from: classes5.dex */
public final class C17442c extends AbstractC17618a {

    /* renamed from: b */
    public static final a f50458b = new a(null);

    /* renamed from: a */
    public final YandexAuthOptions f50459a;

    /* renamed from: j60.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C13395h m56982a(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "<this>");
            Object objM47825e = AbstractC13388a.m47825e(intent, "com.yandex.authsdk.EXTRA_OPTIONS", YandexAuthOptions.class);
            Intrinsics.checkNotNull(objM47825e);
            Object objM47825e2 = AbstractC13388a.m47825e(intent, "com.yandex.authsdk.EXTRA_LOGIN_OPTIONS", YandexAuthLoginOptions.class);
            Intrinsics.checkNotNull(objM47825e2);
            return new C13395h((YandexAuthOptions) objM47825e, (YandexAuthLoginOptions) objM47825e2);
        }

        public a() {
        }
    }

    public C17442c(YandexAuthOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.f50459a = options;
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo1228a(Context context, YandexAuthLoginOptions input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent intent = new Intent(context, (Class<?>) AuthSdkActivity.class);
        intent.putExtra("com.yandex.authsdk.EXTRA_OPTIONS", this.f50459a);
        intent.putExtra("com.yandex.authsdk.EXTRA_LOGIN_OPTIONS", input);
        return intent;
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceC17440a mo1229c(int i11, Intent intent) {
        if (intent == null || i11 != -1) {
            return InterfaceC17440a.a.f50453a;
        }
        YandexAuthException yandexAuthException = (YandexAuthException) AbstractC13388a.m47826f(intent, "com.yandex.authsdk.EXTRA_ERROR", YandexAuthException.class);
        if (yandexAuthException != null) {
            return new InterfaceC17440a.b(yandexAuthException);
        }
        YandexAuthToken yandexAuthToken = (YandexAuthToken) AbstractC13388a.m47825e(intent, "com.yandex.authsdk.EXTRA_TOKEN", YandexAuthToken.class);
        return yandexAuthToken != null ? new InterfaceC17440a.c(yandexAuthToken) : InterfaceC17440a.a.f50453a;
    }
}
