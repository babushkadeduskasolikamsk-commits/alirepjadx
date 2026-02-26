package ni;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ni.b */
/* loaded from: classes4.dex */
public final class C19467b {

    /* renamed from: a */
    public final Object f57077a;

    /* renamed from: b */
    public final Function0 f57078b;

    /* renamed from: c */
    public final Function0 f57079c;

    /* renamed from: d */
    public final Function1 f57080d;

    public C19467b(Object obj, Function0 function0, Function0 function02, Function1 function1) {
        this.f57077a = obj;
        this.f57078b = function0;
        this.f57079c = function02;
        this.f57080d = function1;
    }

    /* renamed from: a */
    public final void m62407a() {
        Function1 function1 = this.f57080d;
        if (Intrinsics.areEqual(function1 != null ? (Boolean) function1.invoke(this.f57077a) : null, Boolean.FALSE)) {
            Function0 function0 = this.f57079c;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Function0 function02 = this.f57078b;
        if (function02 != null) {
            function02.invoke();
        }
    }

    /* renamed from: b */
    public final Object m62408b() {
        return this.f57077a;
    }

    /* renamed from: c */
    public final Function0 m62409c() {
        return this.f57079c;
    }

    /* renamed from: d */
    public final Function0 m62410d() {
        return this.f57078b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19467b)) {
            return false;
        }
        C19467b c19467b = (C19467b) obj;
        return Intrinsics.areEqual(this.f57077a, c19467b.f57077a) && Intrinsics.areEqual(this.f57078b, c19467b.f57078b) && Intrinsics.areEqual(this.f57079c, c19467b.f57079c) && Intrinsics.areEqual(this.f57080d, c19467b.f57080d);
    }

    public int hashCode() {
        Object obj = this.f57077a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Function0 function0 = this.f57078b;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0 function02 = this.f57079c;
        int iHashCode3 = (iHashCode2 + (function02 == null ? 0 : function02.hashCode())) * 31;
        Function1 function1 = this.f57080d;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        return "PermissionData(data=" + this.f57077a + ", permissionIsGrantedAction=" + this.f57078b + ", permissionIsDeniedAction=" + this.f57079c + ", resultingActionDeterminant=" + this.f57080d + ")";
    }
}
