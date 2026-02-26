package kotlinx.datetime.internal.format;

import kotlinx.datetime.internal.format.parser.InterfaceC18631a;

/* renamed from: kotlinx.datetime.internal.format.b */
/* loaded from: classes6.dex */
public interface InterfaceC18613b extends InterfaceC18631a {

    /* renamed from: kotlinx.datetime.internal.format.b$a */
    public static final class a {
        /* renamed from: a */
        public static Object m59859a(InterfaceC18613b interfaceC18613b, Object obj) {
            Object objMo59857a = interfaceC18613b.mo59857a(obj);
            if (objMo59857a != null) {
                return objMo59857a;
            }
            throw new IllegalStateException("Field " + interfaceC18613b.getName() + " is not set");
        }
    }

    /* renamed from: a */
    Object mo59857a(Object obj);

    /* renamed from: b */
    Object mo59858b(Object obj);
}
