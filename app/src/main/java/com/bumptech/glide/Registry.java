package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.core.util.InterfaceC1611f;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C8318f;
import com.bumptech.glide.load.data.InterfaceC8317e;
import com.bumptech.glide.load.engine.C8353g;
import com.bumptech.glide.load.engine.C8363q;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.ModelLoaderRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p197ev.InterfaceC14297a;
import p197ev.InterfaceC14302f;
import p197ev.InterfaceC14303g;
import p439nv.C19520f;
import p439nv.InterfaceC19519e;
import p499pv.C20290a;
import p499pv.C20291b;
import p499pv.C20292c;
import p499pv.C20293d;
import p499pv.C20294e;
import p499pv.C20295f;
import p659uv.AbstractC22287a;

/* loaded from: classes.dex */
public class Registry {

    /* renamed from: a */
    public final ModelLoaderRegistry f25481a;

    /* renamed from: b */
    public final C20290a f25482b;

    /* renamed from: c */
    public final C20294e f25483c;

    /* renamed from: d */
    public final C20295f f25484d;

    /* renamed from: e */
    public final C8318f f25485e;

    /* renamed from: f */
    public final C19520f f25486f;

    /* renamed from: g */
    public final C20291b f25487g;

    /* renamed from: h */
    public final C20293d f25488h = new C20293d();

    /* renamed from: i */
    public final C20292c f25489i = new C20292c();

    /* renamed from: j */
    public final InterfaceC1611f f25490j;

    /* loaded from: classes4.dex */
    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    /* loaded from: classes4.dex */
    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    /* loaded from: classes4.dex */
    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m11, @NonNull List<ModelLoader<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m11);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* loaded from: classes4.dex */
    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* loaded from: classes4.dex */
    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        InterfaceC1611f interfaceC1611fM70963e = AbstractC22287a.m70963e();
        this.f25490j = interfaceC1611fM70963e;
        this.f25481a = new ModelLoaderRegistry(interfaceC1611fM70963e);
        this.f25482b = new C20290a();
        this.f25483c = new C20294e();
        this.f25484d = new C20295f();
        this.f25485e = new C8318f();
        this.f25486f = new C19520f();
        this.f25487g = new C20291b();
        m31200s(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    /* renamed from: a */
    public Registry m31182a(Class cls, InterfaceC14297a interfaceC14297a) {
        this.f25482b.m64950a(cls, interfaceC14297a);
        return this;
    }

    /* renamed from: b */
    public Registry m31183b(Class cls, InterfaceC14303g interfaceC14303g) {
        this.f25484d.m64967a(cls, interfaceC14303g);
        return this;
    }

    /* renamed from: c */
    public Registry m31184c(Class cls, Class cls2, ModelLoaderFactory modelLoaderFactory) {
        this.f25481a.append(cls, cls2, modelLoaderFactory);
        return this;
    }

    /* renamed from: d */
    public Registry m31185d(Class cls, Class cls2, InterfaceC14302f interfaceC14302f) {
        m31186e("legacy_append", cls, cls2, interfaceC14302f);
        return this;
    }

    /* renamed from: e */
    public Registry m31186e(String str, Class cls, Class cls2, InterfaceC14302f interfaceC14302f) {
        this.f25483c.m64961a(str, interfaceC14302f, cls, cls2);
        return this;
    }

    /* renamed from: f */
    public final List m31187f(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f25483c.m64964d(cls, cls2)) {
            for (Class cls5 : this.f25486f.m62536b(cls4, cls3)) {
                arrayList.add(new C8353g(cls, cls4, cls5, this.f25483c.m64962b(cls, cls4), this.f25486f.m62535a(cls4, cls5), this.f25490j));
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public List m31188g() {
        List listM64954b = this.f25487g.m64954b();
        if (listM64954b.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listM64954b;
    }

    /* renamed from: h */
    public C8363q m31189h(Class cls, Class cls2, Class cls3) {
        Class cls4;
        Class cls5;
        Class cls6;
        C8363q c8363qM64955a = this.f25489i.m64955a(cls, cls2, cls3);
        C8363q c8363q = null;
        if (this.f25489i.m64957c(c8363qM64955a)) {
            return null;
        }
        if (c8363qM64955a != null) {
            return c8363qM64955a;
        }
        List listM31187f = m31187f(cls, cls2, cls3);
        if (listM31187f.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            c8363q = new C8363q(cls4, cls5, cls6, listM31187f, this.f25490j);
        }
        this.f25489i.m64958d(cls4, cls5, cls6, c8363q);
        return c8363q;
    }

    /* renamed from: i */
    public List m31190i(Object obj) {
        return this.f25481a.getModelLoaders(obj);
    }

    /* renamed from: j */
    public List m31191j(Class cls, Class cls2, Class cls3) {
        List listM64959a = this.f25488h.m64959a(cls, cls2, cls3);
        if (listM64959a == null) {
            listM64959a = new ArrayList();
            Iterator<Class<?>> it = this.f25481a.getDataClasses(cls).iterator();
            while (it.hasNext()) {
                for (Class cls4 : this.f25483c.m64964d(it.next(), cls2)) {
                    if (!this.f25486f.m62536b(cls4, cls3).isEmpty() && !listM64959a.contains(cls4)) {
                        listM64959a.add(cls4);
                    }
                }
            }
            this.f25488h.m64960b(cls, cls2, cls3, Collections.unmodifiableList(listM64959a));
        }
        return listM64959a;
    }

    /* renamed from: k */
    public InterfaceC14303g m31192k(InterfaceC8365s interfaceC8365s) {
        InterfaceC14303g interfaceC14303gM64968b = this.f25484d.m64968b(interfaceC8365s.mo31588b());
        if (interfaceC14303gM64968b != null) {
            return interfaceC14303gM64968b;
        }
        throw new NoResultEncoderAvailableException(interfaceC8365s.mo31588b());
    }

    /* renamed from: l */
    public InterfaceC8317e m31193l(Object obj) {
        return this.f25485e.m31369a(obj);
    }

    /* renamed from: m */
    public InterfaceC14297a m31194m(Object obj) {
        InterfaceC14297a interfaceC14297aM64951b = this.f25482b.m64951b(obj.getClass());
        if (interfaceC14297aM64951b != null) {
            return interfaceC14297aM64951b;
        }
        throw new NoSourceEncoderAvailableException(obj.getClass());
    }

    /* renamed from: n */
    public boolean m31195n(InterfaceC8365s interfaceC8365s) {
        return this.f25484d.m64968b(interfaceC8365s.mo31588b()) != null;
    }

    /* renamed from: o */
    public Registry m31196o(ImageHeaderParser imageHeaderParser) {
        this.f25487g.m64953a(imageHeaderParser);
        return this;
    }

    /* renamed from: p */
    public Registry m31197p(InterfaceC8317e.a aVar) {
        this.f25485e.m31370b(aVar);
        return this;
    }

    /* renamed from: q */
    public Registry m31198q(Class cls, Class cls2, InterfaceC19519e interfaceC19519e) {
        this.f25486f.m62537c(cls, cls2, interfaceC19519e);
        return this;
    }

    /* renamed from: r */
    public Registry m31199r(Class cls, Class cls2, ModelLoaderFactory modelLoaderFactory) {
        this.f25481a.replace(cls, cls2, modelLoaderFactory);
        return this;
    }

    /* renamed from: s */
    public final Registry m31200s(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        this.f25483c.m64965e(arrayList);
        return this;
    }
}
