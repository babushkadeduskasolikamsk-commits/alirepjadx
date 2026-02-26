package pn;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: pn.c */
/* loaded from: classes4.dex */
public final class C20254c implements InterfaceC20256e {

    /* renamed from: a */
    public static final a f59563a = new a(null);

    /* renamed from: b */
    public static final String[] f59564b = {"aliexpress.ru", "aliexpress.com", "taobao.com"};

    /* renamed from: c */
    public static final String[] f59565c = {"aliexpress"};

    /* renamed from: pn.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: c */
    public static final void m64818c(Context context, Uri uri) {
        Nav.m30740h(context).m30748B(uri);
    }

    @Override // pn.InterfaceC20256e
    /* renamed from: a */
    public Uri mo64816a(final Context context, final Uri uri) {
        boolean z11;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        boolean z12 = false;
        for (String str : f59564b) {
            if (!Intrinsics.areEqual(uri.getHost(), str)) {
                String host = uri.getHost();
                if (host != null) {
                    if (StringsKt.endsWith$default(host, "." + str, false, 2, (Object) null)) {
                    }
                }
            }
            z11 = true;
        }
        z11 = false;
        String[] strArr = f59565c;
        int length = strArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            if (Intrinsics.areEqual(uri.getScheme(), strArr[i11])) {
                z12 = true;
                break;
            }
            i11++;
        }
        if (!z11 && !z12) {
            return uri;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: pn.b
            @Override // java.lang.Runnable
            public final void run() {
                C20254c.m64818c(context, uri);
            }
        });
        return uri;
    }
}
