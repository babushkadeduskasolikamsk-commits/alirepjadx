package ru.aliexpress.mixer.experimental;

import g90.InterfaceC14798g;
import he0.AbstractC15112c;
import he0.C15111b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kw.C18792b;
import kw.InterfaceC18791a;
import va0.AbstractC22453h;
import va0.C22445b;
import va0.C22471z;

/* renamed from: ru.aliexpress.mixer.experimental.a */
/* loaded from: classes3.dex */
public final class C20906a implements InterfaceC14798g {

    /* renamed from: a */
    public final C18792b f61998a;

    /* renamed from: b */
    public JsonObject f61999b;

    /* renamed from: c */
    public C15111b f62000c;

    public C20906a(C15111b widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.f61998a = new C18792b();
        this.f61999b = m66942b(widget);
        this.f62000c = widget;
    }

    /* renamed from: a */
    public final void m66941a(C15111b widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (!Intrinsics.areEqual(this.f62000c.mo50957b(), widget.mo50957b())) {
            throw new IllegalArgumentException("Widget must not change");
        }
        this.f62000c = widget;
        this.f61999b = m66942b(widget);
        this.f61998a.m60469d();
    }

    /* renamed from: b */
    public final JsonObject m66942b(C15111b c15111b) {
        C22471z c22471z = new C22471z();
        JsonObject jsonObjectM52817l = c15111b.m52817l();
        if (jsonObjectM52817l != null) {
            for (Map.Entry<String, JsonElement> entry : jsonObjectM52817l.entrySet()) {
                c22471z.m71746b(entry.getKey(), entry.getValue());
            }
        }
        JsonObject jsonObjectM52816k = c15111b.m52816k();
        if (jsonObjectM52816k != null) {
            for (Map.Entry<String, JsonElement> entry2 : jsonObjectM52816k.entrySet()) {
                c22471z.m71746b(entry2.getKey(), entry2.getValue());
            }
        }
        return c22471z.m71745a();
    }

    /* renamed from: c */
    public final C15111b m66943c(String str) {
        if (str == null) {
            return null;
        }
        return AbstractC15112c.m52821a(this.f62000c, str);
    }

    /* renamed from: d */
    public final List m66944d(InterfaceC18791a interfaceC18791a) {
        if (!this.f62000c.m52819n()) {
            this.f61998a.m60467b(interfaceC18791a);
        }
        List listM52812g = this.f62000c.m52812g();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM52812g, 10));
        Iterator it = listM52812g.iterator();
        while (it.hasNext()) {
            arrayList.add(((C15111b) it.next()).mo50957b());
        }
        return arrayList;
    }

    /* renamed from: e */
    public final JsonArray m66945e(InterfaceC18791a interfaceC18791a) {
        if (!this.f62000c.m52819n()) {
            this.f61998a.m60467b(interfaceC18791a);
        }
        C22445b c22445b = new C22445b();
        Iterator it = this.f62000c.m52812g().iterator();
        while (it.hasNext()) {
            m66951k(c22445b, (C15111b) it.next());
        }
        return c22445b.m71665b();
    }

    /* renamed from: f */
    public final C15111b m66946f() {
        return this.f62000c;
    }

    /* renamed from: g */
    public final JsonObject m66947g(InterfaceC18791a interfaceC18791a) {
        if (!this.f62000c.m52819n()) {
            this.f61998a.m60467b(interfaceC18791a);
        }
        return this.f61999b;
    }

    @Override // g90.InterfaceC14798g
    public String getId() {
        return this.f62000c.mo50957b();
    }

    /* renamed from: h */
    public final JsonObject m66948h(InterfaceC18791a interfaceC18791a) {
        if (!this.f62000c.m52819n()) {
            this.f61998a.m60467b(interfaceC18791a);
        }
        return this.f62000c.m52816k();
    }

    /* renamed from: i */
    public final JsonObject m66949i(InterfaceC18791a interfaceC18791a) {
        if (!this.f62000c.m52819n()) {
            this.f61998a.m60467b(interfaceC18791a);
        }
        return this.f62000c.m52817l();
    }

    /* renamed from: j */
    public final boolean m66950j(InterfaceC18791a interfaceC18791a) {
        if (this.f62000c.m52819n()) {
            return false;
        }
        this.f61998a.m60467b(interfaceC18791a);
        return true;
    }

    /* renamed from: k */
    public final void m66951k(C22445b c22445b, C15111b c15111b) {
        C22471z c22471z = new C22471z();
        AbstractC22453h.m71697c(c22471z, "id", c15111b.mo50957b());
        AbstractC22453h.m71697c(c22471z, "name", c15111b.getName());
        JsonObject jsonObjectM52815j = c15111b.m52815j();
        if (jsonObjectM52815j != null) {
            c22471z.m71746b("params", jsonObjectM52815j);
        }
        JsonObject jsonObjectM52816k = c15111b.m52816k();
        if (jsonObjectM52816k != null) {
            c22471z.m71746b("props", jsonObjectM52816k);
        }
        List listM52812g = c15111b.m52812g();
        C22445b c22445b2 = new C22445b();
        Iterator it = listM52812g.iterator();
        while (it.hasNext()) {
            m66951k(c22445b2, (C15111b) it.next());
        }
        Unit unit = Unit.INSTANCE;
        c22471z.m71746b("children", c22445b2.m71665b());
        c22445b.m71664a(c22471z.m71745a());
    }
}
