package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.f */
/* loaded from: classes.dex */
public class C8302f {

    /* renamed from: a */
    public final Map f25534a;

    /* renamed from: com.bumptech.glide.f$a */
    public static final class a {

        /* renamed from: a */
        public final Map f25535a = new HashMap();

        /* renamed from: b */
        public C8302f m31246b() {
            return new C8302f(this);
        }
    }

    public C8302f(a aVar) {
        this.f25534a = Collections.unmodifiableMap(new HashMap(aVar.f25535a));
    }

    /* renamed from: a */
    public boolean m31244a(Class cls) {
        return this.f25534a.containsKey(cls);
    }
}
