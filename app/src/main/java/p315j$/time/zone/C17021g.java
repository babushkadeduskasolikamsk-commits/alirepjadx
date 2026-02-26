package p315j$.time.zone;

import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.List;

/* renamed from: j$.time.zone.g */
/* loaded from: classes2.dex */
public final class C17021g implements PrivilegedAction {

    /* renamed from: a */
    public final /* synthetic */ List f49704a;

    public C17021g(List list) {
        this.f49704a = list;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        String property = System.getProperty("java.time.zone.DefaultZoneRulesProvider");
        if (property != null) {
            try {
                C17022h c17022h = (C17022h) C17022h.class.cast(Class.forName(property, true, C17022h.class.getClassLoader()).newInstance());
                C17022h.m56271b(c17022h);
                ((ArrayList) this.f49704a).add(c17022h);
                return null;
            } catch (Exception e11) {
                throw new Error(e11);
            }
        }
        C17022h.m56271b(new C17022h());
        return null;
    }
}
