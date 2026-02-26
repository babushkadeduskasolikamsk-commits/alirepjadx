package androidx.room.util;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3286e;

/* renamed from: androidx.room.util.j */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2752j {
    /* renamed from: a */
    public static final int m13041a(InterfaceC3286e interfaceC3286e, String name) {
        Intrinsics.checkNotNullParameter(interfaceC3286e, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        int columnCount = interfaceC3286e.getColumnCount();
        for (int i11 = 0; i11 < columnCount; i11++) {
            if (Intrinsics.areEqual(name, interfaceC3286e.getColumnName(i11))) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public static final int m13042b(InterfaceC3286e stmt, String name) {
        Intrinsics.checkNotNullParameter(stmt, "stmt");
        Intrinsics.checkNotNullParameter(name, "name");
        int iM13038a = AbstractC2751i.m13038a(stmt, name);
        if (iM13038a >= 0) {
            return iM13038a;
        }
        int columnCount = stmt.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i11 = 0; i11 < columnCount; i11++) {
            arrayList.add(stmt.getColumnName(i11));
        }
        throw new IllegalArgumentException("Column '" + name + "' does not exist. Available columns: [" + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null) + ']');
    }
}
