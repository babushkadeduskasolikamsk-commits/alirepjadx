package bg0;

import ag0.C0226j;
import ag0.C0231o;
import ag0.InterfaceC0230n;
import android.text.TextUtils;
import cg0.AbstractC3686a;
import com.adjust.sdk.Constants;
import dg0.C14040e;
import java.util.List;
import ru.mail.libverify.p575j0.C21145g;
import ru.mail.libverify.p576k.AbstractC21146a;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.mail.verify.core.utils.json.JsonParseException;
import vg0.AbstractC22499a;

/* renamed from: bg0.g */
/* loaded from: classes6.dex */
public final class C3386g extends AbstractC21146a {

    /* renamed from: m */
    public final C0226j f11930m;

    /* renamed from: n */
    public final long f11931n;

    /* renamed from: o */
    public final String f11932o;

    public C3386g(InterfaceC21267y interfaceC21267y, String str, long j11, String str2) {
        super(interfaceC21267y);
        this.f11930m = new C0226j(str);
        this.f11931n = j11;
        this.f11932o = str2;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: A */
    public final InterfaceC0230n mo738A() {
        return null;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: C */
    public final C0231o mo740C() {
        throw null;
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a
    /* renamed from: G */
    public final boolean mo15201G() {
        return true;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: b */
    public final AbstractC3686a mo743b(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new JsonParseException("jsonAnswer can't be null");
        }
        int iLastIndexOf = str.lastIndexOf("}");
        if (iLastIndexOf != str.length() - 1 && iLastIndexOf != -1) {
            str = str.substring(0, iLastIndexOf + 1);
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        if (!str.startsWith("[") && !str.endsWith("]")) {
            sb2.append("[");
            sb2.append(str);
            sb2.append("]");
            str = sb2.toString();
        }
        List<C14040e.a> listM71805l = AbstractC22499a.m71805l(str, C14040e.a.class);
        for (C14040e.a aVar : listM71805l) {
            if (aVar != null && aVar.m49650b() != null) {
                aVar.m49650b().m68000b(this.f62846i.getTimeProvider().mo72843b());
            }
        }
        return new C14040e(listM71805l);
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a, ag0.AbstractC0229m
    /* renamed from: l */
    public final String mo752l() {
        return this.f11930m.m725a();
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a, ag0.AbstractC0229m
    /* renamed from: n */
    public final String mo754n() {
        return this.f11930m.m726b();
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: o */
    public final Integer mo755o() {
        return 40000;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: u */
    public final String mo760u() {
        return this.f11932o;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: w */
    public final Long mo762w() {
        long j11 = this.f11931n;
        return j11 == 0 ? Long.valueOf(this.f62846i.getTimeProvider().mo72843b() - 1800000) : Long.valueOf(j11);
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: x */
    public final String mo763x() {
        return this.f11930m.m727c();
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a, ag0.AbstractC0229m
    /* renamed from: y */
    public final C21145g mo764y() {
        C21145g c21145gMo764y = super.mo764y();
        c21145gMo764y.put("application_id", this.f62846i.getHashedId());
        return c21145gMo764y;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: z */
    public final Integer mo765z() {
        return Integer.valueOf(Constants.THIRTY_MINUTES);
    }
}
