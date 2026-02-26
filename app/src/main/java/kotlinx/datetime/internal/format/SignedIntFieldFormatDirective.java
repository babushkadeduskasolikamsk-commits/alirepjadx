package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.C18642l;
import kotlinx.datetime.internal.format.parser.ParserOperationKt;
import pa0.C20122h;
import pa0.C20123i;
import pa0.InterfaceC20119e;

/* loaded from: classes6.dex */
public abstract class SignedIntFieldFormatDirective implements InterfaceC18622k {

    /* renamed from: a */
    public final InterfaceC18624m f54066a;

    /* renamed from: b */
    public final Integer f54067b;

    /* renamed from: c */
    public final Integer f54068c;

    /* renamed from: d */
    public final Integer f54069d;

    /* renamed from: e */
    public final Integer f54070e;

    public SignedIntFieldFormatDirective(InterfaceC18624m field, Integer num, Integer num2, Integer num3, Integer num4) {
        Intrinsics.checkNotNullParameter(field, "field");
        this.f54066a = field;
        this.f54067b = num;
        this.f54068c = num2;
        this.f54069d = num3;
        this.f54070e = num4;
        if (num != null && num.intValue() < 0) {
            throw new IllegalArgumentException(("The minimum number of digits (" + num + ") is negative").toString());
        }
        if (num2 == null || num == null || num2.intValue() >= num.intValue()) {
            return;
        }
        throw new IllegalArgumentException(("The maximum number of digits (" + num2 + ") is less than the minimum number of digits (" + num + ')').toString());
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: a */
    public InterfaceC20119e mo59836a() {
        SignedIntFieldFormatDirective$formatter$formatter$1 signedIntFieldFormatDirective$formatter$formatter$1 = new SignedIntFieldFormatDirective$formatter$formatter$1(this.f54066a.mo59866a());
        Integer num = this.f54067b;
        C20122h c20122h = new C20122h(signedIntFieldFormatDirective$formatter$formatter$1, num != null ? num.intValue() : 0, this.f54070e);
        Integer num2 = this.f54069d;
        return num2 != null ? new C20123i(c20122h, num2.intValue()) : c20122h;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: b */
    public C18642l mo59837b() {
        return ParserOperationKt.m59881b(this.f54067b, this.f54068c, this.f54069d, this.f54066a.mo59866a(), this.f54066a.getName(), this.f54070e);
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: c */
    public final InterfaceC18624m mo59838c() {
        return this.f54066a;
    }
}
