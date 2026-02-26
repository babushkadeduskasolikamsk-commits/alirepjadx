package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import va0.AbstractC22443a;

/* renamed from: kotlinx.serialization.json.internal.s */
/* loaded from: classes6.dex */
public final class C18705s extends C18695n {

    /* renamed from: c */
    public final AbstractC22443a f54265c;

    /* renamed from: d */
    public int f54266d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18705s(InterfaceC18713w writer, AbstractC22443a json) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.f54265c = json;
    }

    @Override // kotlinx.serialization.json.internal.C18695n
    /* renamed from: b */
    public void mo60176b() {
        m60189o(true);
        this.f54266d++;
    }

    @Override // kotlinx.serialization.json.internal.C18695n
    /* renamed from: c */
    public void mo60177c() {
        m60189o(false);
        m60185k("\n");
        int i11 = this.f54266d;
        for (int i12 = 0; i12 < i11; i12++) {
            m60185k(this.f54265c.m71659f().m71690n());
        }
    }

    @Override // kotlinx.serialization.json.internal.C18695n
    /* renamed from: d */
    public void mo60178d() {
        if (m60175a()) {
            m60189o(false);
        } else {
            mo60177c();
        }
    }

    @Override // kotlinx.serialization.json.internal.C18695n
    /* renamed from: p */
    public void mo60190p() {
        m60180f(' ');
    }

    @Override // kotlinx.serialization.json.internal.C18695n
    /* renamed from: q */
    public void mo60191q() {
        this.f54266d--;
    }
}
