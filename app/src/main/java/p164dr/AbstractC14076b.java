package p164dr;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.aliexpress.aer.login.user.data.C7039f;
import com.taobao.statistic.TBS;

/* renamed from: dr.b */
/* loaded from: classes.dex */
public abstract class AbstractC14076b {
    /* renamed from: a */
    public static void m49740a() {
        try {
            C7039f c7039f = C7039f.f22165a;
            if (c7039f.mo26839a()) {
                LoginInfo loginInfoM26850i = c7039f.m26850i();
                TBS.updateUserAccount(loginInfoM26850i.loginId, loginInfoM26850i.adminSeq);
            }
        } catch (Throwable unused) {
        }
    }
}
