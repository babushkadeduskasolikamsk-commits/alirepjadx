package u20;

import java.util.Collections;
import java.util.Map;

/* renamed from: u20.h */
/* loaded from: classes5.dex */
public abstract class AbstractC21981h {
    /* renamed from: a */
    public abstract AbstractC21981h mo70150a(int i11);

    /* renamed from: b */
    public abstract AbstractC21981h mo70151b(Map map);

    /* renamed from: c */
    public abstract AbstractC21982i mo70152c();

    /* renamed from: d */
    public abstract Map mo70153d();

    /* renamed from: e */
    public final AbstractC21982i m70161e() {
        mo70151b(Collections.unmodifiableMap(mo70153d()));
        return mo70152c();
    }
}
