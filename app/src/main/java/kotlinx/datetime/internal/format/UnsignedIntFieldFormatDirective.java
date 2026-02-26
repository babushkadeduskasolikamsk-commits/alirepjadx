package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.C18642l;
import kotlinx.datetime.internal.format.parser.ParserOperationKt;
import pa0.C20123i;
import pa0.C20125k;
import pa0.InterfaceC20119e;

/* loaded from: classes6.dex */
public abstract class UnsignedIntFieldFormatDirective implements InterfaceC18622k {

    /* renamed from: a */
    public final C18652w f54073a;

    /* renamed from: b */
    public final int f54074b;

    /* renamed from: c */
    public final Integer f54075c;

    /* renamed from: d */
    public final int f54076d;

    public UnsignedIntFieldFormatDirective(C18652w field, int i11, Integer num) {
        Intrinsics.checkNotNullParameter(field, "field");
        this.f54073a = field;
        this.f54074b = i11;
        this.f54075c = num;
        int iM59921d = field.m59921d();
        this.f54076d = iM59921d;
        if (i11 < 0) {
            throw new IllegalArgumentException(("The minimum number of digits (" + i11 + ") is negative").toString());
        }
        if (iM59921d < i11) {
            throw new IllegalArgumentException(("The maximum number of digits (" + iM59921d + ") is less than the minimum number of digits (" + i11 + ')').toString());
        }
        if (num == null || num.intValue() > i11) {
            return;
        }
        throw new IllegalArgumentException(("The space padding (" + num + ") should be more than the minimum number of digits (" + i11 + ')').toString());
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: a */
    public InterfaceC20119e mo59836a() {
        C20125k c20125k = new C20125k(new UnsignedIntFieldFormatDirective$formatter$formatter$1(this.f54073a.mo59866a()), this.f54074b);
        Integer num = this.f54075c;
        return num != null ? new C20123i(c20125k, num.intValue()) : c20125k;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: b */
    public C18642l mo59837b() {
        return ParserOperationKt.m59885f(Integer.valueOf(this.f54074b), Integer.valueOf(this.f54076d), this.f54075c, this.f54073a.mo59866a(), this.f54073a.getName(), false, 32, null);
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: c */
    public /* bridge */ /* synthetic */ InterfaceC18624m mo59838c() {
        return this.f54073a;
    }
}
