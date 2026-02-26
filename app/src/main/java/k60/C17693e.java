package k60;

import android.content.Context;
import android.content.Intent;
import com.yandex.authsdk.YandexAuthException;
import com.yandex.authsdk.YandexAuthToken;
import com.yandex.authsdk.internal.AbstractC13388a;
import com.yandex.authsdk.internal.C13395h;
import com.yandex.authsdk.internal.WebViewLoginActivity;
import com.yandex.authsdk.internal.strategy.LoginType;
import k60.AbstractC17690b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: k60.e */
/* loaded from: classes5.dex */
public final class C17693e extends AbstractC17690b {

    /* renamed from: d */
    public static final a f52525d = new a(null);

    /* renamed from: b */
    public final LoginType f52526b = LoginType.WEBVIEW;

    /* renamed from: c */
    public final AbstractC17690b.b f52527c = new c(new b());

    /* renamed from: k60.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractC17690b m57635a() {
            return new C17693e();
        }

        public a() {
        }
    }

    /* renamed from: k60.e$b */
    public static final class b implements AbstractC17690b.c {
        @Override // k60.AbstractC17690b.c
        /* renamed from: a */
        public YandexAuthToken mo57622a(Intent data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return (YandexAuthToken) AbstractC13388a.m47825e(data, "com.yandex.authsdk.EXTRA_TOKEN", YandexAuthToken.class);
        }

        @Override // k60.AbstractC17690b.c
        /* renamed from: b */
        public YandexAuthException mo57623b(Intent data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return (YandexAuthException) AbstractC13388a.m47826f(data, "com.yandex.authsdk.EXTRA_ERROR", YandexAuthException.class);
        }
    }

    /* renamed from: k60.e$c */
    public static final class c extends AbstractC17690b.b {
        public c(b bVar) {
            super(bVar);
        }

        @Override // p350k0.AbstractC17618a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Intent mo1228a(Context context, C13395h input) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(input, "input");
            Intent intent = new Intent(context, (Class<?>) WebViewLoginActivity.class);
            AbstractC17690b.f52514a.m57625a(intent, input.m47855b(), input.m47854a());
            return intent;
        }
    }

    @Override // k60.AbstractC17690b
    /* renamed from: b */
    public LoginType mo57619b() {
        return this.f52526b;
    }

    @Override // k60.AbstractC17690b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC17690b.b mo57618a() {
        return this.f52527c;
    }
}
