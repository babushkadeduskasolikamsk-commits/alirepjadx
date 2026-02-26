package p159di;

import dk.C14059a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: di.c */
/* loaded from: classes.dex */
public final class C14054c implements InterfaceC14053b {

    /* renamed from: a */
    public final List f41589a;

    /* renamed from: b */
    public final String f41590b;

    public C14054c(String key, List forceVariants) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(forceVariants, "forceVariants");
        this.f41589a = forceVariants;
        this.f41590b = key + "_forced_str";
    }

    @Override // p159di.InterfaceC14053b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String mo49697a() {
        return C14059a.m49704b().m49710g(this.f41590b, null);
    }
}
