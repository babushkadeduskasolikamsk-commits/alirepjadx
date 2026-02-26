package p802z2;

import android.os.Build;
import android.text.Html;
import android.text.Spanned;

/* renamed from: z2.b */
/* loaded from: classes3.dex */
public abstract class AbstractC23300b {

    /* renamed from: z2.b$a */
    public static class a {
        /* renamed from: a */
        public static Spanned m73719a(String str, int i11) {
            return Html.fromHtml(str, i11);
        }
    }

    /* renamed from: a */
    public static Spanned m73718a(String str, int i11) {
        return Build.VERSION.SDK_INT >= 24 ? a.m73719a(str, i11) : Html.fromHtml(str);
    }
}
