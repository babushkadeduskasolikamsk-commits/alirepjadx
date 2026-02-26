package kr;

import android.content.Context;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;

/* renamed from: kr.a */
/* loaded from: classes.dex */
public abstract class AbstractC18761a {

    /* renamed from: a */
    public static String f54333a = "Network.accs";

    /* renamed from: a */
    public static void m60374a(Context context) {
        AbstractC8190i.m30863a(f54333a, "accs bind user..", new Object[0]);
        if (context == null) {
            return;
        }
        try {
            C7039f c7039f = C7039f.f22165a;
            if (c7039f.mo26839a()) {
                LoginInfo loginInfoM26850i = c7039f.m26850i();
                AbstractC8190i.m30863a(f54333a, "accs loginInfo.aliId " + loginInfoM26850i.aliId, new Object[0]);
                if (AbstractC8194m.m30883d(loginInfoM26850i.aliId)) {
                    m60375b();
                } else {
                    GdmNetConfig.m16970X(context, loginInfoM26850i.accessToken, loginInfoM26850i.accountId, loginInfoM26850i.aliId);
                }
            }
        } catch (Exception e11) {
            AbstractC8190i.m30865c(f54333a, e11.toString(), new Object[0]);
        }
    }

    /* renamed from: b */
    public static void m60375b() {
        AbstractC8190i.m30863a(f54333a, "accs checkBindAliId..", new Object[0]);
        try {
            C7039f c7039f = C7039f.f22165a;
            if (!c7039f.mo26839a()) {
                AbstractC8190i.m30863a(f54333a, "not login..", new Object[0]);
                return;
            }
            LoginInfo loginInfoM26850i = c7039f.m26850i();
            AbstractC8190i.m30863a(f54333a, "accs loginInfo.aliId " + loginInfoM26850i.aliId, new Object[0]);
            if (AbstractC8194m.m30883d(loginInfoM26850i.aliId)) {
                return;
            }
            GdmNetConfig.m16970X(AbstractC8160a.m30717b(), loginInfoM26850i.accessToken, loginInfoM26850i.accountId, loginInfoM26850i.aliId);
        } catch (Exception e11) {
            AbstractC8190i.m30865c(f54333a, e11.toString(), new Object[0]);
        }
    }
}
