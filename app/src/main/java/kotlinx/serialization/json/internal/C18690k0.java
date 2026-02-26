package kotlinx.serialization.json.internal;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import sa0.InterfaceC21492f;
import va0.AbstractC22443a;
import va0.AbstractC22454i;

/* renamed from: kotlinx.serialization.json.internal.k0 */
/* loaded from: classes3.dex */
public final class C18690k0 extends C18682g0 {

    /* renamed from: k */
    public final JsonObject f54225k;

    /* renamed from: l */
    public final List f54226l;

    /* renamed from: m */
    public final int f54227m;

    /* renamed from: n */
    public int f54228n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18690k0(AbstractC22443a json, JsonObject value) {
        super(json, value, null, null, 12, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f54225k = value;
        List list = CollectionsKt.toList(mo60092z0().keySet());
        this.f54226l = list;
        this.f54227m = list.size() * 2;
        this.f54228n = -1;
    }

    @Override // kotlinx.serialization.json.internal.C18682g0, kotlinx.serialization.json.internal.AbstractC18673c
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public JsonObject mo60092z0() {
        return this.f54225k;
    }

    @Override // kotlinx.serialization.json.internal.C18682g0, kotlinx.serialization.json.internal.AbstractC18673c, ta0.InterfaceC21829c
    /* renamed from: c */
    public void mo60072c(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // kotlinx.serialization.json.internal.C18682g0, ua0.AbstractC22138m1
    /* renamed from: f0 */
    public String mo60154f0(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return (String) this.f54226l.get(i11 / 2);
    }

    @Override // kotlinx.serialization.json.internal.C18682g0, kotlinx.serialization.json.internal.AbstractC18673c
    /* renamed from: l0 */
    public JsonElement mo60077l0(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.f54228n % 2 == 0 ? AbstractC22454i.m71700c(tag) : (JsonElement) MapsKt.getValue(mo60092z0(), tag);
    }

    @Override // kotlinx.serialization.json.internal.C18682g0, ta0.InterfaceC21829c
    /* renamed from: w */
    public int mo60093w(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i11 = this.f54228n;
        if (i11 >= this.f54227m - 1) {
            return -1;
        }
        int i12 = i11 + 1;
        this.f54228n = i12;
        return i12;
    }
}
