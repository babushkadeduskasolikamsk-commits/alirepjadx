package kotlinx.datetime.internal.format;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.C18642l;
import kotlinx.datetime.internal.format.parser.InterfaceC18631a;
import kotlinx.datetime.internal.format.parser.StringSetParserOperation;
import pa0.C20124j;
import pa0.InterfaceC20119e;

/* loaded from: classes6.dex */
public abstract class NamedUnsignedIntFieldFormatDirective implements InterfaceC18622k {

    /* renamed from: a */
    public final C18652w f54050a;

    /* renamed from: b */
    public final List f54051b;

    /* renamed from: c */
    public final String f54052c;

    /* renamed from: kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$a */
    public final class C18609a implements InterfaceC18631a {
        public C18609a() {
        }

        @Override // kotlinx.datetime.internal.format.parser.InterfaceC18631a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo59844c(Object obj, String newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            Integer num = (Integer) NamedUnsignedIntFieldFormatDirective.this.m59843g().mo59866a().mo59844c(obj, Integer.valueOf(NamedUnsignedIntFieldFormatDirective.this.f54051b.indexOf(newValue) + NamedUnsignedIntFieldFormatDirective.this.m59843g().m59923f()));
            if (num == null) {
                return null;
            }
            NamedUnsignedIntFieldFormatDirective namedUnsignedIntFieldFormatDirective = NamedUnsignedIntFieldFormatDirective.this;
            return (String) namedUnsignedIntFieldFormatDirective.f54051b.get(num.intValue() - namedUnsignedIntFieldFormatDirective.m59843g().m59923f());
        }

        @Override // kotlinx.datetime.internal.format.parser.InterfaceC18631a
        public String getName() {
            return NamedUnsignedIntFieldFormatDirective.this.f54052c;
        }
    }

    public NamedUnsignedIntFieldFormatDirective(C18652w field, List values, String name) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f54050a = field;
        this.f54051b = values;
        this.f54052c = name;
        if (values.size() == (field.m59922e() - field.m59923f()) + 1) {
            return;
        }
        throw new IllegalArgumentException(("The number of values (" + values.size() + ") in " + values + " does not match the range of the field (" + ((field.m59922e() - field.m59923f()) + 1) + ')').toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public final String m59842h(Object obj) {
        int iIntValue = ((Number) this.f54050a.mo59866a().mo59858b(obj)).intValue();
        String str = (String) CollectionsKt.getOrNull(this.f54051b, iIntValue - this.f54050a.m59923f());
        if (str != null) {
            return str;
        }
        return "The value " + iIntValue + " of " + this.f54050a.getName() + " does not have a corresponding string representation";
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: a */
    public InterfaceC20119e mo59836a() {
        return new C20124j(new NamedUnsignedIntFieldFormatDirective$formatter$1(this));
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: b */
    public C18642l mo59837b() {
        return new C18642l(CollectionsKt.listOf(new StringSetParserOperation(this.f54051b, new C18609a(), "one of " + this.f54051b + " for " + this.f54052c)), CollectionsKt.emptyList());
    }

    @Override // kotlinx.datetime.internal.format.InterfaceC18622k
    /* renamed from: c */
    public /* bridge */ /* synthetic */ InterfaceC18624m mo59838c() {
        return this.f54050a;
    }

    /* renamed from: g */
    public final C18652w m59843g() {
        return this.f54050a;
    }
}
