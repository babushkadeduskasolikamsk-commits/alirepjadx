package ba0;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p724wx.AbstractC22842c;
import p724wx.C22840a;
import p761xx.C23049b;

/* renamed from: ba0.a */
/* loaded from: classes3.dex */
public final class C3340a extends AbstractC22842c {

    /* renamed from: d */
    public static final C3340a f11859d;

    /* renamed from: e */
    public static final /* synthetic */ KProperty[] f11860e;

    /* renamed from: f */
    public static final ReadOnlyProperty f11861f;

    static {
        KProperty<?>[] kPropertyArr = {Reflection.property1(new PropertyReference1Impl(C3340a.class, "toast", "getToast()Lcom/fusion/identifiers/functions/base/FunctionId;", 0))};
        f11860e = kPropertyArr;
        C3340a c3340a = new C3340a();
        f11859d = c3340a;
        f11861f = (ReadOnlyProperty) c3340a.m72471b(0).provideDelegate(c3340a, kPropertyArr[0]);
    }

    public C3340a() {
        super(C23049b.f68420a.m73017d(), null);
    }

    /* renamed from: d */
    public final C22840a m15101d() {
        return (C22840a) f11861f.getValue(this, f11860e[0]);
    }
}
