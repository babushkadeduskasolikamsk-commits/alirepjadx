package p035b7;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.aliexpress.gundam.netengine.Method;
import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: b7.c */
/* loaded from: classes3.dex */
public abstract class AbstractC3312c {
    /* renamed from: a */
    public static String m14992a(Method method, C3310a c3310a, ArrayList arrayList) {
        StringBuffer stringBuffer = new StringBuffer();
        if (method == null || c3310a == null) {
            stringBuffer.append("null");
        } else {
            stringBuffer.append(method);
            stringBuffer.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            stringBuffer.append(c3310a.f11739a);
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            boolean z11 = true;
            while (it.hasNext()) {
                NameValuePair nameValuePair = (NameValuePair) it.next();
                if (z11) {
                    stringBuffer.append(WVUtils.URL_DATA_CHAR);
                } else {
                    stringBuffer.append("&");
                }
                stringBuffer.append(nameValuePair.getName());
                stringBuffer.append("=");
                stringBuffer.append(nameValuePair.getValue());
                z11 = false;
            }
        }
        stringBuffer.append(" ip:");
        stringBuffer.append(c3310a.f11745g);
        return stringBuffer.toString();
    }
}
