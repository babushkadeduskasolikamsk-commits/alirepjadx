package io.appmetrica.analytics.impl;

import android.content.Context;

/* renamed from: io.appmetrica.analytics.impl.ac */
/* loaded from: classes6.dex */
public final class C16129ac implements InterfaceC16722y4, InterfaceC16373k5 {
    @Override // io.appmetrica.analytics.impl.InterfaceC16722y4
    /* renamed from: a */
    public final InterfaceC16697x4 mo53866a(Context context, C16498p5 c16498p5, C16422m4 c16422m4, C15639G4 c15639g4) {
        C16133ag c16133ag;
        C16180cc c16180cc = new C16180cc(c16422m4.f48129b, c16422m4.f48128a);
        C16159bg c16159bg = new C16159bg(this);
        synchronized (c16498p5) {
            c16133ag = (C16133ag) c16498p5.m55220a(c16180cc, c15639g4, c16159bg, c16498p5.f48335a);
        }
        return new C16155bc(context, c16133ag);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16373k5
    /* renamed from: a */
    public final InterfaceC15695Ia mo54577a(Context context, C16173c5 c16173c5, C15614F4 c15614f4, C15803Ml c15803Ml) {
        return new C16230ec(context, c15803Ml.m54069e(), c16173c5, c15614f4, C16278ga.f47728C.m54873r(), C16278ga.f47728C.m54862f(), new C16234eg(c15803Ml));
    }
}
