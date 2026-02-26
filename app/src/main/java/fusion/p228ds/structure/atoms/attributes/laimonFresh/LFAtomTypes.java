package fusion.p228ds.structure.atoms.attributes.laimonFresh;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21315f;
import p761xx.C23049b;

/* loaded from: classes3.dex */
public final class LFAtomTypes extends AbstractC21315f {

    /* renamed from: d */
    public static final LFAtomTypes f43413d;

    /* renamed from: e */
    public static final /* synthetic */ KProperty[] f43414e;

    /* renamed from: f */
    public static final ReadOnlyProperty f43415f;

    /* renamed from: g */
    public static final ReadOnlyProperty f43416g;

    /* renamed from: h */
    public static final ReadOnlyProperty f43417h;

    /* renamed from: i */
    public static final ReadOnlyProperty f43418i;

    /* renamed from: j */
    public static final ReadOnlyProperty f43419j;

    static {
        KProperty<?>[] kPropertyArr = {Reflection.property1(new PropertyReference1Impl(LFAtomTypes.class, "laimonFreshButton", "getLaimonFreshButton()Lfusion/ds/structure/atoms/attributes/laimonFresh/LFButtonStructure;", 0)), Reflection.property1(new PropertyReference1Impl(LFAtomTypes.class, "laimonFreshRadioButton", "getLaimonFreshRadioButton()Lfusion/ds/structure/atoms/attributes/laimonFresh/LFRadioButtonStructure;", 0)), Reflection.property1(new PropertyReference1Impl(LFAtomTypes.class, "laimonFreshCheckbox", "getLaimonFreshCheckbox()Lfusion/ds/structure/atoms/attributes/laimonFresh/LFCheckboxStructure;", 0)), Reflection.property1(new PropertyReference1Impl(LFAtomTypes.class, "laimonFreshInputLabel", "getLaimonFreshInputLabel()Lfusion/ds/structure/atoms/attributes/laimonFresh/LFInputLabelStructure;", 0)), Reflection.property1(new PropertyReference1Impl(LFAtomTypes.class, "laimonFreshLoader", "getLaimonFreshLoader()Lfusion/ds/structure/atoms/attributes/laimonFresh/LFLoaderStructure;", 0))};
        f43414e = kPropertyArr;
        LFAtomTypes lFAtomTypes = new LFAtomTypes();
        f43413d = lFAtomTypes;
        f43415f = (ReadOnlyProperty) lFAtomTypes.m68539b(20, LFAtomTypes$laimonFreshButton$2.INSTANCE).provideDelegate(lFAtomTypes, kPropertyArr[0]);
        f43416g = (ReadOnlyProperty) lFAtomTypes.m68539b(21, LFAtomTypes$laimonFreshRadioButton$2.INSTANCE).provideDelegate(lFAtomTypes, kPropertyArr[1]);
        f43417h = (ReadOnlyProperty) lFAtomTypes.m68539b(22, LFAtomTypes$laimonFreshCheckbox$2.INSTANCE).provideDelegate(lFAtomTypes, kPropertyArr[2]);
        f43418i = (ReadOnlyProperty) lFAtomTypes.m68539b(23, LFAtomTypes$laimonFreshInputLabel$2.INSTANCE).provideDelegate(lFAtomTypes, kPropertyArr[3]);
        f43419j = (ReadOnlyProperty) lFAtomTypes.m68539b(24, LFAtomTypes$laimonFreshLoader$2.INSTANCE).provideDelegate(lFAtomTypes, kPropertyArr[4]);
    }

    public LFAtomTypes() {
        super(C23049b.f68420a.m73017d(), null);
    }

    /* renamed from: d */
    public final C14636a m51550d() {
        return (C14636a) f43415f.getValue(this, f43414e[0]);
    }

    /* renamed from: e */
    public final C14637b m51551e() {
        return (C14637b) f43417h.getValue(this, f43414e[2]);
    }

    /* renamed from: f */
    public final C14638c m51552f() {
        return (C14638c) f43418i.getValue(this, f43414e[3]);
    }

    /* renamed from: g */
    public final C14639d m51553g() {
        return (C14639d) f43419j.getValue(this, f43414e[4]);
    }

    /* renamed from: h */
    public final C14640e m51554h() {
        return (C14640e) f43416g.getValue(this, f43414e[1]);
    }
}
