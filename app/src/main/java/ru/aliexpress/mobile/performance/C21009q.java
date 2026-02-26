package ru.aliexpress.mobile.performance;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.aliexpress.mobile.performance.q */
/* loaded from: classes3.dex */
public final class C21009q {

    /* renamed from: c */
    public static final a f62338c = new a(null);

    /* renamed from: a */
    public final String f62339a;

    /* renamed from: b */
    public final String f62340b;

    /* renamed from: ru.aliexpress.mobile.performance.q$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
         */
        /* renamed from: a */
        public final boolean m67324a(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            switch (name.hashCode()) {
                case -807062458:
                    if (!name.equals("package")) {
                    }
                    break;
                case 3433103:
                    if (!name.equals("page")) {
                    }
                    break;
                case 555127957:
                    if (!name.equals("instance")) {
                    }
                    break;
                case 580109542:
                    if (!name.equals("vmrange")) {
                    }
                    break;
                case 766267871:
                    if (!name.equals("package_version")) {
                    }
                    break;
                case 1874684019:
                    if (!name.equals("platform")) {
                    }
                    break;
            }
            return false;
        }

        /* renamed from: b */
        public final boolean m67325b(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value.length() <= 100;
        }

        public a() {
        }
    }

    public C21009q(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f62339a = name;
        this.f62340b = value;
        a aVar = f62338c;
        if (aVar.m67324a(name)) {
            if (!aVar.m67325b(value)) {
                throw new IllegalArgumentException("The value is incorrect");
            }
        } else {
            throw new IllegalArgumentException((name + " is a forbidden name for Label").toString());
        }
    }

    /* renamed from: a */
    public final String m67322a() {
        return this.f62339a;
    }

    /* renamed from: b */
    public final String m67323b() {
        return this.f62340b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21009q)) {
            return false;
        }
        C21009q c21009q = (C21009q) obj;
        return Intrinsics.areEqual(this.f62339a, c21009q.f62339a) && Intrinsics.areEqual(this.f62340b, c21009q.f62340b);
    }

    public int hashCode() {
        return (this.f62339a.hashCode() * 31) + this.f62340b.hashCode();
    }

    public String toString() {
        return "Label(name=" + this.f62339a + ", value=" + this.f62340b + ")";
    }
}
