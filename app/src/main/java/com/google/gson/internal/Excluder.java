package com.google.gson.internal;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.gson.C12362b;
import com.google.gson.Gson;
import com.google.gson.InterfaceC12361a;
import com.google.gson.InterfaceC12450p;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Excluder implements InterfaceC12450p, Cloneable {

    /* renamed from: g */
    public static final Excluder f37180g = new Excluder();

    /* renamed from: a */
    public double f37181a = -1.0d;

    /* renamed from: b */
    public int f37182b = SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR;

    /* renamed from: c */
    public boolean f37183c = true;

    /* renamed from: d */
    public boolean f37184d;

    /* renamed from: e */
    public List f37185e;

    /* renamed from: f */
    public List f37186f;

    public Excluder() {
        List list = Collections.EMPTY_LIST;
        this.f37185e = list;
        this.f37186f = list;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e11) {
            throw new AssertionError(e11);
        }
    }

    @Override // com.google.gson.InterfaceC12450p
    /* renamed from: c */
    public TypeAdapter mo21165c(final Gson gson, final TypeToken typeToken) {
        Class clsM44863d = typeToken.m44863d();
        boolean zM44671e = m44671e(clsM44863d);
        final boolean z11 = zM44671e || m44672f(clsM44863d, true);
        final boolean z12 = zM44671e || m44672f(clsM44863d, false);
        if (z11 || z12) {
            return new TypeAdapter() { // from class: com.google.gson.internal.Excluder.1

                /* renamed from: a */
                public TypeAdapter f37187a;

                @Override // com.google.gson.TypeAdapter
                /* renamed from: c */
                public Object mo21166c(JsonReader jsonReader) throws IOException {
                    if (!z12) {
                        return m44682f().mo21166c(jsonReader);
                    }
                    jsonReader.skipValue();
                    return null;
                }

                @Override // com.google.gson.TypeAdapter
                /* renamed from: e */
                public void mo21167e(JsonWriter jsonWriter, Object obj) throws IOException {
                    if (z11) {
                        jsonWriter.nullValue();
                    } else {
                        m44682f().mo21167e(jsonWriter, obj);
                    }
                }

                /* renamed from: f */
                public final TypeAdapter m44682f() {
                    TypeAdapter typeAdapter = this.f37187a;
                    if (typeAdapter != null) {
                        return typeAdapter;
                    }
                    TypeAdapter typeAdapterM44589r = gson.m44589r(Excluder.this, typeToken);
                    this.f37187a = typeAdapterM44589r;
                    return typeAdapterM44589r;
                }
            };
        }
        return null;
    }

    /* renamed from: d */
    public boolean m44670d(Class cls, boolean z11) {
        return m44671e(cls) || m44672f(cls, z11);
    }

    /* renamed from: e */
    public final boolean m44671e(Class cls) {
        if (this.f37181a != -1.0d && !m44680q((Since) cls.getAnnotation(Since.class), (Until) cls.getAnnotation(Until.class))) {
            return true;
        }
        if (this.f37183c || !m44676m(cls)) {
            return m44675l(cls);
        }
        return true;
    }

    /* renamed from: f */
    public final boolean m44672f(Class cls, boolean z11) {
        Iterator it = (z11 ? this.f37185e : this.f37186f).iterator();
        while (it.hasNext()) {
            if (((InterfaceC12361a) it.next()).mo44614b(cls)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public boolean m44673h(Field field, boolean z11) {
        Expose expose;
        if ((this.f37182b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f37181a != -1.0d && !m44680q((Since) field.getAnnotation(Since.class), (Until) field.getAnnotation(Until.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f37184d && ((expose = (Expose) field.getAnnotation(Expose.class)) == null || (!z11 ? expose.deserialize() : expose.serialize()))) {
            return true;
        }
        if ((!this.f37183c && m44676m(field.getType())) || m44675l(field.getType())) {
            return true;
        }
        List list = z11 ? this.f37185e : this.f37186f;
        if (list.isEmpty()) {
            return false;
        }
        C12362b c12362b = new C12362b(field);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((InterfaceC12361a) it.next()).mo44613a(c12362b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public Excluder m44674j() {
        Excluder excluderClone = clone();
        excluderClone.f37184d = true;
        return excluderClone;
    }

    /* renamed from: l */
    public final boolean m44675l(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || m44677n(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    /* renamed from: m */
    public final boolean m44676m(Class cls) {
        return cls.isMemberClass() && !m44677n(cls);
    }

    /* renamed from: n */
    public final boolean m44677n(Class cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    /* renamed from: o */
    public final boolean m44678o(Since since) {
        if (since != null) {
            return this.f37181a >= since.value();
        }
        return true;
    }

    /* renamed from: p */
    public final boolean m44679p(Until until) {
        if (until != null) {
            return this.f37181a < until.value();
        }
        return true;
    }

    /* renamed from: q */
    public final boolean m44680q(Since since, Until until) {
        return m44678o(since) && m44679p(until);
    }

    /* renamed from: r */
    public Excluder m44681r(InterfaceC12361a interfaceC12361a, boolean z11, boolean z12) {
        Excluder excluderClone = clone();
        if (z11) {
            ArrayList arrayList = new ArrayList(this.f37185e);
            excluderClone.f37185e = arrayList;
            arrayList.add(interfaceC12361a);
        }
        if (z12) {
            ArrayList arrayList2 = new ArrayList(this.f37186f);
            excluderClone.f37186f = arrayList2;
            arrayList2.add(interfaceC12361a);
        }
        return excluderClone;
    }
}
