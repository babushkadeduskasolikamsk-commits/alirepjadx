package p249gv;

import com.bumptech.glide.load.engine.InterfaceC8365s;
import p197ev.InterfaceC14298b;
import p249gv.InterfaceC14970h;
import tv.C21942h;

/* renamed from: gv.g */
/* loaded from: classes.dex */
public class C14969g extends C21942h implements InterfaceC14970h {

    /* renamed from: a */
    public InterfaceC14970h.a f44239a;

    public C14969g(long j11) {
        super(j11);
    }

    @Override // p249gv.InterfaceC14970h
    /* renamed from: a */
    public void mo52368a(int i11) {
        if (i11 >= 40) {
            clearMemory();
        } else if (i11 >= 20 || i11 == 15) {
            trimToSize(getMaxSize() / 2);
        }
    }

    @Override // p249gv.InterfaceC14970h
    /* renamed from: b */
    public /* bridge */ /* synthetic */ InterfaceC8365s mo52369b(InterfaceC14298b interfaceC14298b) {
        return (InterfaceC8365s) super.remove(interfaceC14298b);
    }

    @Override // p249gv.InterfaceC14970h
    /* renamed from: c */
    public void mo52370c(InterfaceC14970h.a aVar) {
        this.f44239a = aVar;
    }

    @Override // p249gv.InterfaceC14970h
    /* renamed from: d */
    public /* bridge */ /* synthetic */ InterfaceC8365s mo52371d(InterfaceC14298b interfaceC14298b, InterfaceC8365s interfaceC8365s) {
        return (InterfaceC8365s) super.put(interfaceC14298b, interfaceC8365s);
    }

    @Override // tv.C21942h
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public int getSize(InterfaceC8365s interfaceC8365s) {
        return interfaceC8365s == null ? super.getSize(null) : interfaceC8365s.getSize();
    }

    @Override // tv.C21942h
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void onItemEvicted(InterfaceC14298b interfaceC14298b, InterfaceC8365s interfaceC8365s) {
        InterfaceC14970h.a aVar = this.f44239a;
        if (aVar == null || interfaceC8365s == null) {
            return;
        }
        aVar.mo31548a(interfaceC8365s);
    }
}
