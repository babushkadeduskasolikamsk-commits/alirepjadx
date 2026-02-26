package p324j7;

import android.content.Context;
import java.util.ArrayList;

/* renamed from: j7.a */
/* loaded from: classes3.dex */
public abstract class AbstractC17444a {
    /* renamed from: a */
    public static String m56983a() {
        return "_aop_signature";
    }

    /* renamed from: b */
    public static String m56984b(Context context, String str, String str2, ArrayList arrayList) {
        int iIndexOf = str2.indexOf("param2");
        if (iIndexOf != -1) {
            str2 = str2.substring(iIndexOf);
        }
        if (str2 != null) {
            return AbstractC17445b.m56986b(context.getApplicationContext(), str, str2, arrayList);
        }
        return null;
    }
}
