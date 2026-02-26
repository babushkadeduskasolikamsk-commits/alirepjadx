package pk;

import com.aliexpress.aer.login.tools.AbstractC5775f;
import com.aliexpress.aer.login.tools.dto.PhoneMasksDto;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pk.j */
/* loaded from: classes4.dex */
public abstract class AbstractC20239j {
    /* renamed from: a */
    public static final PhoneMask m64779a(List list, String countryCode) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((PhoneMask) next).getPhoneCodeWithoutPlus(), countryCode)) {
                break;
            }
        }
        return (PhoneMask) next;
    }

    /* renamed from: b */
    public static final PhoneMask m64780b(PhoneMasksDto.PhoneMaskDto phoneMaskDto) {
        Intrinsics.checkNotNullParameter(phoneMaskDto, "<this>");
        return new PhoneMask(AbstractC5775f.m23276c(phoneMaskDto.getCode()), phoneMaskDto.getMask());
    }
}
