package l50;

import com.google.firebase.components.C11932c;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import com.google.firebase.components.InterfaceC11939j;
import java.util.ArrayList;
import java.util.List;

/* renamed from: l50.b */
/* loaded from: classes.dex */
public class C18871b implements InterfaceC11939j {
    /* renamed from: b */
    public static /* synthetic */ Object m60677b(String str, C11932c c11932c, InterfaceC11934e interfaceC11934e) {
        try {
            AbstractC18872c.m60679b(str);
            return c11932c.m42978h().mo15696a(interfaceC11934e);
        } finally {
            AbstractC18872c.m60678a();
        }
    }

    @Override // com.google.firebase.components.InterfaceC11939j
    /* renamed from: a */
    public List mo43009a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final C11932c c11932cM42985r : componentRegistrar.getComponents()) {
            final String strM42979i = c11932cM42985r.m42979i();
            if (strM42979i != null) {
                c11932cM42985r = c11932cM42985r.m42985r(new InterfaceC11937h() { // from class: l50.a
                    @Override // com.google.firebase.components.InterfaceC11937h
                    /* renamed from: a */
                    public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                        return C18871b.m60677b(strM42979i, c11932cM42985r, interfaceC11934e);
                    }
                });
            }
            arrayList.add(c11932cM42985r);
        }
        return arrayList;
    }
}
