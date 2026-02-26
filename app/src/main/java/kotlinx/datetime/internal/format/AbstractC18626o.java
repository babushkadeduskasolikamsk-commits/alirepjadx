package kotlinx.datetime.internal.format;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: kotlinx.datetime.internal.format.o */
/* loaded from: classes6.dex */
public abstract class AbstractC18626o {
    /* renamed from: b */
    public static final List m59869b(InterfaceC18625n interfaceC18625n) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        m59870c(listCreateListBuilder, interfaceC18625n);
        return CollectionsKt.build(listCreateListBuilder);
    }

    /* renamed from: c */
    public static final void m59870c(List list, InterfaceC18625n interfaceC18625n) {
        if (interfaceC18625n instanceof C18616e) {
            list.add(((C18616e) interfaceC18625n).m59864c());
            return;
        }
        if (interfaceC18625n instanceof C18619h) {
            Iterator it = ((C18619h) interfaceC18625n).m59865c().iterator();
            while (it.hasNext()) {
                m59870c(list, (InterfaceC18647r) it.next());
            }
            return;
        }
        if (interfaceC18625n instanceof C18621j) {
            return;
        }
        if (interfaceC18625n instanceof SignedFormatStructure) {
            m59870c(list, ((SignedFormatStructure) interfaceC18625n).m59856f());
            return;
        }
        if (!(interfaceC18625n instanceof C18614c)) {
            if (interfaceC18625n instanceof OptionalFormatStructure) {
                m59870c(list, ((OptionalFormatStructure) interfaceC18625n).m59849d());
            }
        } else {
            C18614c c18614c = (C18614c) interfaceC18625n;
            m59870c(list, c18614c.m59861d());
            Iterator it2 = c18614c.m59860c().iterator();
            while (it2.hasNext()) {
                m59870c(list, (InterfaceC18625n) it2.next());
            }
        }
    }
}
