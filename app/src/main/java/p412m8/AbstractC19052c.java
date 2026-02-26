package p412m8;

import android.content.Context;
import android.text.TextUtils;
import p261h8.AbstractC15061f;

/* renamed from: m8.c */
/* loaded from: classes4.dex */
public abstract class AbstractC19052c {
    /* renamed from: a */
    public static int m61087a(Context context, String str) {
        return m61088b(context, str, 0);
    }

    /* renamed from: b */
    public static int m61088b(Context context, String str, int i11) {
        try {
            return TextUtils.isEmpty(str) ? i11 : (str.charAt(str.length() + (-1)) > '9' || str.charAt(str.length() + (-1)) < '0') ? str.endsWith("px") ? (int) AbstractC19055f.m61099c(str.substring(0, str.length() - 2), i11) : str.endsWith("dp") ? AbstractC19050a.m61076b(context, AbstractC19055f.m61099c(str.substring(0, str.length() - 2), i11)) : str.endsWith("pt") ? AbstractC19050a.m61076b(context, AbstractC19055f.m61099c(str.substring(0, str.length() - 2), i11)) : AbstractC19050a.m61076b(context, AbstractC19055f.m61099c(str.substring(0, str.length()), i11)) : AbstractC19050a.m61076b(context, AbstractC19055f.m61099c(str.substring(0, str.length()), i11));
        } catch (Exception e11) {
            AbstractC15061f.m52608a("DimensionUtil", e11.getMessage(), new Object[0]);
            return i11;
        }
    }
}
