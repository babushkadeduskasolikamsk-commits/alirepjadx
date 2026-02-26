package androidx.navigation;

import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.navigation.h */
/* loaded from: classes3.dex */
public class C2253h {

    /* renamed from: a */
    public final Uri f8198a;

    /* renamed from: b */
    public final String f8199b;

    /* renamed from: c */
    public final String f8200c;

    /* renamed from: androidx.navigation.h$a */
    public static final class a {

        /* renamed from: d */
        public static final C23500a f8201d = new C23500a(null);

        /* renamed from: a */
        public Uri f8202a;

        /* renamed from: b */
        public String f8203b;

        /* renamed from: c */
        public String f8204c;

        /* renamed from: androidx.navigation.h$a$a, reason: collision with other inner class name */
        public static final class C23500a {
            public /* synthetic */ C23500a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final a m10802a(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                a aVar = new a(null);
                aVar.m10801b(uri);
                return aVar;
            }

            public C23500a() {
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C2253h m10800a() {
            return new C2253h(this.f8202a, this.f8203b, this.f8204c);
        }

        /* renamed from: b */
        public final a m10801b(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.f8202a = uri;
            return this;
        }

        public a() {
        }
    }

    public C2253h(Uri uri, String str, String str2) {
        this.f8198a = uri;
        this.f8199b = str;
        this.f8200c = str2;
    }

    /* renamed from: a */
    public String m10797a() {
        return this.f8199b;
    }

    /* renamed from: b */
    public String m10798b() {
        return this.f8200c;
    }

    /* renamed from: c */
    public Uri m10799c() {
        return this.f8198a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("NavDeepLinkRequest");
        sb2.append("{");
        if (m10799c() != null) {
            sb2.append(" uri=");
            sb2.append(String.valueOf(m10799c()));
        }
        if (m10797a() != null) {
            sb2.append(" action=");
            sb2.append(m10797a());
        }
        if (m10798b() != null) {
            sb2.append(" mimetype=");
            sb2.append(m10798b());
        }
        sb2.append(" }");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2253h(Intent intent) {
        this(intent.getData(), intent.getAction(), intent.getType());
        Intrinsics.checkNotNullParameter(intent, "intent");
    }
}
