package kotlinx.serialization.json.internal;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import sa0.AbstractC21490d;
import sa0.AbstractC21500n;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ua0.AbstractC22182w0;
import va0.AbstractC22443a;
import va0.AbstractC22448c0;
import va0.AbstractC22454i;

/* renamed from: kotlinx.serialization.json.internal.g0 */
/* loaded from: classes3.dex */
public class C18682g0 extends AbstractC18673c {

    /* renamed from: g */
    public final JsonObject f54214g;

    /* renamed from: h */
    public final InterfaceC21492f f54215h;

    /* renamed from: i */
    public int f54216i;

    /* renamed from: j */
    public boolean f54217j;

    public /* synthetic */ C18682g0(AbstractC22443a abstractC22443a, JsonObject jsonObject, String str, InterfaceC21492f interfaceC21492f, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC22443a, jsonObject, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : interfaceC21492f);
    }

    /* renamed from: C0 */
    public final boolean m60151C0(InterfaceC21492f interfaceC21492f, int i11) {
        boolean z11 = (mo60073d().m71659f().m71686j() || interfaceC21492f.mo68987i(i11) || !interfaceC21492f.mo68985g(i11).mo68980b()) ? false : true;
        this.f54217j = z11;
        return z11;
    }

    /* renamed from: D0 */
    public final boolean m60152D0(InterfaceC21492f interfaceC21492f, int i11, String str) {
        AbstractC22443a abstractC22443aMo60073d = mo60073d();
        boolean zMo68987i = interfaceC21492f.mo68987i(i11);
        InterfaceC21492f interfaceC21492fMo68985g = interfaceC21492f.mo68985g(i11);
        if (zMo68987i && !interfaceC21492fMo68985g.mo68980b() && (mo60077l0(str) instanceof C18668a)) {
            return true;
        }
        if (!Intrinsics.areEqual(interfaceC21492fMo68985g.getKind(), AbstractC21500n.b.f63756a) || (interfaceC21492fMo68985g.mo68980b() && (mo60077l0(str) instanceof C18668a))) {
            return false;
        }
        JsonElement jsonElementMo60077l0 = mo60077l0(str);
        JsonPrimitive jsonPrimitive = jsonElementMo60077l0 instanceof JsonPrimitive ? (JsonPrimitive) jsonElementMo60077l0 : null;
        String strM71703f = jsonPrimitive != null ? AbstractC22454i.m71703f(jsonPrimitive) : null;
        if (strM71703f == null) {
            return false;
        }
        return AbstractC18670a0.m60039i(interfaceC21492fMo68985g, abstractC22443aMo60073d, strM71703f) == -3 && (zMo68987i || (!abstractC22443aMo60073d.m71659f().m71686j() && interfaceC21492fMo68985g.mo68980b()));
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18673c
    /* renamed from: E0 */
    public JsonObject mo60092z0() {
        return this.f54214g;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18673c, ta0.InterfaceC21831e
    /* renamed from: F */
    public boolean mo60058F() {
        return !this.f54217j && super.mo60058F();
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18673c, ta0.InterfaceC21831e
    /* renamed from: b */
    public InterfaceC21829c mo60071b(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (descriptor != this.f54215h) {
            return super.mo60071b(descriptor);
        }
        AbstractC22443a abstractC22443aMo60073d = mo60073d();
        JsonElement jsonElementM60078m0 = m60078m0();
        String strMo68986h = this.f54215h.mo68986h();
        if (jsonElementM60078m0 instanceof JsonObject) {
            return new C18682g0(abstractC22443aMo60073d, (JsonObject) jsonElementM60078m0, m60091y0(), this.f54215h);
        }
        throw AbstractC18717y.m60254f(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementM60078m0.getClass()).getSimpleName() + " as the serialized body of " + strMo68986h + " at element: " + m70586i0(), jsonElementM60078m0.toString());
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18673c, ta0.InterfaceC21829c
    /* renamed from: c */
    public void mo60072c(InterfaceC21492f descriptor) {
        Set setPlus;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.f54197f.m71687k() || (descriptor.getKind() instanceof AbstractC21490d)) {
            return;
        }
        AbstractC18670a0.m60043m(descriptor, mo60073d());
        if (this.f54197f.m71691o()) {
            Set setM70676a = AbstractC22182w0.m70676a(descriptor);
            Map map = (Map) AbstractC22448c0.m71670a(mo60073d()).m60239a(descriptor, AbstractC18670a0.m60037g());
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = SetsKt.emptySet();
            }
            setPlus = SetsKt.plus(setM70676a, (Iterable) setKeySet);
        } else {
            setPlus = AbstractC22182w0.m70676a(descriptor);
        }
        for (String str : mo60092z0().keySet()) {
            if (!setPlus.contains(str) && !Intrinsics.areEqual(str, m60091y0())) {
                throw AbstractC18717y.m60255g(str, mo60092z0().toString());
            }
        }
    }

    @Override // ua0.AbstractC22138m1
    /* renamed from: f0 */
    public String mo60154f0(InterfaceC21492f descriptor, int i11) {
        Object next;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        AbstractC18670a0.m60043m(descriptor, mo60073d());
        String strMo68983e = descriptor.mo68983e(i11);
        if (!this.f54197f.m71691o() || mo60092z0().keySet().contains(strMo68983e)) {
            return strMo68983e;
        }
        Map mapM60035e = AbstractC18670a0.m60035e(mo60073d(), descriptor);
        Iterator<T> it = mo60092z0().keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = (Integer) mapM60035e.get((String) next);
            if (num != null && num.intValue() == i11) {
                break;
            }
        }
        String str = (String) next;
        return str != null ? str : strMo68983e;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18673c
    /* renamed from: l0 */
    public JsonElement mo60077l0(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return (JsonElement) MapsKt.getValue(mo60092z0(), tag);
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: w */
    public int mo60093w(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        while (this.f54216i < descriptor.mo68982d()) {
            int i11 = this.f54216i;
            this.f54216i = i11 + 1;
            String strMo70583Z = mo70583Z(descriptor, i11);
            int i12 = this.f54216i - 1;
            this.f54217j = false;
            if (mo60092z0().containsKey(strMo70583Z) || m60151C0(descriptor, i12)) {
                if (!this.f54197f.m71683g() || !m60152D0(descriptor, i12, strMo70583Z)) {
                    return i12;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18682g0(AbstractC22443a json, JsonObject value, String str, InterfaceC21492f interfaceC21492f) {
        super(json, value, str, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f54214g = value;
        this.f54215h = interfaceC21492f;
    }
}
