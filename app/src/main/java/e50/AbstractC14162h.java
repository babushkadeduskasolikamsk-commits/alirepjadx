package e50;

import android.content.Context;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;

/* renamed from: e50.h */
/* loaded from: classes.dex */
public abstract class AbstractC14162h {

    /* renamed from: e50.h$a */
    public interface a {
        /* renamed from: a */
        String mo43511a(Object obj);
    }

    /* renamed from: b */
    public static C11932c m50096b(String str, String str2) {
        return C11932c.m42974l(AbstractC14160f.m50094a(str, str2), AbstractC14160f.class);
    }

    /* renamed from: c */
    public static C11932c m50097c(final String str, final a aVar) {
        return C11932c.m42975m(AbstractC14160f.class).m42987b(C11947r.m43045l(Context.class)).m42991f(new InterfaceC11937h() { // from class: e50.g
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return AbstractC14160f.m50094a(str, aVar.mo43511a((Context) interfaceC11934e.mo42959a(Context.class)));
            }
        }).m42989d();
    }
}
