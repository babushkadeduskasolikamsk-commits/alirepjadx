package ua0;

import java.lang.annotation.Annotation;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;

/* renamed from: ua0.i0 */
/* loaded from: classes3.dex */
public abstract class AbstractC22117i0 {
    /* renamed from: a */
    public static final InterfaceC20417b m70532a(String serialName, Enum[] values, String[] names, Annotation[][] entryAnnotations, Annotation[] annotationArr) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(entryAnnotations, "entryAnnotations");
        C22102f0 c22102f0 = new C22102f0(serialName, values.length);
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                c22102f0.m70511w(annotation);
            }
        }
        int length = values.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            Enum r42 = values[i11];
            int i13 = i12 + 1;
            String strName = (String) ArraysKt.getOrNull(names, i12);
            if (strName == null) {
                strName = r42.name();
            }
            C22109g2.m70501p(c22102f0, strName, false, 2, null);
            Annotation[] annotationArr2 = (Annotation[]) ArraysKt.getOrNull(entryAnnotations, i12);
            if (annotationArr2 != null) {
                for (Annotation annotation2 : annotationArr2) {
                    c22102f0.m70510v(annotation2);
                }
            }
            i11++;
            i12 = i13;
        }
        return new C22112h0(serialName, values, c22102f0);
    }

    /* renamed from: b */
    public static final InterfaceC20417b m70533b(String serialName, Enum[] values) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        return new C22112h0(serialName, values);
    }
}
