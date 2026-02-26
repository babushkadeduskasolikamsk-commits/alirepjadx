package fusion.p228ds.structure.atoms;

import aa0.C0157a;
import aa0.C0158b;
import aa0.C0159c;
import aa0.C0160d;
import aa0.C0161e;
import aa0.C0162f;
import aa0.C0163g;
import aa0.C0164h;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21315f;
import p761xx.C23049b;

/* loaded from: classes3.dex */
public final class DSAtomTypes extends AbstractC21315f {

    /* renamed from: d */
    public static final DSAtomTypes f43403d;

    /* renamed from: e */
    public static final /* synthetic */ KProperty[] f43404e;

    /* renamed from: f */
    public static final ReadOnlyProperty f43405f;

    /* renamed from: g */
    public static final ReadOnlyProperty f43406g;

    /* renamed from: h */
    public static final ReadOnlyProperty f43407h;

    /* renamed from: i */
    public static final ReadOnlyProperty f43408i;

    /* renamed from: j */
    public static final ReadOnlyProperty f43409j;

    /* renamed from: k */
    public static final ReadOnlyProperty f43410k;

    /* renamed from: l */
    public static final ReadOnlyProperty f43411l;

    /* renamed from: m */
    public static final ReadOnlyProperty f43412m;

    static {
        KProperty<?>[] kPropertyArr = {Reflection.property1(new PropertyReference1Impl(DSAtomTypes.class, "oldButton", "getOldButton()Lfusion/ds/structure/atoms/attributes/old/OldButtonStructure;", 0)), Reflection.property1(new PropertyReference1Impl(DSAtomTypes.class, "checkbox", "getCheckbox()Lfusion/ds/structure/atoms/attributes/old/CheckboxStructure;", 0)), Reflection.property1(new PropertyReference1Impl(DSAtomTypes.class, "pagingRow", "getPagingRow()Lfusion/ds/structure/atoms/attributes/old/PagingRowStructure;", 0)), Reflection.property1(new PropertyReference1Impl(DSAtomTypes.class, UCCore.LEGACY_EVENT_SWITCH, "getSwitch()Lfusion/ds/structure/atoms/attributes/old/SwitchStructure;", 0)), Reflection.property1(new PropertyReference1Impl(DSAtomTypes.class, "loader", "getLoader()Lfusion/ds/structure/atoms/attributes/old/LoaderStructure;", 0)), Reflection.property1(new PropertyReference1Impl(DSAtomTypes.class, "radioButton", "getRadioButton()Lfusion/ds/structure/atoms/attributes/old/RadioButtonStructure;", 0)), Reflection.property1(new PropertyReference1Impl(DSAtomTypes.class, "tabRow", "getTabRow()Lfusion/ds/structure/atoms/attributes/old/TabRowStructure;", 0)), Reflection.property1(new PropertyReference1Impl(DSAtomTypes.class, "shimmer", "getShimmer()Lfusion/ds/structure/atoms/attributes/old/ShimmerStructure;", 0))};
        f43404e = kPropertyArr;
        DSAtomTypes dSAtomTypes = new DSAtomTypes();
        f43403d = dSAtomTypes;
        f43405f = (ReadOnlyProperty) dSAtomTypes.m68539b(0, DSAtomTypes$oldButton$2.INSTANCE).provideDelegate(dSAtomTypes, kPropertyArr[0]);
        f43406g = (ReadOnlyProperty) dSAtomTypes.m68539b(1, DSAtomTypes$checkbox$2.INSTANCE).provideDelegate(dSAtomTypes, kPropertyArr[1]);
        f43407h = (ReadOnlyProperty) dSAtomTypes.m68539b(2, DSAtomTypes$pagingRow$2.INSTANCE).provideDelegate(dSAtomTypes, kPropertyArr[2]);
        f43408i = (ReadOnlyProperty) dSAtomTypes.m68539b(5, DSAtomTypes$switch$2.INSTANCE).provideDelegate(dSAtomTypes, kPropertyArr[3]);
        f43409j = (ReadOnlyProperty) dSAtomTypes.m68539b(6, DSAtomTypes$loader$2.INSTANCE).provideDelegate(dSAtomTypes, kPropertyArr[4]);
        f43410k = (ReadOnlyProperty) dSAtomTypes.m68539b(7, DSAtomTypes$radioButton$2.INSTANCE).provideDelegate(dSAtomTypes, kPropertyArr[5]);
        f43411l = (ReadOnlyProperty) dSAtomTypes.m68539b(8, DSAtomTypes$tabRow$2.INSTANCE).provideDelegate(dSAtomTypes, kPropertyArr[6]);
        f43412m = (ReadOnlyProperty) dSAtomTypes.m68539b(9, DSAtomTypes$shimmer$2.INSTANCE).provideDelegate(dSAtomTypes, kPropertyArr[7]);
    }

    public DSAtomTypes() {
        super(C23049b.f68420a.m73017d(), null);
    }

    /* renamed from: d */
    public final C0157a m51542d() {
        return (C0157a) f43406g.getValue(this, f43404e[1]);
    }

    /* renamed from: e */
    public final C0158b m51543e() {
        return (C0158b) f43409j.getValue(this, f43404e[4]);
    }

    /* renamed from: f */
    public final C0159c m51544f() {
        return (C0159c) f43405f.getValue(this, f43404e[0]);
    }

    /* renamed from: g */
    public final C0160d m51545g() {
        return (C0160d) f43407h.getValue(this, f43404e[2]);
    }

    /* renamed from: h */
    public final C0161e m51546h() {
        return (C0161e) f43410k.getValue(this, f43404e[5]);
    }

    /* renamed from: i */
    public final C0162f m51547i() {
        return (C0162f) f43412m.getValue(this, f43404e[7]);
    }

    /* renamed from: j */
    public final C0163g m51548j() {
        return (C0163g) f43408i.getValue(this, f43404e[3]);
    }

    /* renamed from: k */
    public final C0164h m51549k() {
        return (C0164h) f43411l.getValue(this, f43404e[6]);
    }
}
