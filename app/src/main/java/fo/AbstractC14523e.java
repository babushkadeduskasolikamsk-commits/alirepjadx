package fo;

import com.aliexpress.aer.webview.domain.interceptors.InterceptionError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fo.e */
/* loaded from: classes4.dex */
public abstract class AbstractC14523e {

    /* renamed from: fo.e$a */
    public static final class a extends AbstractC14523e {

        /* renamed from: a */
        public final String f42907a;

        /* renamed from: b */
        public final InterceptionError f42908b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String url, InterceptionError error) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(error, "error");
            this.f42907a = url;
            this.f42908b = error;
        }

        /* renamed from: a */
        public final InterceptionError m51091a() {
            return this.f42908b;
        }

        /* renamed from: b */
        public final String m51092b() {
            return this.f42907a;
        }
    }

    /* renamed from: fo.e$b */
    public static final class b extends AbstractC14523e {

        /* renamed from: a */
        public static final b f42909a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 1962972563;
        }

        public String toString() {
            return "Handled";
        }
    }

    /* renamed from: fo.e$c */
    public static final class c extends AbstractC14523e {

        /* renamed from: a */
        public static final c f42910a = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 1579699711;
        }

        public String toString() {
            return "LoadInAerWebView";
        }
    }

    /* renamed from: fo.e$d */
    public static final class d extends AbstractC14523e {

        /* renamed from: a */
        public static final d f42911a = new d();

        public d() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof d);
        }

        public int hashCode() {
            return 1668016193;
        }

        public String toString() {
            return "None";
        }
    }

    /* renamed from: fo.e$e */
    public static final class e extends AbstractC14523e {

        /* renamed from: a */
        public final String f42912a;

        /* renamed from: b */
        public final String f42913b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String reason, String url) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(url, "url");
            this.f42912a = reason;
            this.f42913b = url;
        }

        /* renamed from: a */
        public final String m51093a() {
            return this.f42912a;
        }

        /* renamed from: b */
        public final String m51094b() {
            return this.f42913b;
        }
    }

    /* renamed from: fo.e$f */
    public static final class f extends AbstractC14523e {

        /* renamed from: a */
        public final String f42914a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.f42914a = url;
        }

        /* renamed from: a */
        public final String m51095a() {
            return this.f42914a;
        }
    }

    public /* synthetic */ AbstractC14523e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC14523e() {
    }
}
