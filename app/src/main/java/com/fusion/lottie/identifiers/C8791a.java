package com.fusion.lottie.identifiers;

import com.p125uc.webview.export.extension.UCCore;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p724wx.AbstractC22842c;
import p724wx.C22840a;
import p761xx.C23049b;

/* renamed from: com.fusion.lottie.identifiers.a */
/* loaded from: classes.dex */
public final class C8791a extends AbstractC22842c {

    /* renamed from: d */
    public static final C8791a f27212d;

    /* renamed from: e */
    public static final /* synthetic */ KProperty[] f27213e;

    /* renamed from: f */
    public static final ReadOnlyProperty f27214f;

    /* renamed from: g */
    public static final ReadOnlyProperty f27215g;

    /* renamed from: h */
    public static final ReadOnlyProperty f27216h;

    static {
        KProperty<?>[] kPropertyArr = {Reflection.property1(new PropertyReference1Impl(C8791a.class, UCCore.EVENT_PROGRESS, "getProgress()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C8791a.class, "frame", "getFrame()Lcom/fusion/identifiers/functions/base/FunctionId;", 0)), Reflection.property1(new PropertyReference1Impl(C8791a.class, "marker", "getMarker()Lcom/fusion/identifiers/functions/base/FunctionId;", 0))};
        f27213e = kPropertyArr;
        C8791a c8791a = new C8791a();
        f27212d = c8791a;
        f27214f = (ReadOnlyProperty) c8791a.m72471b(0).provideDelegate(c8791a, kPropertyArr[0]);
        f27215g = (ReadOnlyProperty) c8791a.m72471b(1).provideDelegate(c8791a, kPropertyArr[1]);
        f27216h = (ReadOnlyProperty) c8791a.m72471b(2).provideDelegate(c8791a, kPropertyArr[2]);
    }

    public C8791a() {
        super(C23049b.f68420a.m73018e(), null);
    }

    /* renamed from: d */
    public final C22840a m33011d() {
        return (C22840a) f27215g.getValue(this, f27213e[1]);
    }

    /* renamed from: e */
    public final C22840a m33012e() {
        return (C22840a) f27216h.getValue(this, f27213e[2]);
    }

    /* renamed from: f */
    public final C22840a m33013f() {
        return (C22840a) f27214f.getValue(this, f27213e[0]);
    }
}
