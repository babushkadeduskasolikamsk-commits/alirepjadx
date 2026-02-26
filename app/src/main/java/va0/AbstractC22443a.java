package va0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.internal.AbstractC18678e0;
import kotlinx.serialization.json.internal.AbstractC18706s0;
import kotlinx.serialization.json.internal.AbstractC18712v0;
import kotlinx.serialization.json.internal.AbstractC18716x0;
import kotlinx.serialization.json.internal.C18680f0;
import kotlinx.serialization.json.internal.C18698o0;
import kotlinx.serialization.json.internal.C18704r0;
import kotlinx.serialization.json.internal.C18711v;
import kotlinx.serialization.json.internal.WriteMode;
import kotlinx.serialization.modules.AbstractC18721b;
import kotlinx.serialization.modules.AbstractC18722c;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20427l;
import qa0.InterfaceC20438w;

/* renamed from: va0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC22443a implements InterfaceC20438w {

    /* renamed from: d */
    public static final a f66721d = new a(null);

    /* renamed from: a */
    public final C22450e f66722a;

    /* renamed from: b */
    public final AbstractC18721b f66723b;

    /* renamed from: c */
    public final C18711v f66724c;

    /* renamed from: va0.a$a */
    public static final class a extends AbstractC22443a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
            super(new C22450e(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), AbstractC18722c.m60270a(), null);
        }
    }

    public /* synthetic */ AbstractC22443a(C22450e c22450e, AbstractC18721b abstractC18721b, DefaultConstructorMarker defaultConstructorMarker) {
        this(c22450e, abstractC18721b);
    }

    @Override // qa0.InterfaceC20426k
    /* renamed from: a */
    public AbstractC18721b mo65355a() {
        return this.f66723b;
    }

    @Override // qa0.InterfaceC20438w
    /* renamed from: b */
    public final String mo65388b(InterfaceC20427l serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        C18680f0 c18680f0 = new C18680f0();
        try {
            AbstractC18678e0.m60141a(this, c18680f0, serializer, obj);
            return c18680f0.toString();
        } finally {
            c18680f0.m60149g();
        }
    }

    @Override // qa0.InterfaceC20438w
    /* renamed from: c */
    public final Object mo65389c(InterfaceC20416a deserializer, String string) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(string, "string");
        C18704r0 c18704r0M60231a = AbstractC18706s0.m60231a(this, string);
        Object objMo60089x = new C18698o0(this, WriteMode.OBJ, c18704r0M60231a, deserializer.getDescriptor(), null).mo60089x(deserializer);
        c18704r0M60231a.m60028v();
        return objMo60089x;
    }

    /* renamed from: d */
    public final Object m71657d(InterfaceC20416a deserializer, JsonElement element) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(element, "element");
        return AbstractC18712v0.m60242a(this, element, deserializer);
    }

    /* renamed from: e */
    public final JsonElement m71658e(InterfaceC20427l serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        return AbstractC18716x0.m60247d(this, obj, serializer);
    }

    /* renamed from: f */
    public final C22450e m71659f() {
        return this.f66722a;
    }

    /* renamed from: g */
    public final C18711v m71660g() {
        return this.f66724c;
    }

    /* renamed from: h */
    public final JsonElement m71661h(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return (JsonElement) mo65389c(C22461p.f66774a, string);
    }

    public AbstractC22443a(C22450e c22450e, AbstractC18721b abstractC18721b) {
        this.f66722a = c22450e;
        this.f66723b = abstractC18721b;
        this.f66724c = new C18711v();
    }
}
