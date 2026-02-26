package androidx.room.util;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p032b4.InterfaceC3286e;

/* renamed from: androidx.room.util.k */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2753k {
    /* renamed from: a */
    public static final int m13043a(InterfaceC3286e interfaceC3286e, String name) {
        Intrinsics.checkNotNullParameter(interfaceC3286e, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        int iM13039b = AbstractC2751i.m13039b(interfaceC3286e, name);
        if (iM13039b >= 0) {
            return iM13039b;
        }
        int iM13039b2 = AbstractC2751i.m13039b(interfaceC3286e, '`' + name + '`');
        return iM13039b2 >= 0 ? iM13039b2 : m13044b(interfaceC3286e, name);
    }

    /* renamed from: b */
    public static final int m13044b(InterfaceC3286e interfaceC3286e, String str) {
        if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
            int columnCount = interfaceC3286e.getColumnCount();
            String str2 = '.' + str;
            String str3 = '.' + str + '`';
            for (int i11 = 0; i11 < columnCount; i11++) {
                String columnName = interfaceC3286e.getColumnName(i11);
                if (columnName.length() >= str.length() + 2 && (StringsKt.endsWith$default(columnName, str2, false, 2, (Object) null) || (columnName.charAt(0) == '`' && StringsKt.endsWith$default(columnName, str3, false, 2, (Object) null)))) {
                    return i11;
                }
            }
        }
        return -1;
    }
}
