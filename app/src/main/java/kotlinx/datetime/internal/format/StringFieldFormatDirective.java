package kotlinx.datetime.internal.format;

import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.C18642l;
import kotlinx.datetime.internal.format.parser.StringSetParserOperation;
import pa0.C20124j;
import pa0.InterfaceC20119e;

/* loaded from: classes6.dex */
public abstract class StringFieldFormatDirective implements InterfaceC18622k {

    /* renamed from: a */
    public final InterfaceC18624m f54071a;

    /* renamed from: b */
    public final Set f54072b;

    public StringFieldFormatDirective(InterfaceC18624m field, Set acceptedStrings) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(acceptedStrings, "acceptedStrings");
        this.f54071a = field;
        this.f54072b = acceptedStrings;
        if (acceptedStrings.isEmpty()) {
            throw new IllegalArgumentException("The set of accepted strings is empty");
        }
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: a */
    public InterfaceC20119e mo59836a() {
        return new C20124j(new StringFieldFormatDirective$formatter$1(this.f54071a.mo59866a()));
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: b */
    public C18642l mo59837b() {
        return new C18642l(CollectionsKt.listOf(new StringSetParserOperation(this.f54072b, this.f54071a.mo59866a(), this.f54071a.getName())), CollectionsKt.emptyList());
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: c */
    public final InterfaceC18624m mo59838c() {
        return this.f54071a;
    }
}
