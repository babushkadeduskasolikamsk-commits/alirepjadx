package p829zv;

import android.os.Bundle;
import android.support.v4.media.AbstractC0272a;
import android.util.Log;

/* renamed from: zv.c */
/* loaded from: classes4.dex */
public class C23450c {

    /* renamed from: zv.c$a */
    public static class a {
        /* renamed from: a */
        public static C23450c m74205a(Bundle bundle) {
            C23450c c23450c = new C23450c();
            String string = bundle.getString("_dyobject_identifier_");
            if (string != null && string.length() > 0) {
                try {
                    if (string.contains("sdk")) {
                        string = string.replace("sdk", "sdk.account");
                    }
                    AbstractC0272a.m854a(Class.forName(string).newInstance());
                    throw null;
                } catch (Exception e11) {
                    Log.e("AWEME.SDK.TikTokMediaContent", "get media object from bundle failed: unknown ident " + string + ", ex = " + e11.getMessage());
                }
            }
            return c23450c;
        }

        /* renamed from: b */
        public static Bundle m74206b(C23450c c23450c, boolean z11) {
            Bundle bundle = new Bundle();
            c23450c.getClass();
            return bundle;
        }
    }

    /* renamed from: a */
    public final boolean m74204a() {
        throw null;
    }
}
