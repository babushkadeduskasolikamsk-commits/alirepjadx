package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import sa0.InterfaceC21492f;
import va0.AbstractC22443a;

/* renamed from: kotlinx.serialization.json.internal.i0 */
/* loaded from: classes3.dex */
public final class C18686i0 extends AbstractC18673c {

    /* renamed from: g */
    public final JsonArray f54219g;

    /* renamed from: h */
    public final int f54220h;

    /* renamed from: i */
    public int f54221i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18686i0(AbstractC22443a json, JsonArray value) {
        super(json, value, null, 4, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f54219g = value;
        this.f54220h = mo60092z0().size();
        this.f54221i = -1;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18673c
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public JsonArray mo60092z0() {
        return this.f54219g;
    }

    @Override // ua0.AbstractC22138m1
    /* renamed from: f0 */
    public String mo60154f0(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return String.valueOf(i11);
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18673c
    /* renamed from: l0 */
    public JsonElement mo60077l0(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return mo60092z0().get(Integer.parseInt(tag));
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: w */
    public int mo60093w(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i11 = this.f54221i;
        if (i11 >= this.f54220h - 1) {
            return -1;
        }
        int i12 = i11 + 1;
        this.f54221i = i12;
        return i12;
    }
}
