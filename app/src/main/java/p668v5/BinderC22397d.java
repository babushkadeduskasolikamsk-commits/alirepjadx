package p668v5;

import p616t5.InterfaceC21756b;
import p637u5.InterfaceC22003a;

/* renamed from: v5.d */
/* loaded from: classes3.dex */
public class BinderC22397d extends InterfaceC22003a.a {

    /* renamed from: a */
    public InterfaceC21756b f66544a;

    public BinderC22397d(InterfaceC21756b interfaceC21756b) {
        this.f66544a = interfaceC21756b;
    }

    @Override // p637u5.InterfaceC22003a
    /* renamed from: h */
    public boolean mo70192h() {
        InterfaceC21756b interfaceC21756b = this.f66544a;
        if (interfaceC21756b != null) {
            return interfaceC21756b.mo1025h();
        }
        return true;
    }

    @Override // p637u5.InterfaceC22003a
    public int read(byte[] bArr) {
        InterfaceC21756b interfaceC21756b = this.f66544a;
        if (interfaceC21756b != null) {
            return interfaceC21756b.read(bArr);
        }
        return 0;
    }

    public String toString() {
        return super.toString() + " handle:" + this.f66544a;
    }
}
