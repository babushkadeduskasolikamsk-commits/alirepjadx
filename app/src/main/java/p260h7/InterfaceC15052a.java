package p260h7;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.net.GdmNetApiImpl;
import com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.HashMap;

/* renamed from: h7.a */
/* loaded from: classes.dex */
public interface InterfaceC15052a {

    /* renamed from: h7.a$a */
    public static class a {

        /* renamed from: a */
        public static HashMap f44572a = new HashMap();

        /* renamed from: a */
        public static synchronized InterfaceC15052a m52599a(String str) {
            InterfaceC15052a gdmNetApiImpl;
            if (str != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        str = "com.alibaba.aliexpress.gundam.ocean.net.GdmNetApiImpl";
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                str = "com.alibaba.aliexpress.gundam.ocean.net.GdmNetApiImpl";
            }
            InterfaceC15052a interfaceC15052a = (InterfaceC15052a) f44572a.get(str);
            if (interfaceC15052a != null) {
                return interfaceC15052a;
            }
            try {
                gdmNetApiImpl = (InterfaceC15052a) Class.forName(str).newInstance();
            } catch (Exception e11) {
                AbstractC8190i.m30866d("network.GdmNet", e11, new Object[0]);
                gdmNetApiImpl = new GdmNetApiImpl();
            }
            if (gdmNetApiImpl != null) {
                f44572a.put(str, gdmNetApiImpl);
            }
            return gdmNetApiImpl;
        }
    }

    /* renamed from: a */
    Object mo17112a(AbstractC4077e abstractC4077e);

    /* renamed from: b */
    boolean mo17113b(AbstractC4077e abstractC4077e);
}
