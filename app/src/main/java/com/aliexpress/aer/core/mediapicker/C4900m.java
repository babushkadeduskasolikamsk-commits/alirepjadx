package com.aliexpress.aer.core.mediapicker;

import android.content.Context;
import android.os.Build;
import android.provider.MediaStore;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.AbstractC0470g;
import androidx.view.result.C0469f;
import androidx.view.result.InterfaceC0464a;
import com.aliexpress.aer.core.mediapicker.model.GalleryInput;
import com.aliexpress.aer.core.mediapicker.model.MediaResult;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p350k0.C17622e;
import p350k0.C17624g;
import wf.C22742b;
import wf.C22743c;
import wf.C22745e;
import wf.C22746f;
import wf.C22747g;

/* renamed from: com.aliexpress.aer.core.mediapicker.m */
/* loaded from: classes4.dex */
public final class C4900m implements InterfaceC4892e {

    /* renamed from: i */
    public static final a f17414i = new a(null);

    /* renamed from: a */
    public final C4938v f17415a;

    /* renamed from: b */
    public final C22742b f17416b;

    /* renamed from: c */
    public final AbstractC0467d f17417c;

    /* renamed from: d */
    public final AbstractC0467d f17418d;

    /* renamed from: e */
    public final AbstractC0467d f17419e;

    /* renamed from: f */
    public final AbstractC0467d f17420f;

    /* renamed from: g */
    public final AbstractC0467d f17421g;

    /* renamed from: h */
    public final AbstractC0467d f17422h;

    /* renamed from: com.aliexpress.aer.core.mediapicker.m$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C4900m(C4938v component, final InterfaceC4902o listener) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f17415a = component;
        C22742b c22742b = new C22742b();
        this.f17416b = c22742b;
        this.f17417c = component.m20448f(c22742b, new InterfaceC0464a() { // from class: com.aliexpress.aer.core.mediapicker.f
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                C4900m.m20372o(listener, (MediaResult) obj);
            }
        });
        this.f17418d = component.m20448f(new C22747g(), new InterfaceC0464a() { // from class: com.aliexpress.aer.core.mediapicker.g
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                C4900m.m20376s(listener, (MediaResult) obj);
            }
        });
        this.f17419e = component.m20448f(new C22743c(Build.VERSION.SDK_INT >= 33 ? MediaStore.getPickImagesMaxLimit() : 50), new InterfaceC0464a() { // from class: com.aliexpress.aer.core.mediapicker.h
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                C4900m.m20374q(listener, (MediaResult) obj);
            }
        });
        this.f17420f = component.m20448f(new C22745e(), new InterfaceC0464a() { // from class: com.aliexpress.aer.core.mediapicker.i
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                C4900m.m20370m(listener, (MediaResult) obj);
            }
        });
        this.f17421g = component.m20449g(new C17624g(), new InterfaceC0464a() { // from class: com.aliexpress.aer.core.mediapicker.j
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                C4900m.m20371n(this.f17411a, ((Boolean) obj).booleanValue());
            }
        });
        this.f17422h = component.m20448f(new C22746f(), new InterfaceC0464a() { // from class: com.aliexpress.aer.core.mediapicker.k
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                C4900m.m20375r(listener, (MediaResult) obj);
            }
        });
    }

    /* renamed from: m */
    public static final void m20370m(InterfaceC4902o interfaceC4902o, MediaResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC4902o.mo20381u(it);
    }

    /* renamed from: n */
    public static final void m20371n(C4900m c4900m, boolean z11) {
        if (z11) {
            c4900m.f17420f.m1256a(null);
        } else {
            if (c4900m.f17415a.m20450h()) {
                return;
            }
            c4900m.f17415a.m20452k();
        }
    }

    /* renamed from: o */
    public static final void m20372o(InterfaceC4902o interfaceC4902o, MediaResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC4902o.mo20381u(it);
    }

    /* renamed from: p */
    public static final Unit m20373p(C4900m c4900m) {
        c4900m.f17421g.m1256a("android.permission.CAMERA");
        return Unit.INSTANCE;
    }

    /* renamed from: q */
    public static final void m20374q(InterfaceC4902o interfaceC4902o, MediaResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC4902o.mo20381u(it);
    }

    /* renamed from: r */
    public static final void m20375r(InterfaceC4902o interfaceC4902o, MediaResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC4902o.mo20381u(it);
    }

    /* renamed from: s */
    public static final void m20376s(InterfaceC4902o interfaceC4902o, MediaResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC4902o.mo20381u(it);
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4892e
    /* renamed from: a */
    public void mo20358a(GalleryInput galleryInput) {
        Intrinsics.checkNotNullParameter(galleryInput, "galleryInput");
        this.f17417c.m1256a(galleryInput);
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4892e
    /* renamed from: b */
    public void mo20359b() {
        if (this.f17415a.m20445c() == 0) {
            this.f17420f.m1256a(null);
        } else if (this.f17415a.m20450h()) {
            this.f17415a.m20453m(new Function0() { // from class: com.aliexpress.aer.core.mediapicker.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4900m.m20373p(this.f17413a);
                }
            });
        } else {
            this.f17421g.m1256a("android.permission.CAMERA");
        }
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4892e
    /* renamed from: c */
    public void mo20360c(C17622e.d mediaType, boolean z11) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        C0469f c0469fM1261a = AbstractC0470g.m1261a(mediaType);
        if (z11) {
            this.f17419e.m1256a(c0469fM1261a);
        } else {
            this.f17418d.m1256a(c0469fM1261a);
        }
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4892e
    /* renamed from: d */
    public void mo20361d(List mediaInputTypes) {
        Intrinsics.checkNotNullParameter(mediaInputTypes, "mediaInputTypes");
        this.f17422h.m1256a(mediaInputTypes);
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4892e
    /* renamed from: e */
    public boolean mo20362e(Context context, GalleryInput galleryInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(galleryInput, "galleryInput");
        return this.f17416b.m72374i(context, galleryInput);
    }
}
