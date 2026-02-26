package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.C18642l;
import kotlinx.datetime.internal.format.parser.ParserOperationKt;
import pa0.C20120f;
import pa0.InterfaceC20119e;

/* loaded from: classes6.dex */
public abstract class ReducedIntFieldDirective implements InterfaceC18622k {

    /* renamed from: a */
    public final InterfaceC18624m f54060a;

    /* renamed from: b */
    public final int f54061b;

    /* renamed from: c */
    public final int f54062c;

    public ReducedIntFieldDirective(InterfaceC18624m field, int i11, int i12) {
        Intrinsics.checkNotNullParameter(field, "field");
        this.f54060a = field;
        this.f54061b = i11;
        this.f54062c = i12;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: a */
    public InterfaceC20119e mo59836a() {
        return new C20120f(new ReducedIntFieldDirective$formatter$1(this.f54060a.mo59866a()), this.f54061b, this.f54062c);
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: b */
    public C18642l mo59837b() {
        return ParserOperationKt.m59880a(this.f54061b, this.f54062c, this.f54060a.mo59866a(), this.f54060a.getName());
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: c */
    public final InterfaceC18624m mo59838c() {
        return this.f54060a;
    }
}
