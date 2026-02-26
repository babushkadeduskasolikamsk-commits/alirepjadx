package p416mi;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: mi.g */
/* loaded from: classes4.dex */
public abstract class AbstractC19183g {
    /* renamed from: a */
    public static final Integer m61490a(GdmOceanServerHeaderException gdmOceanServerHeaderException) {
        Intrinsics.checkNotNullParameter(gdmOceanServerHeaderException, "<this>");
        String str = gdmOceanServerHeaderException.serverErrorCode;
        if (str != null) {
            if (!Intrinsics.areEqual(gdmOceanServerHeaderException.code, "500")) {
                str = null;
            }
            if (str != null) {
                return StringsKt.toIntOrNull(str);
            }
        }
        return null;
    }
}
