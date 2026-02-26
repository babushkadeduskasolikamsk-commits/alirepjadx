package p796yx;

import androidx.collection.AbstractC1391h;
import androidx.collection.C1403q;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* renamed from: yx.b */
/* loaded from: classes.dex */
public abstract class AbstractC23266b {
    /* renamed from: a */
    public static final String m73633a(String str) {
        MatchResult matchResultFind$default = Regex.find$default(new Regex("((\\d+\\.?)+)"), str, 0, 2, null);
        String value = matchResultFind$default != null ? matchResultFind$default.getValue() : null;
        return value == null ? "" : value;
    }

    /* renamed from: b */
    public static final boolean m73634b(String str, String other) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (StringsKt.isBlank(other)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (str.length() == 0) {
            return false;
        }
        AbstractC1391h abstractC1391hM73635c = m73635c(str);
        AbstractC1391h abstractC1391hM73635c2 = m73635c(other);
        int iM5525b = abstractC1391hM73635c.m5525b();
        int iM5525b2 = abstractC1391hM73635c2.m5525b();
        int iMax = Math.max(iM5525b, iM5525b2);
        for (int i11 = 0; i11 < iMax; i11++) {
            if (i11 >= iM5525b) {
                return false;
            }
            if (i11 >= iM5525b2) {
                return true;
            }
            if (abstractC1391hM73635c.m5524a(i11) != abstractC1391hM73635c2.m5524a(i11)) {
                return abstractC1391hM73635c.m5524a(i11) > abstractC1391hM73635c2.m5524a(i11);
            }
        }
        return true;
    }

    /* renamed from: c */
    public static final AbstractC1391h m73635c(String str) {
        C1403q c1403q = new C1403q(0, 1, null);
        Iterator it = StringsKt.split$default((CharSequence) m73633a(str), new String[]{"."}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
            if (intOrNull == null) {
                throw new IllegalArgumentException((c1403q + " is invalid. Version must contain only digits and '.'").toString());
            }
            c1403q.m5573e(intOrNull.intValue());
        }
        return c1403q;
    }
}
