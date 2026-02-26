package androidx.window.layout;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.window.layout.s */
/* loaded from: classes3.dex */
public final class C2909s {

    /* renamed from: a */
    public final List f10536a;

    public C2909s(List displayFeatures) {
        Intrinsics.checkNotNullParameter(displayFeatures, "displayFeatures");
        this.f10536a = displayFeatures;
    }

    /* renamed from: a */
    public final List m13688a() {
        return this.f10536a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(C2909s.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.f10536a, ((C2909s) obj).f10536a);
    }

    public int hashCode() {
        return this.f10536a.hashCode();
    }

    public String toString() {
        return CollectionsKt.joinToString$default(this.f10536a, AVFSCacheConstants.COMMA_SEP, "WindowLayoutInfo{ DisplayFeatures[", "] }", 0, null, null, 56, null);
    }
}
