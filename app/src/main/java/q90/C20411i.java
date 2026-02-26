package q90;

import com.p125uc.webview.export.media.MessageID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21312c;
import p592rx.C21313d;
import p592rx.C21316g;
import p592rx.C21317h;

/* renamed from: q90.i */
/* loaded from: classes3.dex */
public final class C20411i extends AbstractC21312c {

    /* renamed from: f */
    public final C21313d f60108f;

    /* renamed from: g */
    public final ReadOnlyProperty f60109g;

    /* renamed from: h */
    public final ReadOnlyProperty f60110h;

    /* renamed from: i */
    public final ReadOnlyProperty f60111i;

    /* renamed from: j */
    public final ReadOnlyProperty f60112j;

    /* renamed from: k */
    public final ReadOnlyProperty f60113k;

    /* renamed from: l */
    public final ReadOnlyProperty f60114l;

    /* renamed from: m */
    public final ReadOnlyProperty f60115m;

    /* renamed from: n */
    public final ReadOnlyProperty f60116n;

    /* renamed from: o */
    public final ReadOnlyProperty f60117o;

    /* renamed from: p */
    public final ReadOnlyProperty f60118p;

    /* renamed from: q */
    public final ReadOnlyProperty f60119q;

    /* renamed from: r */
    public final ReadOnlyProperty f60120r;

    /* renamed from: t */
    public static final /* synthetic */ KProperty[] f60107t = {Reflection.property1(new PropertyReference1Impl(C20411i.class, "videoUrl", "getVideoUrl()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20411i.class, "thumbnailUrl", "getThumbnailUrl()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20411i.class, "productId", "getProductId()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20411i.class, "mediaId", "getMediaId()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20411i.class, "isFullScreenProhibited", "isFullScreenProhibited()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20411i.class, "onFullScreenButtonTap", "getOnFullScreenButtonTap()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20411i.class, "isMuted", "isMuted()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20411i.class, "currentPlaybackTime", "getCurrentPlaybackTime()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20411i.class, "onMuteButtonTap", "getOnMuteButtonTap()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20411i.class, MessageID.onPause, "getOnPause()Lcom/fusion/identifiers/atoms/base/AttributeId;", 0)), Reflection.property1(new PropertyReference1Impl(C20411i.class, "play", "getPlay()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C20411i.class, "pause", "getPause()Lcom/fusion/identifiers/atoms/base/StateFunctionId;", 0))};

    /* renamed from: s */
    public static final a f60106s = new a(null);

    /* renamed from: q90.i$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C20411i(C21313d typeId) {
        Intrinsics.checkNotNullParameter(typeId, "typeId");
        this.f60108f = typeId;
        PropertyDelegateProvider propertyDelegateProviderM68516d = m68516d(0);
        KProperty<?>[] kPropertyArr = f60107t;
        this.f60109g = (ReadOnlyProperty) propertyDelegateProviderM68516d.provideDelegate(this, kPropertyArr[0]);
        this.f60110h = (ReadOnlyProperty) m68516d(1).provideDelegate(this, kPropertyArr[1]);
        this.f60111i = (ReadOnlyProperty) m68516d(2).provideDelegate(this, kPropertyArr[2]);
        this.f60112j = (ReadOnlyProperty) m68516d(3).provideDelegate(this, kPropertyArr[3]);
        this.f60113k = (ReadOnlyProperty) m68516d(4).provideDelegate(this, kPropertyArr[4]);
        this.f60114l = (ReadOnlyProperty) m68516d(5).provideDelegate(this, kPropertyArr[5]);
        this.f60115m = (ReadOnlyProperty) m68516d(6).provideDelegate(this, kPropertyArr[6]);
        this.f60116n = (ReadOnlyProperty) m68516d(7).provideDelegate(this, kPropertyArr[7]);
        this.f60117o = (ReadOnlyProperty) m68516d(8).provideDelegate(this, kPropertyArr[8]);
        this.f60118p = (ReadOnlyProperty) m68516d(9).provideDelegate(this, kPropertyArr[9]);
        this.f60119q = (ReadOnlyProperty) m68518h(0L).provideDelegate(this, kPropertyArr[10]);
        this.f60120r = (ReadOnlyProperty) m68518h(1L).provideDelegate(this, kPropertyArr[11]);
    }

    @Override // p592rx.AbstractC21312c
    /* renamed from: g */
    public C21313d mo493g() {
        return this.f60108f;
    }

    /* renamed from: j */
    public final C21316g m65330j() {
        return (C21316g) this.f60116n.getValue(this, f60107t[7]);
    }

    /* renamed from: k */
    public final C21316g m65331k() {
        return (C21316g) this.f60112j.getValue(this, f60107t[3]);
    }

    /* renamed from: l */
    public final C21316g m65332l() {
        return (C21316g) this.f60114l.getValue(this, f60107t[5]);
    }

    /* renamed from: m */
    public final C21316g m65333m() {
        return (C21316g) this.f60117o.getValue(this, f60107t[8]);
    }

    /* renamed from: n */
    public final C21316g m65334n() {
        return (C21316g) this.f60118p.getValue(this, f60107t[9]);
    }

    /* renamed from: o */
    public final C21317h m65335o() {
        return (C21317h) this.f60120r.getValue(this, f60107t[11]);
    }

    /* renamed from: p */
    public final C21317h m65336p() {
        return (C21317h) this.f60119q.getValue(this, f60107t[10]);
    }

    /* renamed from: q */
    public final C21316g m65337q() {
        return (C21316g) this.f60111i.getValue(this, f60107t[2]);
    }

    /* renamed from: r */
    public final C21316g m65338r() {
        return (C21316g) this.f60110h.getValue(this, f60107t[1]);
    }

    /* renamed from: s */
    public final C21316g m65339s() {
        return (C21316g) this.f60109g.getValue(this, f60107t[0]);
    }

    /* renamed from: t */
    public final C21316g m65340t() {
        return (C21316g) this.f60113k.getValue(this, f60107t[4]);
    }

    /* renamed from: u */
    public final C21316g m65341u() {
        return (C21316g) this.f60115m.getValue(this, f60107t[6]);
    }
}
