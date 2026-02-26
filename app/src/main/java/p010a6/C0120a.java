package p010a6;

import p616t5.InterfaceC21755a;

/* renamed from: a6.a */
/* loaded from: classes3.dex */
public class C0120a implements InterfaceC21755a {

    /* renamed from: a */
    public final String f231a;

    /* renamed from: b */
    public final String f232b;

    public C0120a(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        this.f231a = str;
        this.f232b = str2;
    }

    @Override // p616t5.InterfaceC21755a
    public String getName() {
        return this.f231a;
    }

    @Override // p616t5.InterfaceC21755a
    public String getValue() {
        return this.f232b;
    }
}
