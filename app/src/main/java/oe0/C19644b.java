package oe0;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: oe0.b */
/* loaded from: classes6.dex */
public final class C19644b {

    /* renamed from: a */
    public static final C19644b f57605a = new C19644b();

    /* renamed from: a */
    public final boolean m62735a(List list, int i11) {
        return list.size() >= i11;
    }

    /* renamed from: b */
    public final String m62736b(int i11, String lang, List plurals) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(plurals, "plurals");
        int iHashCode = lang.hashCode();
        if (iHashCode != -1849700531) {
            if (iHashCode == -1849700121) {
                if (!lang.equals("pluralRu")) {
                    return "";
                }
                if (!m62735a(plurals, 3)) {
                    i11 = 0;
                }
                return m62738d(i11, plurals);
            }
            if (iHashCode != -1849700023 || !lang.equals("pluralUz")) {
                return "";
            }
        } else if (!lang.equals("pluralEn")) {
            return "";
        }
        if (!m62735a(plurals, 2)) {
            i11 = 0;
        }
        return m62737c(i11, plurals);
    }

    /* renamed from: c */
    public final String m62737c(int i11, List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("size of plurals must be at least 2 for En language");
        }
        return (String) (i11 == 1 ? list.get(0) : list.get(1));
    }

    /* renamed from: d */
    public final String m62738d(int i11, List list) {
        int i12;
        if (list.size() != 3) {
            throw new IllegalArgumentException("size of plurals must be 3 for Ru language");
        }
        int i13 = i11 % 10;
        return (i13 != 1 || i11 % 100 == 11) ? (2 > i13 || i13 >= 5 || ((i12 = i11 % 100) >= 10 && i12 < 20)) ? (String) list.get(2) : (String) list.get(1) : (String) list.get(0);
    }
}
