package kotlinx.datetime.internal.format;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.C18634d;
import kotlinx.datetime.internal.format.parser.C18642l;
import kotlinx.datetime.internal.format.parser.NumberSpanParserOperation;
import pa0.C20118d;
import pa0.InterfaceC20119e;

/* loaded from: classes6.dex */
public abstract class DecimalFractionFieldFormatDirective implements InterfaceC18622k {

    /* renamed from: a */
    public final InterfaceC18624m f54046a;

    /* renamed from: b */
    public final int f54047b;

    /* renamed from: c */
    public final int f54048c;

    /* renamed from: d */
    public final List f54049d;

    public DecimalFractionFieldFormatDirective(InterfaceC18624m field, int i11, int i12, List zerosToAdd) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(zerosToAdd, "zerosToAdd");
        this.f54046a = field;
        this.f54047b = i11;
        this.f54048c = i12;
        this.f54049d = zerosToAdd;
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: a */
    public InterfaceC20119e mo59836a() {
        return new C20118d(new DecimalFractionFieldFormatDirective$formatter$1(this.f54046a.mo59866a()), this.f54047b, this.f54048c, this.f54049d);
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: b */
    public C18642l mo59837b() {
        return new C18642l(CollectionsKt.listOf(new NumberSpanParserOperation(CollectionsKt.listOf(new C18634d(this.f54047b, this.f54048c, this.f54046a.mo59866a(), this.f54046a.getName())))), CollectionsKt.emptyList());
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: c */
    public final InterfaceC18624m mo59838c() {
        return this.f54046a;
    }
}
