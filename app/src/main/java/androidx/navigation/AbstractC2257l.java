package androidx.navigation;

import androidx.navigation.AbstractC2262q;

/* renamed from: androidx.navigation.l */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2257l {
    /* renamed from: a */
    public static /* synthetic */ AbstractC2262q m10813a(AbstractC2262q.l lVar, String str, String str2) {
        if (str == null || !str.startsWith("java")) {
            return lVar.m10896a(str, str2);
        }
        try {
            return lVar.m10896a("j$" + str.substring(4), str2);
        } catch (RuntimeException e11) {
            if (e11.getCause() instanceof ClassNotFoundException) {
                return lVar.m10896a(str, str2);
            }
            throw e11;
        }
    }
}
