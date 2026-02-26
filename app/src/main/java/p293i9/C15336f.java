package p293i9;

import android.content.Context;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import com.p129ut.mini.core.sign.IUTRequestAuthentication;
import com.p129ut.mini.core.sign.UTBaseRequestAuthentication;
import com.p129ut.mini.core.sign.UTSecurityThridRequestAuthentication;
import com.taobao.mtop.wvplugin.ANetBridge;
import java.lang.reflect.Method;
import p326j9.AbstractC17461k;
import p773y8.C23156d;

/* renamed from: i9.f */
/* loaded from: classes4.dex */
public class C15336f {

    /* renamed from: i */
    public static volatile C15336f f45370i;

    /* renamed from: a */
    public Object f45371a = null;

    /* renamed from: b */
    public Object f45372b = null;

    /* renamed from: c */
    public Method f45373c = null;

    /* renamed from: d */
    public Object f45374d = null;

    /* renamed from: e */
    public Method f45375e = null;

    /* renamed from: f */
    public Method f45376f = null;

    /* renamed from: g */
    public boolean f45377g = false;

    /* renamed from: h */
    public String f45378h = "";

    /* renamed from: c */
    public static C15336f m53347c() {
        C15336f c15336f;
        if (f45370i != null) {
            return f45370i;
        }
        synchronized (C15336f.class) {
            try {
                if (f45370i == null) {
                    f45370i = new C15336f();
                    f45370i.m53350d();
                }
                c15336f = f45370i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c15336f;
    }

    /* renamed from: a */
    public byte[] m53348a(String str) {
        Object obj;
        Method method = this.f45376f;
        if (method != null && (obj = this.f45374d) != null) {
            try {
                Object objInvoke = method.invoke(obj, str);
                if (objInvoke == null) {
                    return null;
                }
                return (byte[]) objInvoke;
            } catch (Throwable th2) {
                AbstractC17461k.m57051h(null, th2, new Object[0]);
            }
        }
        return null;
    }

    /* renamed from: b */
    public boolean m53349b() {
        AbstractC17461k.m57049f("", "mInitSecurityCheck", Boolean.valueOf(this.f45377g));
        return this.f45377g;
    }

    /* renamed from: d */
    public final synchronized void m53350d() {
        AbstractC17461k.m57047d();
        try {
            IUTRequestAuthentication iUTRequestAuthenticationM73392v = C23156d.m73331o().m73392v();
            if (iUTRequestAuthenticationM73392v instanceof UTBaseRequestAuthentication) {
                this.f45377g = false;
            }
            if (iUTRequestAuthenticationM73392v != null) {
                int i11 = SecurityGuardManager.f16512i;
                if (iUTRequestAuthenticationM73392v instanceof UTSecurityThridRequestAuthentication) {
                    this.f45378h = ((UTSecurityThridRequestAuthentication) iUTRequestAuthenticationM73392v).getAuthcode();
                }
                this.f45371a = SecurityGuardManager.class.getMethod("getInstance", Context.class).invoke(null, C23156d.m73331o().m73373k());
                this.f45372b = SecurityGuardManager.class.getMethod("getStaticDataEncryptComp", null).invoke(this.f45371a, null);
                this.f45374d = SecurityGuardManager.class.getMethod("getDynamicDataStoreComp", null).invoke(this.f45371a, null);
                this.f45373c = IStaticDataEncryptComponent.class.getMethod("staticBinarySafeDecryptNoB64", Integer.TYPE, String.class, byte[].class, String.class);
                this.f45375e = IDynamicDataStoreComponent.class.getMethod("putByteArray", String.class, byte[].class);
                this.f45376f = IDynamicDataStoreComponent.class.getMethod("getByteArray", String.class);
                this.f45377g = true;
            }
        } catch (Throwable th2) {
            this.f45377g = false;
            AbstractC17461k.m57052i("initSecurityCheck", "e.getCode", th2.getCause(), th2, th2.getMessage());
        }
    }

    /* renamed from: e */
    public int m53351e(String str, byte[] bArr) {
        Object obj;
        Method method = this.f45375e;
        if (method == null || (obj = this.f45374d) == null) {
            return 0;
        }
        try {
            Object objInvoke = method.invoke(obj, str, bArr);
            if (objInvoke == null) {
                return 0;
            }
            Integer num = (Integer) objInvoke;
            int iIntValue = num.intValue();
            AbstractC17461k.m57049f("", ANetBridge.RESULT_KEY, num);
            return iIntValue;
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
            return -1;
        }
    }

    /* renamed from: f */
    public byte[] m53352f(int i11, String str, byte[] bArr) {
        Object obj;
        Method method = this.f45373c;
        if (method != null && (obj = this.f45372b) != null) {
            try {
                Object objInvoke = method.invoke(obj, Integer.valueOf(i11), str, bArr, this.f45378h);
                AbstractC17461k.m57056m("", "mStaticDataEncryptCompObj", this.f45372b, "i", Integer.valueOf(i11), "str", str, "bArr", bArr, "authcode", this.f45378h, "obj", objInvoke);
                if (objInvoke == null) {
                    return null;
                }
                return (byte[]) objInvoke;
            } catch (Throwable th2) {
                AbstractC17461k.m57051h(null, th2, new Object[0]);
            }
        }
        return null;
    }
}
