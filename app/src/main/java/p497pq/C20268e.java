package p497pq;

import android.net.Uri;
import com.adjust.sdk.Constants;
import kotlin.collections.ArraysKt;

/* renamed from: pq.e */
/* loaded from: classes4.dex */
public final class C20268e {

    /* renamed from: a */
    public static final C20268e f59631a = new C20268e();

    /* renamed from: b */
    public static final String[] f59632b = {Constants.AUTHORITY, "trk.mail.ru", "vyxy.adj.st"};

    /* renamed from: a */
    public final boolean m64874a(String str) {
        if (str == null) {
            return false;
        }
        try {
            return ArraysKt.contains(f59632b, Uri.parse(str).getHost());
        } catch (Exception unused) {
            return false;
        }
    }
}
