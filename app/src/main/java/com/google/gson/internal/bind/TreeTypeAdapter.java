package com.google.gson.internal.bind;

import com.google.gson.AbstractC12373i;
import com.google.gson.Gson;
import com.google.gson.InterfaceC12367g;
import com.google.gson.InterfaceC12372h;
import com.google.gson.InterfaceC12447m;
import com.google.gson.InterfaceC12448n;
import com.google.gson.InterfaceC12450p;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.AbstractC12380a;
import com.google.gson.internal.AbstractC12438i;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;

/* loaded from: classes5.dex */
public final class TreeTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {

    /* renamed from: a */
    public final InterfaceC12448n f37285a;

    /* renamed from: b */
    public final InterfaceC12372h f37286b;

    /* renamed from: c */
    public final Gson f37287c;

    /* renamed from: d */
    public final TypeToken f37288d;

    /* renamed from: e */
    public final InterfaceC12450p f37289e;

    /* renamed from: f */
    public final C12393b f37290f;

    /* renamed from: g */
    public final boolean f37291g;

    /* renamed from: h */
    public volatile TypeAdapter f37292h;

    public static final class SingleTypeFactory implements InterfaceC12450p {

        /* renamed from: a */
        public final TypeToken f37293a;

        /* renamed from: b */
        public final boolean f37294b;

        /* renamed from: c */
        public final Class f37295c;

        /* renamed from: d */
        public final InterfaceC12448n f37296d;

        /* renamed from: e */
        public final InterfaceC12372h f37297e;

        public SingleTypeFactory(Object obj, TypeToken typeToken, boolean z11, Class cls) {
            InterfaceC12448n interfaceC12448n = obj instanceof InterfaceC12448n ? (InterfaceC12448n) obj : null;
            this.f37296d = interfaceC12448n;
            InterfaceC12372h interfaceC12372h = obj instanceof InterfaceC12372h ? (InterfaceC12372h) obj : null;
            this.f37297e = interfaceC12372h;
            AbstractC12380a.m44688a((interfaceC12448n == null && interfaceC12372h == null) ? false : true);
            this.f37293a = typeToken;
            this.f37294b = z11;
            this.f37295c = cls;
        }

        @Override // com.google.gson.InterfaceC12450p
        /* renamed from: c */
        public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
            TypeToken typeToken2 = this.f37293a;
            if (typeToken2 != null ? typeToken2.equals(typeToken) || (this.f37294b && this.f37293a.m44864e() == typeToken.m44863d()) : this.f37295c.isAssignableFrom(typeToken.m44863d())) {
                return new TreeTypeAdapter(this.f37296d, this.f37297e, gson, typeToken, this);
            }
            return null;
        }
    }

    /* renamed from: com.google.gson.internal.bind.TreeTypeAdapter$b */
    public final class C12393b implements InterfaceC12447m, InterfaceC12367g {
        public C12393b() {
        }

        @Override // com.google.gson.InterfaceC12367g
        /* renamed from: a */
        public Object mo44629a(AbstractC12373i abstractC12373i, Type type) {
            return TreeTypeAdapter.this.f37287c.m44580i(abstractC12373i, type);
        }
    }

    public TreeTypeAdapter(InterfaceC12448n interfaceC12448n, InterfaceC12372h interfaceC12372h, Gson gson, TypeToken typeToken, InterfaceC12450p interfaceC12450p, boolean z11) {
        this.f37290f = new C12393b();
        this.f37285a = interfaceC12448n;
        this.f37286b = interfaceC12372h;
        this.f37287c = gson;
        this.f37288d = typeToken;
        this.f37289e = interfaceC12450p;
        this.f37291g = z11;
    }

    /* renamed from: g */
    private TypeAdapter m44737g() {
        TypeAdapter typeAdapter = this.f37292h;
        if (typeAdapter != null) {
            return typeAdapter;
        }
        TypeAdapter typeAdapterM44589r = this.f37287c.m44589r(this.f37289e, this.f37288d);
        this.f37292h = typeAdapterM44589r;
        return typeAdapterM44589r;
    }

    /* renamed from: h */
    public static InterfaceC12450p m44738h(TypeToken typeToken, Object obj) {
        return new SingleTypeFactory(obj, typeToken, typeToken.m44864e() == typeToken.m44863d(), null);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: c */
    public Object mo21166c(JsonReader jsonReader) {
        if (this.f37286b == null) {
            return m44737g().mo21166c(jsonReader);
        }
        AbstractC12373i abstractC12373iM44830a = AbstractC12438i.m44830a(jsonReader);
        if (this.f37291g && abstractC12373iM44830a.m44646o()) {
            return null;
        }
        return this.f37286b.deserialize(abstractC12373iM44830a, this.f37288d.m44864e(), this.f37290f);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: e */
    public void mo21167e(JsonWriter jsonWriter, Object obj) throws IOException {
        InterfaceC12448n interfaceC12448n = this.f37285a;
        if (interfaceC12448n == null) {
            m44737g().mo21167e(jsonWriter, obj);
        } else if (this.f37291g && obj == null) {
            jsonWriter.nullValue();
        } else {
            AbstractC12438i.m44831b(interfaceC12448n.serialize(obj, this.f37288d.m44864e(), this.f37290f), jsonWriter);
        }
    }

    @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
    /* renamed from: f */
    public TypeAdapter mo44608f() {
        return this.f37285a != null ? this : m44737g();
    }

    public TreeTypeAdapter(InterfaceC12448n interfaceC12448n, InterfaceC12372h interfaceC12372h, Gson gson, TypeToken typeToken, InterfaceC12450p interfaceC12450p) {
        this(interfaceC12448n, interfaceC12372h, gson, typeToken, interfaceC12450p, true);
    }
}
