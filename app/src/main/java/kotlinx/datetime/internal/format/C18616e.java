package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.C18642l;
import pa0.InterfaceC20119e;

/* renamed from: kotlinx.datetime.internal.format.e */
/* loaded from: classes6.dex */
public final class C18616e implements InterfaceC18647r {

    /* renamed from: a */
    public final InterfaceC18622k f54080a;

    public C18616e(InterfaceC18622k directive) {
        Intrinsics.checkNotNullParameter(directive, "directive");
        this.f54080a = directive;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: a */
    public InterfaceC20119e mo59847a() {
        return this.f54080a.mo59836a();
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18625n
    /* renamed from: b */
    public C18642l mo59848b() {
        return this.f54080a.mo59837b();
    }

    /* renamed from: c */
    public final InterfaceC18622k m59864c() {
        return this.f54080a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18616e) && Intrinsics.areEqual(this.f54080a, ((C18616e) obj).f54080a);
    }

    public int hashCode() {
        return this.f54080a.hashCode();
    }

    public String toString() {
        return "BasicFormatStructure(" + this.f54080a + ')';
    }
}
