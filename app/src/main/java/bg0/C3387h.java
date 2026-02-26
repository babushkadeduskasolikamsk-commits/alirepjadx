package bg0;

import ag0.C0225i;
import ag0.C0231o;
import ag0.InterfaceC0230n;
import android.content.Context;
import android.net.Network;
import cg0.AbstractC3686a;
import dg0.C14042g;
import gh0.C14855c;
import hh0.AbstractC15131a;
import java.net.UnknownHostException;
import ru.mail.verify.core.utils.C21282a;
import ru.mail.verify.core.utils.ServerException;
import uf0.InterfaceC22236o;

/* renamed from: bg0.h */
/* loaded from: classes6.dex */
public final class C3387h extends AbstractC3385f {

    /* renamed from: j */
    public String f11933j;

    public C3387h(Context context, InterfaceC22236o interfaceC22236o, C14855c.d dVar, String str, Network network) {
        super(context, interfaceC22236o, dVar, new C0225i(str, ""));
        this.f11933j = str;
        this.f573a = network;
    }

    @Override // bg0.AbstractC3385f, ag0.AbstractC0229m
    /* renamed from: A */
    public final InterfaceC0230n mo738A() {
        return null;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: C */
    public final C0231o mo740C() {
        throw null;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ AbstractC3686a mo743b(String str) {
        return null;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: k */
    public final AbstractC3686a mo751k(C21282a c21282a) throws NumberFormatException {
        long j11;
        try {
            try {
                j11 = Long.parseLong(c21282a.m68384a("Content-Length", true));
            } catch (Exception unused) {
                j11 = 0;
            }
            return new C14042g(c21282a.m68391j(), c21282a.m68384a("location", true), j11);
        } catch (Exception e11) {
            e11.printStackTrace();
            AbstractC15131a.m52858g("MobileIdRequest", "mobileId response error:", e11);
            return e11 instanceof UnknownHostException ? new C14042g(-4, null, 0L) : e11 instanceof ServerException ? new C14042g(((ServerException) e11).m68370a(), null, 0L) : new C14042g(-1, null, 0L);
        }
    }

    @Override // bg0.AbstractC3385f, ag0.AbstractC0229m
    /* renamed from: l */
    public final String mo752l() {
        return null;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: s */
    public final String mo758s() {
        return this.f11933j;
    }

    @Override // bg0.AbstractC3385f, ag0.AbstractC0229m
    /* renamed from: x */
    public final String mo763x() {
        return null;
    }
}
