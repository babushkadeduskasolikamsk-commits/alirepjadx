package p690vy;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: vy.c */
/* loaded from: classes.dex */
public abstract class AbstractC22597c {
    /* renamed from: a */
    public static final boolean m72000a(List list, List data) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        if (list.size() < data.size()) {
            return false;
        }
        int size = data.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!Intrinsics.areEqual(list.get(i11), data.get(i11))) {
                return false;
            }
        }
        return true;
    }
}
