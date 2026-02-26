package tg0;

import bg0.C3388i;
import dg0.C14043h;
import gg0.AbstractC14840c;
import gg0.C14838a;
import hh0.AbstractC15131a;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p583q.EnumC21233c;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.mail.verify.core.utils.ClientException;
import ru.mail.verify.core.utils.ServerException;

/* renamed from: tg0.c */
/* loaded from: classes6.dex */
public final class C21860c {

    /* renamed from: a */
    public final InterfaceC21267y f64928a;

    /* renamed from: b */
    public final AbstractC14840c f64929b;

    /* renamed from: c */
    public C14838a f64930c;

    public C21860c(InterfaceC21267y interfaceC21267y, AbstractC14840c abstractC14840c) {
        this.f64928a = interfaceC21267y;
        this.f64929b = abstractC14840c;
    }

    /* renamed from: a */
    public final C14838a m69864a() {
        C14838a c14838a = this.f64930c;
        if (c14838a != null) {
            return c14838a;
        }
        throw new IllegalStateException("Cannot get data if retrieve status is not SUCCESS");
    }

    /* renamed from: b */
    public final EnumC21233c m69865b(String str, C21858a c21858a) {
        try {
            C14043h c14043h = (C14043h) new C3388i(this.f64928a, this.f64929b, str, c21858a).mo749i();
            this.f64930c = c14043h.m49656k();
            return c14043h.m49657l();
        } catch (IOException | NoSuchAlgorithmException | ClientException | ServerException e11) {
            this.f64929b.getClass();
            AbstractC15131a.m52853b("Omicron", "onResponseError " + str + ", -1");
            AbstractC21222f.m68250c("NetworkDataRetriever", "Failed to retrieve Omicron config", e11);
            return EnumC21233c.ERROR;
        }
    }
}
