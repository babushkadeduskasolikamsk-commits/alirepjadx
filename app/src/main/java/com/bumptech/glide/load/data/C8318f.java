package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.InterfaceC8317e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.data.f */
/* loaded from: classes.dex */
public class C8318f {

    /* renamed from: b */
    public static final InterfaceC8317e.a f25616b = new a();

    /* renamed from: a */
    public final Map f25617a = new HashMap();

    /* renamed from: com.bumptech.glide.load.data.f$a */
    public class a implements InterfaceC8317e.a {
        @Override // com.bumptech.glide.load.data.InterfaceC8317e.a
        /* renamed from: a */
        public InterfaceC8317e mo31358a(Object obj) {
            return new b(obj);
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8317e.a
        public Class getDataClass() {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

    /* renamed from: com.bumptech.glide.load.data.f$b */
    /* loaded from: classes4.dex */
    public static final class b implements InterfaceC8317e {

        /* renamed from: a */
        public final Object f25618a;

        public b(Object obj) {
            this.f25618a = obj;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8317e
        /* renamed from: a */
        public Object mo31356a() {
            return this.f25618a;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8317e
        public void cleanup() {
        }
    }

    /* renamed from: a */
    public synchronized InterfaceC8317e m31369a(Object obj) {
        InterfaceC8317e.a aVar;
        try {
            AbstractC21945k.m70053d(obj);
            aVar = (InterfaceC8317e.a) this.f25617a.get(obj.getClass());
            if (aVar == null) {
                Iterator it = this.f25617a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC8317e.a aVar2 = (InterfaceC8317e.a) it.next();
                    if (aVar2.getDataClass().isAssignableFrom(obj.getClass())) {
                        aVar = aVar2;
                        break;
                    }
                }
            }
            if (aVar == null) {
                aVar = f25616b;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aVar.mo31358a(obj);
    }

    /* renamed from: b */
    public synchronized void m31370b(InterfaceC8317e.a aVar) {
        this.f25617a.put(aVar.getDataClass(), aVar);
    }
}
