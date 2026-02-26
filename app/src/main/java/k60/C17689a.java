package k60;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.yandex.authsdk.YandexAuthException;
import com.yandex.authsdk.YandexAuthToken;
import com.yandex.authsdk.internal.AbstractC13388a;
import com.yandex.authsdk.internal.C13395h;
import com.yandex.authsdk.internal.ChromeTabLoginActivity;
import com.yandex.authsdk.internal.strategy.LoginType;
import java.util.ArrayList;
import java.util.List;
import k60.AbstractC17690b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: k60.a */
/* loaded from: classes5.dex */
public final class C17689a extends AbstractC17690b {

    /* renamed from: e */
    public static final a f52509e = new a(null);

    /* renamed from: b */
    public final String f52510b;

    /* renamed from: c */
    public final LoginType f52511c;

    /* renamed from: d */
    public final AbstractC17690b.b f52512d;

    /* renamed from: k60.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractC17690b m57621a(PackageManager packageManager) {
            ActivityInfo activityInfo;
            Intrinsics.checkNotNullParameter(packageManager, "packageManager");
            List listM47828h = AbstractC13388a.m47828h(packageManager, new Intent("android.intent.action.VIEW", Uri.parse("https://ya.ru")), 0L, 2, null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM47828h) {
                Intent intent = new Intent();
                intent.setAction("android.support.customtabs.action.CustomTabsService");
                intent.setPackage(((ResolveInfo) obj).activityInfo.packageName);
                if (AbstractC13388a.m47830j(packageManager, intent, 0L, 2, null) != null) {
                    arrayList.add(obj);
                }
            }
            ResolveInfo resolveInfo = (ResolveInfo) CollectionsKt.getOrNull(arrayList, 0);
            String str = (resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null) ? null : activityInfo.packageName;
            if (str != null) {
                return new C17689a(str);
            }
            return null;
        }

        public a() {
        }
    }

    /* renamed from: k60.a$b */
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

    /* renamed from: k60.a$c */
    public static final class c extends AbstractC17690b.b {
        public c(b bVar) {
            super(bVar);
        }

        @Override // p350k0.AbstractC17618a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Intent mo1228a(Context context, C13395h input) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(input, "input");
            Intent intent = new Intent(context, (Class<?>) ChromeTabLoginActivity.class);
            intent.putExtra("com.yandex.authsdk.internal.EXTRA_PACKAGE_NAME", C17689a.this.f52510b);
            AbstractC17690b.f52514a.m57625a(intent, input.m47855b(), input.m47854a());
            return intent;
        }
    }

    public C17689a(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.f52510b = packageName;
        this.f52511c = LoginType.CHROME_TAB;
        this.f52512d = new c(new b());
    }

    @Override // k60.AbstractC17690b
    /* renamed from: b */
    public LoginType mo57619b() {
        return this.f52511c;
    }

    @Override // k60.AbstractC17690b
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractC17690b.b mo57618a() {
        return this.f52512d;
    }
}
