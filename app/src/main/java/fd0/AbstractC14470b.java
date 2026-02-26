package fd0;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.adjust.sdk.Constants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: fd0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC14470b {

    /* renamed from: c */
    public static final a f42816c = new a(null);

    /* renamed from: a */
    public final String f42817a;

    /* renamed from: b */
    public final String f42818b;

    /* renamed from: fd0.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractC14470b m50944a(Intent intent) {
            Uri data;
            String string;
            if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.VIEW") && (data = intent.getData()) != null && (string = data.toString()) != null && StringsKt.startsWith$default(string, "alipromotions://", false, 2, (Object) null)) {
                return m50945b(intent.getExtras());
            }
            return null;
        }

        /* renamed from: b */
        public final AbstractC14470b m50945b(Bundle bundle) {
            Bundle bundle2;
            String string;
            if (bundle == null || (bundle2 = bundle.getBundle("nav_screen_data")) == null || (string = bundle2.getString("screen")) == null) {
                return null;
            }
            String string2 = bundle2.getString(Constants.DEEPLINK);
            if (Intrinsics.areEqual(string, "promotions")) {
                return b.f42819d.m50946a(string2);
            }
            return null;
        }

        public a() {
        }
    }

    /* renamed from: fd0.b$b */
    /* loaded from: classes6.dex */
    public static final class b extends AbstractC14470b {

        /* renamed from: d */
        public static final a f42819d = new a(null);

        /* renamed from: fd0.b$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final b m50946a(String str) {
                return new b(str);
            }

            public a() {
            }
        }

        public b(String str) {
            super("promotions", str, null);
        }
    }

    public /* synthetic */ AbstractC14470b(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    /* renamed from: a */
    public final String m50941a() {
        return this.f42818b;
    }

    /* renamed from: b */
    public final void m50942b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putBundle("nav_screen_data", m50943c());
    }

    /* renamed from: c */
    public Bundle m50943c() {
        Bundle bundle = new Bundle();
        bundle.putString("screen", this.f42817a);
        bundle.putString(Constants.DEEPLINK, this.f42818b);
        return bundle;
    }

    public AbstractC14470b(String str, String str2) {
        this.f42817a = str;
        this.f42818b = str2;
    }
}
