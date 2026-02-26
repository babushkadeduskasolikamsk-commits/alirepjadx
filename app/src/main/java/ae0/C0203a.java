package ae0;

import fe0.InterfaceC14474a;
import he0.C15111b;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ae0.a */
/* loaded from: classes3.dex */
public final class C0203a {

    /* renamed from: e */
    public static final a f475e = new a(null);

    /* renamed from: a */
    public final InterfaceC14474a f476a;

    /* renamed from: b */
    public final int f477b;

    /* renamed from: c */
    public final int f478c;

    /* renamed from: d */
    public final int f479d;

    /* renamed from: ae0.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C0203a(InterfaceC14474a rootWidget, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(rootWidget, "rootWidget");
        this.f476a = rootWidget;
        this.f477b = i11;
        this.f478c = i12;
        this.f479d = i13;
    }

    /* renamed from: b */
    public static /* synthetic */ C0203a m663b(C0203a c0203a, InterfaceC14474a interfaceC14474a, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC14474a = c0203a.f476a;
        }
        if ((i14 & 2) != 0) {
            i11 = c0203a.f477b;
        }
        if ((i14 & 4) != 0) {
            i12 = c0203a.f478c;
        }
        if ((i14 & 8) != 0) {
            i13 = c0203a.f479d;
        }
        return c0203a.m664a(interfaceC14474a, i11, i12, i13);
    }

    /* renamed from: a */
    public final C0203a m664a(InterfaceC14474a rootWidget, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(rootWidget, "rootWidget");
        return new C0203a(rootWidget, i11, i12, i13);
    }

    /* renamed from: c */
    public final InterfaceC14474a m665c(InterfaceC14474a interfaceC14474a, String str) {
        if (Intrinsics.areEqual(interfaceC14474a.getName(), str)) {
            return interfaceC14474a;
        }
        if (!(interfaceC14474a instanceof C15111b)) {
            return null;
        }
        Iterator it = ((C15111b) interfaceC14474a).m52812g().iterator();
        while (it.hasNext()) {
            InterfaceC14474a interfaceC14474aM665c = m665c((C15111b) it.next(), str);
            if (interfaceC14474aM665c != null) {
                return interfaceC14474aM665c;
            }
        }
        return null;
    }

    /* renamed from: d */
    public final InterfaceC14474a m666d(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return m665c(this.f476a, name);
    }

    /* renamed from: e */
    public final int m667e() {
        return this.f479d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0203a)) {
            return false;
        }
        C0203a c0203a = (C0203a) obj;
        return Intrinsics.areEqual(this.f476a, c0203a.f476a) && this.f477b == c0203a.f477b && this.f478c == c0203a.f478c && this.f479d == c0203a.f479d;
    }

    /* renamed from: f */
    public final InterfaceC14474a m668f() {
        return this.f476a;
    }

    public int hashCode() {
        return (((((this.f476a.hashCode() * 31) + this.f477b) * 31) + this.f478c) * 31) + this.f479d;
    }

    public String toString() {
        return "Template(rootWidget=" + this.f476a + ", layoutId=" + this.f477b + ", layoutVersion=" + this.f478c + ", renderIndex=" + this.f479d + ")";
    }
}
