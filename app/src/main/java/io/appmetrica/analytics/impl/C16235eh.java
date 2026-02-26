package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.eh */
/* loaded from: classes6.dex */
public class C16235eh implements InterfaceC16722y4, InterfaceC16373k5 {
    @Override // io.appmetrica.analytics.impl.InterfaceC16373k5
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C16348j5 mo54577a(@NonNull Context context, @NonNull C16173c5 c16173c5, @NonNull C15614F4 c15614f4, @NonNull C15803Ml c15803Ml) {
        return new C16260fh(context, c16173c5, c15614f4, C16278ga.f47728C.m54862f(), c15803Ml.m54069e(), new C16234eg(c15803Ml));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16722y4
    @NonNull
    /* renamed from: a */
    public final InterfaceC16697x4 mo53866a(@NonNull Context context, @NonNull C16498p5 c16498p5, @NonNull C16422m4 c16422m4, @NonNull C15639G4 c15639g4) {
        C16133ag c16133ag;
        C16173c5 c16173c5 = new C16173c5(c16422m4.f48129b, c16422m4.f48128a);
        C16159bg c16159bg = new C16159bg(this);
        synchronized (c16498p5) {
            c16133ag = (C16133ag) c16498p5.m55220a(c16173c5, c15639g4, c16159bg, c16498p5.f48335a);
        }
        return new C16108Zf(context, c16133ag);
    }
}
