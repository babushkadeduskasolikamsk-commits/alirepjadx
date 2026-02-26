package p470or;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.adjust.sdk.Constants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: or.a */
/* loaded from: classes.dex */
public abstract class AbstractC19845a {

    /* renamed from: c */
    public static final d f58583c = new d(null);

    /* renamed from: a */
    public final String f58584a;

    /* renamed from: b */
    public final String f58585b;

    /* renamed from: or.a$a */
    /* loaded from: classes4.dex */
    public static final class a extends AbstractC19845a {

        /* renamed from: e */
        public static final C23804a f58586e = new C23804a(null);

        /* renamed from: d */
        public final String f58587d;

        /* renamed from: or.a$a$a, reason: collision with other inner class name */
        public static final class C23804a {
            public /* synthetic */ C23804a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final a m64076a(Bundle bundle, String str) {
                String string = bundle != null ? bundle.getString("url") : null;
                if (string == null) {
                    string = "";
                }
                return new a(string, str);
            }

            public C23804a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String url, String str) {
            super("aer_web_view", str, null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.f58587d = url;
        }

        @Override // p470or.AbstractC19845a
        /* renamed from: c */
        public Bundle mo64074c() {
            Bundle bundleMo64074c = super.mo64074c();
            bundleMo64074c.putString("url", this.f58587d);
            return bundleMo64074c;
        }

        /* renamed from: d */
        public final String m64075d() {
            return this.f58587d;
        }
    }

    /* renamed from: or.a$b */
    /* loaded from: classes4.dex */
    public static final class b extends AbstractC19845a {

        /* renamed from: d */
        public static final a f58588d = new a(null);

        /* renamed from: or.a$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        public b(String str) {
            super("cart", str, null);
        }
    }

    /* renamed from: or.a$c */
    /* loaded from: classes4.dex */
    public static final class c extends AbstractC19845a {

        /* renamed from: e */
        public static final a f58589e = new a(null);

        /* renamed from: d */
        public final Bundle f58590d;

        /* renamed from: or.a$c$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        public c(Bundle bundle, String str) {
            super("category_result", str, null);
            this.f58590d = bundle;
        }

        @Override // p470or.AbstractC19845a
        /* renamed from: c */
        public Bundle mo64074c() {
            Bundle bundleMo64074c = super.mo64074c();
            Bundle bundle = this.f58590d;
            if (bundle != null) {
                bundleMo64074c.putParcelable("extras", bundle);
            }
            return bundleMo64074c;
        }

        /* renamed from: d */
        public final Bundle m64077d() {
            Bundle bundle = this.f58590d;
            return bundle == null ? new Bundle() : bundle;
        }
    }

    /* renamed from: or.a$d */
    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractC19845a m64078a(Intent intent) {
            Uri data;
            String string;
            if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.VIEW") && (data = intent.getData()) != null && (string = data.toString()) != null && StringsKt.startsWith$default(string, "alitab://", false, 2, (Object) null)) {
                return m64079b(intent.getExtras());
            }
            return null;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: b */
        public final AbstractC19845a m64079b(Bundle bundle) {
            Bundle bundle2;
            String string;
            if (bundle == null || (bundle2 = bundle.getBundle("nav_tab_data")) == null || (string = bundle2.getString("screen")) == null) {
                return null;
            }
            String string2 = bundle2.getString(Constants.DEEPLINK);
            switch (string.hashCode()) {
                case -1863356540:
                    if (string.equals("suggest")) {
                        return g.f58595e.m64085a(bundle2, string2);
                    }
                    return null;
                case 110844:
                    if (string.equals("pdp")) {
                        return e.f58591e.m64081a(bundle2, string2);
                    }
                    return null;
                case 3046176:
                    if (string.equals("cart")) {
                        return new b(string2);
                    }
                    return null;
                case 1272044801:
                    if (string.equals("aer_web_view")) {
                        return a.f58586e.m64076a(bundle2, string2);
                    }
                    return null;
                case 1425879700:
                    if (string.equals("search_result")) {
                        return f.f58593e.m64083a(bundle2, string2);
                    }
                    return null;
                default:
                    return null;
            }
        }

        public d() {
        }
    }

    /* renamed from: or.a$e */
    /* loaded from: classes4.dex */
    public static final class e extends AbstractC19845a {

        /* renamed from: e */
        public static final a f58591e = new a(null);

        /* renamed from: d */
        public final Bundle f58592d;

        /* renamed from: or.a$e$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final e m64081a(Bundle data, String str) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new e(data.getBundle("extras"), str);
            }

            public a() {
            }
        }

        public e(Bundle bundle, String str) {
            super("pdp", str, null);
            this.f58592d = bundle;
        }

        @Override // p470or.AbstractC19845a
        /* renamed from: c */
        public Bundle mo64074c() {
            Bundle bundleMo64074c = super.mo64074c();
            bundleMo64074c.putParcelable("extras", this.f58592d);
            return bundleMo64074c;
        }

        /* renamed from: d */
        public final Bundle m64080d() {
            Bundle bundle = this.f58592d;
            return bundle == null ? new Bundle() : bundle;
        }
    }

    /* renamed from: or.a$f */
    /* loaded from: classes4.dex */
    public static final class f extends AbstractC19845a {

        /* renamed from: e */
        public static final a f58593e = new a(null);

        /* renamed from: d */
        public final Bundle f58594d;

        /* renamed from: or.a$f$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final f m64083a(Bundle bundle, String str) {
                return new f(bundle != null ? bundle.getBundle("extras") : null, str);
            }

            public a() {
            }
        }

        public f(Bundle bundle, String str) {
            super("search_result", str, null);
            this.f58594d = bundle;
        }

        @Override // p470or.AbstractC19845a
        /* renamed from: c */
        public Bundle mo64074c() {
            Bundle bundleMo64074c = super.mo64074c();
            Bundle bundle = this.f58594d;
            if (bundle != null) {
                bundleMo64074c.putParcelable("extras", bundle);
            }
            return bundleMo64074c;
        }

        /* renamed from: d */
        public final Bundle m64082d() {
            Bundle bundle = this.f58594d;
            return bundle == null ? new Bundle() : bundle;
        }
    }

    /* renamed from: or.a$g */
    /* loaded from: classes4.dex */
    public static final class g extends AbstractC19845a {

        /* renamed from: e */
        public static final a f58595e = new a(null);

        /* renamed from: d */
        public final Bundle f58596d;

        /* renamed from: or.a$g$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final g m64085a(Bundle bundle, String str) {
                return new g(bundle != null ? bundle.getBundle("extras") : null, str);
            }

            public a() {
            }
        }

        public g(Bundle bundle, String str) {
            super("suggest", str, null);
            this.f58596d = bundle;
        }

        @Override // p470or.AbstractC19845a
        /* renamed from: c */
        public Bundle mo64074c() {
            Bundle bundleMo64074c = super.mo64074c();
            Bundle bundle = this.f58596d;
            if (bundle != null) {
                bundleMo64074c.putParcelable("extras", bundle);
            }
            return bundleMo64074c;
        }

        /* renamed from: d */
        public final Bundle m64084d() {
            Bundle bundle = this.f58596d;
            return bundle == null ? new Bundle() : bundle;
        }
    }

    public /* synthetic */ AbstractC19845a(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    /* renamed from: a */
    public final String m64072a() {
        return this.f58585b;
    }

    /* renamed from: b */
    public final Bundle m64073b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBoolean("handleExternalUrl", false);
        bundle.putBundle("nav_tab_data", mo64074c());
        return bundle;
    }

    /* renamed from: c */
    public Bundle mo64074c() {
        Bundle bundle = new Bundle();
        bundle.putString("screen", this.f58584a);
        bundle.putString(Constants.DEEPLINK, this.f58585b);
        return bundle;
    }

    public AbstractC19845a(String str, String str2) {
        this.f58584a = str;
        this.f58585b = str2;
    }
}
