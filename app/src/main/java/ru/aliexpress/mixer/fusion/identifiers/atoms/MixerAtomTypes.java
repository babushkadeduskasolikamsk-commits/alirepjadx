package ru.aliexpress.mixer.fusion.identifiers.atoms;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p592rx.AbstractC21315f;
import p761xx.C23049b;

/* loaded from: classes3.dex */
public final class MixerAtomTypes extends AbstractC21315f {

    /* renamed from: d */
    public static final MixerAtomTypes f62220d;

    /* renamed from: e */
    public static final /* synthetic */ KProperty[] f62221e;

    /* renamed from: f */
    public static final ReadOnlyProperty f62222f;

    /* renamed from: g */
    public static final ReadOnlyProperty f62223g;

    /* renamed from: h */
    public static final ReadOnlyProperty f62224h;

    static {
        KProperty<?>[] kPropertyArr = {Reflection.property1(new PropertyReference1Impl(MixerAtomTypes.class, "mixerWidget", "getMixerWidget()Lru/aliexpress/mixer/fusion/identifiers/atoms/MixerWidgetStructure;", 0)), Reflection.property1(new PropertyReference1Impl(MixerAtomTypes.class, "mixerInlineLazyListPart", "getMixerInlineLazyListPart()Lru/aliexpress/mixer/fusion/identifiers/atoms/MixerInlineLazyListPartStructure;", 0)), Reflection.property1(new PropertyReference1Impl(MixerAtomTypes.class, "events", "getEvents()Lru/aliexpress/mixer/fusion/identifiers/atoms/LifecycleStructure;", 0))};
        f62221e = kPropertyArr;
        MixerAtomTypes mixerAtomTypes = new MixerAtomTypes();
        f62220d = mixerAtomTypes;
        f62222f = (ReadOnlyProperty) mixerAtomTypes.m68539b(0, MixerAtomTypes$mixerWidget$2.INSTANCE).provideDelegate(mixerAtomTypes, kPropertyArr[0]);
        f62223g = (ReadOnlyProperty) mixerAtomTypes.m68539b(1, MixerAtomTypes$mixerInlineLazyListPart$2.INSTANCE).provideDelegate(mixerAtomTypes, kPropertyArr[1]);
        f62224h = (ReadOnlyProperty) mixerAtomTypes.m68539b(2, MixerAtomTypes$events$2.INSTANCE).provideDelegate(mixerAtomTypes, kPropertyArr[2]);
    }

    public MixerAtomTypes() {
        super(C23049b.f68420a.m73019f(), null);
    }

    /* renamed from: d */
    public final C20968a m67187d() {
        return (C20968a) f62224h.getValue(this, f62221e[2]);
    }

    /* renamed from: e */
    public final C20969b m67188e() {
        return (C20969b) f62223g.getValue(this, f62221e[1]);
    }

    /* renamed from: f */
    public final C20970c m67189f() {
        return (C20970c) f62222f.getValue(this, f62221e[0]);
    }
}
