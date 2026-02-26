package androidx.window.layout;

import android.graphics.Rect;
import androidx.window.core.C2880b;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.window.layout.t */
/* loaded from: classes3.dex */
public final class C2910t {

    /* renamed from: a */
    public final C2880b f10537a;

    public C2910t(C2880b _bounds) {
        Intrinsics.checkNotNullParameter(_bounds, "_bounds");
        this.f10537a = _bounds;
    }

    /* renamed from: a */
    public final Rect m13689a() {
        return this.f10537a.m13590f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(C2910t.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.f10537a, ((C2910t) obj).f10537a);
    }

    public int hashCode() {
        return this.f10537a.hashCode();
    }

    public String toString() {
        return "WindowMetrics { bounds: " + m13689a() + " }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2910t(Rect bounds) {
        this(new C2880b(bounds));
        Intrinsics.checkNotNullParameter(bounds, "bounds");
    }
}
