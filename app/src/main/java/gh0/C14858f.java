package gh0;

import android.content.Context;
import gh0.C14855c;
import ru.mail.libverify.p572g0.EnumC21129n;
import ru.mail.libverify.p582o0.C21217a;
import uf0.InterfaceC22222a;

/* renamed from: gh0.f */
/* loaded from: classes6.dex */
public final class C14858f implements InterfaceC22222a {

    /* renamed from: a */
    public final Context f43938a;

    /* renamed from: b */
    public final C14855c.a f43939b;

    public C14858f(Context context, C14855c.a aVar) {
        this.f43938a = context;
        this.f43939b = aVar;
    }

    @Override // uf0.InterfaceC22222a
    /* renamed from: a */
    public final C21217a.a mo52128a() {
        return C21217a.m68229b(this.f43938a, this.f43939b.m52116a() == EnumC21129n.DISABLED);
    }
}
