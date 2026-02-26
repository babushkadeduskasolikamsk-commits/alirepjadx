package p159di;

import dk.C14059a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: di.a */
/* loaded from: classes.dex */
public final class C14052a implements InterfaceC14053b {

    /* renamed from: a */
    public final String f41587a;

    /* renamed from: b */
    public final List f41588b;

    public C14052a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f41587a = key + "_forced_bool";
        this.f41588b = CollectionsKt.emptyList();
    }

    @Override // p159di.InterfaceC14053b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean mo49697a() {
        String strM49710g = C14059a.m49704b().m49710g(this.f41587a, null);
        if (strM49710g != null) {
            return StringsKt.toBooleanStrictOrNull(strM49710g);
        }
        return null;
    }
}
