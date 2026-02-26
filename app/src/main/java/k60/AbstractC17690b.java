package k60;

import android.content.Intent;
import com.yandex.authsdk.YandexAuthException;
import com.yandex.authsdk.YandexAuthLoginOptions;
import com.yandex.authsdk.YandexAuthOptions;
import com.yandex.authsdk.YandexAuthToken;
import com.yandex.authsdk.internal.strategy.LoginType;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p350k0.AbstractC17618a;

/* renamed from: k60.b */
/* loaded from: classes5.dex */
public abstract class AbstractC17690b {

    /* renamed from: a */
    public static final a f52514a = new a(null);

    /* renamed from: k60.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Intent m57625a(Intent intent, YandexAuthOptions options, YandexAuthLoginOptions loginOptions) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(loginOptions, "loginOptions");
            intent.putExtra("com.yandex.authsdk.EXTRA_OPTIONS", options);
            intent.putExtra("com.yandex.authsdk.EXTRA_LOGIN_OPTIONS", loginOptions);
            return intent;
        }

        /* renamed from: b */
        public final Intent m57626b(Intent intent, YandexAuthOptions options) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(options, "options");
            intent.putExtra("com.yandex.auth.CLIENT_ID", options.getClientId());
            intent.putExtra("com.yandex.auth.USE_TESTING_ENV", options.m47805d());
            intent.putExtra("com.yandex.auth.FORCE_CONFIRM", true);
            return intent;
        }

        public a() {
        }
    }

    /* renamed from: k60.b$b */
    public static abstract class b extends AbstractC17618a {

        /* renamed from: a */
        public final c f52515a;

        public b(c extractor) {
            Intrinsics.checkNotNullParameter(extractor, "extractor");
            this.f52515a = extractor;
        }

        @Override // p350k0.AbstractC17618a
        /* renamed from: c */
        public /* bridge */ /* synthetic */ Object mo1229c(int i11, Intent intent) {
            return Result.m74316boximpl(m57627d(i11, intent));
        }

        /* renamed from: d */
        public Object m57627d(int i11, Intent intent) {
            if (intent == null || i11 != -1) {
                return Result.m74317constructorimpl(null);
            }
            YandexAuthToken yandexAuthTokenMo57622a = this.f52515a.mo57622a(intent);
            if (yandexAuthTokenMo57622a != null) {
                return Result.m74317constructorimpl(yandexAuthTokenMo57622a);
            }
            YandexAuthException yandexAuthExceptionMo57623b = this.f52515a.mo57623b(intent);
            if (yandexAuthExceptionMo57623b == null) {
                return Result.m74317constructorimpl(null);
            }
            Result.Companion companion = Result.INSTANCE;
            return Result.m74317constructorimpl(ResultKt.createFailure(yandexAuthExceptionMo57623b));
        }
    }

    /* renamed from: k60.b$c */
    public interface c {
        /* renamed from: a */
        YandexAuthToken mo57622a(Intent intent);

        /* renamed from: b */
        YandexAuthException mo57623b(Intent intent);
    }

    /* renamed from: a */
    public abstract AbstractC17618a mo57618a();

    /* renamed from: b */
    public abstract LoginType mo57619b();
}
