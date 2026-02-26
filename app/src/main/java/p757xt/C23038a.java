package p757xt;

import aq.AbstractC3081a;
import aq.C3082b;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.service.utils.AbstractC8193l;
import p473ou.InterfaceC19972b;
import p498pu.C20288a;
import p827zt.C23440a;
import p827zt.C23441b;

/* renamed from: xt.a */
/* loaded from: classes4.dex */
public class C23038a extends AbstractC3081a {

    /* renamed from: a */
    public static AbstractC8193l f68402a = new a();

    /* renamed from: xt.a$a */
    public class a extends AbstractC8193l {
        @Override // com.aliexpress.service.utils.AbstractC8193l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C23038a mo15328a() {
            return new C23038a();
        }
    }

    /* renamed from: f */
    public static C23038a m72957f() {
        return (C23038a) f68402a.m30879b();
    }

    /* renamed from: g */
    public void m72958g(C20288a c20288a, InterfaceC19972b interfaceC19972b, String str) {
        C23440a c23440a = new C23440a();
        c23440a.m74190g(str);
        new C3082b(c20288a, SecExceptionCode.SEC_ERROR_SAFETOKEN_INVALID_ENCRYPTED, c23440a, interfaceC19972b).m64227g(this);
    }

    /* renamed from: h */
    public void m72959h(C20288a c20288a, InterfaceC19972b interfaceC19972b, boolean z11, String str) {
        C23441b c23441b = new C23441b();
        c23441b.m74191g(z11);
        c23441b.m74192h(str);
        new C3082b(c20288a, SecExceptionCode.SEC_ERROR_SAFETOKEN_TOKEN_NOT_EXIST, c23441b, interfaceC19972b).m64227g(this);
    }

    public C23038a() {
    }
}
