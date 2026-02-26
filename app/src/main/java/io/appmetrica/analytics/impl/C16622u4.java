package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.u4 */
/* loaded from: classes6.dex */
public final class C16622u4 {

    /* renamed from: a */
    public final Object f48679a;

    /* renamed from: b */
    public final C16498p5 f48680b;

    /* renamed from: c */
    public final HashMap f48681c;

    /* renamed from: d */
    public final C16328ia f48682d;

    /* renamed from: e */
    public final Context f48683e;

    /* renamed from: f */
    public final C16747z4 f48684f;

    public C16622u4(Context context, C16498p5 c16498p5) {
        this(context, c16498p5, new C16747z4());
    }

    /* renamed from: a */
    public final InterfaceC16697x4 m55466a(C16422m4 c16422m4, C15639G4 c15639g4) {
        InterfaceC16697x4 interfaceC16697x4Mo53866a;
        synchronized (this.f48679a) {
            try {
                interfaceC16697x4Mo53866a = (InterfaceC16697x4) this.f48681c.get(c16422m4);
                if (interfaceC16697x4Mo53866a == null) {
                    this.f48684f.getClass();
                    interfaceC16697x4Mo53866a = C16747z4.m55611a(c16422m4).mo53866a(this.f48683e, this.f48680b, c16422m4, c15639g4);
                    this.f48681c.put(c16422m4, interfaceC16697x4Mo53866a);
                    this.f48682d.m54956a(new C16597t4(c16422m4.f48129b, c16422m4.f48130c, c16422m4.f48131d), c16422m4);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC16697x4Mo53866a;
    }

    public C16622u4(Context context, C16498p5 c16498p5, C16747z4 c16747z4) {
        this.f48679a = new Object();
        this.f48681c = new HashMap();
        this.f48682d = new C16328ia();
        this.f48683e = context.getApplicationContext();
        this.f48680b = c16498p5;
        this.f48684f = c16747z4;
    }

    /* renamed from: a */
    public final void m55467a(int i11, String str, String str2) {
        Integer numValueOf = Integer.valueOf(i11);
        synchronized (this.f48679a) {
            try {
                C16328ia c16328ia = this.f48682d;
                Collection collection = (Collection) c16328ia.f47904a.remove(new C16597t4(str, numValueOf, str2));
                if (!AbstractC16391kn.m55074a(collection)) {
                    collection.size();
                    ArrayList arrayList = new ArrayList(collection.size());
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        arrayList.add(this.f48681c.remove((C16422m4) it.next()));
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC16697x4) it2.next()).mo53830a();
                    }
                }
            } finally {
            }
        }
    }
}
