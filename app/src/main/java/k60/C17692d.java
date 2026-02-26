package k60;

import android.content.Context;
import android.content.Intent;
import com.yandex.authsdk.YandexAuthException;
import com.yandex.authsdk.YandexAuthToken;
import com.yandex.authsdk.internal.C13392e;
import com.yandex.authsdk.internal.C13395h;
import com.yandex.authsdk.internal.strategy.LoginType;
import k60.AbstractC17690b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: k60.d */
/* loaded from: classes5.dex */
public final class C17692d extends AbstractC17690b {

    /* renamed from: e */
    public static final a f52520e = new a(null);

    /* renamed from: b */
    public final Intent f52521b;

    /* renamed from: c */
    public final LoginType f52522c;

    /* renamed from: d */
    public final AbstractC17690b.b f52523d;

    /* renamed from: k60.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Intent m57631a(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intent intent = new Intent("com.yandex.auth.action.YA_SDK_LOGIN");
            intent.setPackage(packageName);
            return intent;
        }

        /* renamed from: b */
        public final AbstractC17690b m57632b(C13392e packageManagerHelper) {
            Intrinsics.checkNotNullParameter(packageManagerHelper, "packageManagerHelper");
            C13392e.b bVarM47840b = packageManagerHelper.m47840b();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (bVarM47840b != null) {
                return new C17692d(m57631a(bVarM47840b.m47847c()), defaultConstructorMarker);
            }
            return null;
        }

        public a() {
        }
    }

    /* renamed from: k60.d$b */
    public static final class b implements AbstractC17690b.c {
        @Override // k60.AbstractC17690b.c
        /* renamed from: a */
        public YandexAuthToken mo57622a(Intent data) {
            Intrinsics.checkNotNullParameter(data, "data");
            String stringExtra = data.getStringExtra("com.yandex.auth.EXTRA_OAUTH_TOKEN");
            long longExtra = data.getLongExtra("com.yandex.auth.OAUTH_TOKEN_EXPIRES", 0L);
            if (stringExtra != null) {
                return new YandexAuthToken(stringExtra, longExtra);
            }
            return null;
        }

        @Override // k60.AbstractC17690b.c
        /* renamed from: b */
        public YandexAuthException mo57623b(Intent data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (!data.getBooleanExtra("com.yandex.auth.OAUTH_TOKEN_ERROR", false)) {
                return null;
            }
            String[] stringArrayExtra = data.getStringArrayExtra("com.yandex.auth.OAUTH_TOKEN_ERROR_MESSAGES");
            return stringArrayExtra != null ? new YandexAuthException(stringArrayExtra) : new YandexAuthException(YandexAuthException.CONNECTION_ERROR);
        }
    }

    /* renamed from: k60.d$c */
    public static final class c extends AbstractC17690b.b {
        public c(b bVar) {
            super(bVar);
        }

        @Override // p350k0.AbstractC17618a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Intent mo1228a(Context context, C13395h input) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(input, "input");
            return AbstractC17690b.f52514a.m57626b(C17692d.this.f52521b, input.m47855b());
        }
    }

    public /* synthetic */ C17692d(Intent intent, DefaultConstructorMarker defaultConstructorMarker) {
        this(intent);
    }

    @Override // k60.AbstractC17690b
    /* renamed from: b */
    public LoginType mo57619b() {
        return this.f52522c;
    }

    @Override // k60.AbstractC17690b
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractC17690b.b mo57618a() {
        return this.f52523d;
    }

    public C17692d(Intent intent) {
        this.f52521b = intent;
        this.f52522c = LoginType.NATIVE;
        this.f52523d = new c(new b());
    }
}
