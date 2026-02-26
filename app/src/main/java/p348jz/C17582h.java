package p348jz;

import android.content.Context;
import dz.AbstractC14099d;
import dz.InterfaceC14097b;
import ia0.InterfaceC15348a;

/* renamed from: jz.h */
/* loaded from: classes.dex */
public final class C17582h implements InterfaceC14097b {

    /* renamed from: a */
    public final InterfaceC15348a f50746a;

    public C17582h(InterfaceC15348a interfaceC15348a) {
        this.f50746a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C17582h m57396a(InterfaceC15348a interfaceC15348a) {
        return new C17582h(interfaceC15348a);
    }

    /* renamed from: c */
    public static String m57397c(Context context) {
        return (String) AbstractC14099d.m49804d(AbstractC17578f.m57389b(context));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return m57397c((Context) this.f50746a.get());
    }
}
