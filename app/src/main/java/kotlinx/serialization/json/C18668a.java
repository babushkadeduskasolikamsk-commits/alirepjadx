package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import va0.C22469x;

@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m57991d2 = {"Lkotlinx/serialization/json/a;", "Lkotlinx/serialization/json/JsonPrimitive;", "<init>", "()V", "Lqa0/b;", "serializer", "()Lqa0/b;", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "content", "", "d", "()Z", "isString", "kotlinx-serialization-json"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable(with = C22469x.class)
/* renamed from: kotlinx.serialization.json.a */
/* loaded from: classes3.dex */
public final class C18668a extends JsonPrimitive {

    @NotNull
    public static final C18668a INSTANCE = new C18668a();

    /* renamed from: a, reason: from kotlin metadata */
    public static final String content = "null";

    public C18668a() {
        super(null);
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    /* renamed from: b */
    public String mo59971b() {
        return content;
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    /* renamed from: d */
    public boolean mo59972d() {
        return false;
    }

    @NotNull
    public final InterfaceC20417b serializer() {
        return C22469x.f66782a;
    }
}
