package sa0;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: sa0.a */
/* loaded from: classes3.dex */
public final class C21487a {

    /* renamed from: a */
    public final String f63714a;

    /* renamed from: b */
    public List f63715b;

    /* renamed from: c */
    public final List f63716c;

    /* renamed from: d */
    public final Set f63717d;

    /* renamed from: e */
    public final List f63718e;

    /* renamed from: f */
    public final List f63719f;

    /* renamed from: g */
    public final List f63720g;

    public C21487a(String serialName) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f63714a = serialName;
        this.f63715b = CollectionsKt.emptyList();
        this.f63716c = new ArrayList();
        this.f63717d = new HashSet();
        this.f63718e = new ArrayList();
        this.f63719f = new ArrayList();
        this.f63720g = new ArrayList();
    }

    /* renamed from: b */
    public static /* synthetic */ void m68968b(C21487a c21487a, String str, InterfaceC21492f interfaceC21492f, List list, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        c21487a.m68969a(str, interfaceC21492f, list, z11);
    }

    /* renamed from: a */
    public final void m68969a(String elementName, InterfaceC21492f descriptor, List annotations, boolean z11) {
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        if (this.f63717d.add(elementName)) {
            this.f63716c.add(elementName);
            this.f63718e.add(descriptor);
            this.f63719f.add(annotations);
            this.f63720g.add(Boolean.valueOf(z11));
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + elementName + "' is already registered in " + this.f63714a).toString());
    }

    /* renamed from: c */
    public final List m68970c() {
        return this.f63715b;
    }

    /* renamed from: d */
    public final List m68971d() {
        return this.f63719f;
    }

    /* renamed from: e */
    public final List m68972e() {
        return this.f63718e;
    }

    /* renamed from: f */
    public final List m68973f() {
        return this.f63716c;
    }

    /* renamed from: g */
    public final List m68974g() {
        return this.f63720g;
    }

    /* renamed from: h */
    public final void m68975h(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f63715b = list;
    }
}
