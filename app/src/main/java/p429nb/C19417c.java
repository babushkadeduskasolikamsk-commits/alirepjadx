package p429nb;

import com.alibaba.fastjson.JSON;
import java.io.IOException;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;

/* renamed from: nb.c */
/* loaded from: classes4.dex */
public class C19417c implements InterfaceC19694f {

    /* renamed from: a */
    public final String f56960a = "";

    /* renamed from: b */
    public InterfaceC19415a f56961b;

    /* renamed from: c */
    public Class f56962c;

    public C19417c(Class cls, InterfaceC19415a interfaceC19415a) {
        this.f56961b = interfaceC19415a;
        this.f56962c = cls;
    }

    @Override // okhttp3.InterfaceC19694f
    /* renamed from: a */
    public void mo15947a(InterfaceC19693e interfaceC19693e, IOException iOException) {
        InterfaceC19415a interfaceC19415a = this.f56961b;
        if (interfaceC19415a != null) {
            interfaceC19415a.mo15110a(interfaceC19693e, iOException);
        }
    }

    @Override // okhttp3.InterfaceC19694f
    /* renamed from: b */
    public void mo15948b(InterfaceC19693e interfaceC19693e, C19687a0 c19687a0) {
        if (!c19687a0.m62851B0()) {
            this.f56961b.mo15110a(interfaceC19693e, new IOException(c19687a0.m62869s()));
            return;
        }
        String strM62895k = c19687a0.m62859a() != null ? c19687a0.m62859a().m62895k() : "Empty Result";
        try {
            InterfaceC19415a interfaceC19415a = this.f56961b;
            if (interfaceC19415a != null) {
                interfaceC19415a.mo15111b(interfaceC19693e, JSON.parseObject(strM62895k, this.f56962c));
            }
        } catch (Exception unused) {
            this.f56961b.mo15110a(interfaceC19693e, new IOException(strM62895k));
        }
    }
}
