package p601s5;

import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import java.util.HashMap;
import java.util.Map;
import p383l5.C18868c;
import p544r5.AbstractC20664b;

/* renamed from: s5.k */
/* loaded from: classes3.dex */
public abstract class AbstractC21438k {

    /* renamed from: a */
    public static Map f63474a;

    static {
        HashMap map = new HashMap();
        f63474a = map;
        map.put("tpatch", 3);
        f63474a.put("so", 3);
        f63474a.put("json", 3);
        f63474a.put("html", 4);
        f63474a.put("htm", 4);
        f63474a.put("css", 5);
        f63474a.put("js", 5);
        f63474a.put("webp", 6);
        f63474a.put("png", 6);
        f63474a.put("jpg", 6);
        f63474a.put("do", 6);
        f63474a.put(AddressConverterKt.EXTRA_ZIP_CODE, Integer.valueOf(AbstractC20664b.c.f60847c));
        f63474a.put("bin", Integer.valueOf(AbstractC20664b.c.f60847c));
        f63474a.put("apk", Integer.valueOf(AbstractC20664b.c.f60847c));
    }

    /* renamed from: a */
    public static int m68847a(C18868c c18868c) {
        Integer num;
        if (c18868c == null) {
            throw new NullPointerException("url is null!");
        }
        if (c18868c.m60608g().containsKey("x-pv")) {
            return 1;
        }
        String strM68811i = AbstractC21432e.m68811i(c18868c.m60611j().m68824h());
        if (strM68811i == null || (num = (Integer) f63474a.get(strM68811i)) == null) {
            return 6;
        }
        return num.intValue();
    }
}
