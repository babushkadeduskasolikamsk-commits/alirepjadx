package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.p5 */
/* loaded from: classes6.dex */
public final class C16498p5 {

    /* renamed from: a */
    public final HashMap f48335a = new HashMap();

    /* renamed from: b */
    public final HashMap f48336b = new HashMap();

    /* renamed from: c */
    public final Context f48337c;

    public C16498p5(Context context) {
        this.f48337c = context.getApplicationContext();
    }

    /* renamed from: a */
    public final InterfaceC16753za m55220a(C16173c5 c16173c5, C15639G4 c15639g4, InterfaceC15765L7 interfaceC15765L7, HashMap map) {
        InterfaceC16753za interfaceC16753za = (InterfaceC16753za) map.get(c16173c5.toString());
        if (interfaceC16753za != null) {
            interfaceC16753za.mo54112a(c15639g4);
            return interfaceC16753za;
        }
        InterfaceC16753za interfaceC16753zaMo53984a = interfaceC15765L7.mo53984a(this.f48337c, c16173c5, c15639g4);
        map.put(c16173c5.toString(), interfaceC16753zaMo53984a);
        return interfaceC16753zaMo53984a;
    }
}
