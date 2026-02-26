package va0;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.serialization.json.JsonObject;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.AbstractC21500n;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: va0.a0 */
/* loaded from: classes3.dex */
public final class C22444a0 implements InterfaceC20417b {

    /* renamed from: a */
    public static final C22444a0 f66725a = new C22444a0();

    /* renamed from: b */
    public static final InterfaceC21492f f66726b = a.f66727b;

    /* renamed from: va0.a0$a */
    public static final class a implements InterfaceC21492f {

        /* renamed from: b */
        public static final a f66727b = new a();

        /* renamed from: c */
        public static final String f66728c = "kotlinx.serialization.json.JsonObject";

        /* renamed from: a */
        public final /* synthetic */ InterfaceC21492f f66729a = AbstractC20722a.m66300k(AbstractC20722a.m66287I(StringCompanionObject.INSTANCE), C22461p.f66774a).getDescriptor();

        @Override // sa0.InterfaceC21492f
        /* renamed from: b */
        public boolean mo68980b() {
            return this.f66729a.mo68980b();
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: c */
        public int mo68981c(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.f66729a.mo68981c(name);
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: d */
        public int mo68982d() {
            return this.f66729a.mo68982d();
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: e */
        public String mo68983e(int i11) {
            return this.f66729a.mo68983e(i11);
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: f */
        public List mo68984f(int i11) {
            return this.f66729a.mo68984f(i11);
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: g */
        public InterfaceC21492f mo68985g(int i11) {
            return this.f66729a.mo68985g(i11);
        }

        @Override // sa0.InterfaceC21492f
        public List getAnnotations() {
            return this.f66729a.getAnnotations();
        }

        @Override // sa0.InterfaceC21492f
        public AbstractC21500n getKind() {
            return this.f66729a.getKind();
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: h */
        public String mo68986h() {
            return f66728c;
        }

        @Override // sa0.InterfaceC21492f
        /* renamed from: i */
        public boolean mo68987i(int i11) {
            return this.f66729a.mo68987i(i11);
        }

        @Override // sa0.InterfaceC21492f
        public boolean isInline() {
            return this.f66729a.isInline();
        }
    }

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JsonObject deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        AbstractC22462q.m71734g(decoder);
        return new JsonObject((Map) AbstractC20722a.m66300k(AbstractC20722a.m66287I(StringCompanionObject.INSTANCE), C22461p.f66774a).deserialize(decoder));
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, JsonObject value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        AbstractC22462q.m71735h(encoder);
        AbstractC20722a.m66300k(AbstractC20722a.m66287I(StringCompanionObject.INSTANCE), C22461p.f66774a).serialize(encoder, value);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f66726b;
    }
}
