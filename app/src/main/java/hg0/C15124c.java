package hg0;

import gg0.C14847j;
import java.util.HashMap;

/* renamed from: hg0.c */
/* loaded from: classes6.dex */
public final class C15124c implements InterfaceC15123b {

    /* renamed from: a */
    public final C14847j f44769a;

    public C15124c(C14847j c14847j) {
        this.f44769a = c14847j;
    }

    @Override // hg0.InterfaceC15123b
    /* renamed from: a */
    public final void mo52849a(HashMap map) {
        map.put("current_session", Integer.valueOf(this.f44769a.m52082a()));
        map.put("total_sessions", Integer.valueOf(this.f44769a.m52083b()));
    }
}
