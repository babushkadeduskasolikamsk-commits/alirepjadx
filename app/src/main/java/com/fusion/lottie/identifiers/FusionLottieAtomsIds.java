package com.fusion.lottie.identifiers;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import p281hy.C15222a;
import p592rx.AbstractC21315f;
import p761xx.C23049b;

/* loaded from: classes.dex */
public final class FusionLottieAtomsIds extends AbstractC21315f {

    /* renamed from: d */
    public static final FusionLottieAtomsIds f27209d;

    /* renamed from: e */
    public static final /* synthetic */ KProperty[] f27210e;

    /* renamed from: f */
    public static final ReadOnlyProperty f27211f;

    static {
        KProperty<?>[] kPropertyArr = {Reflection.property1(new PropertyReference1Impl(FusionLottieAtomsIds.class, "lottieAnimation", "getLottieAnimation()Lcom/fusion/lottie/identifiers/atoms/LottieAnimationStructure;", 0))};
        f27210e = kPropertyArr;
        FusionLottieAtomsIds fusionLottieAtomsIds = new FusionLottieAtomsIds();
        f27209d = fusionLottieAtomsIds;
        f27211f = (ReadOnlyProperty) fusionLottieAtomsIds.m68539b(0, FusionLottieAtomsIds$lottieAnimation$2.INSTANCE).provideDelegate(fusionLottieAtomsIds, kPropertyArr[0]);
    }

    public FusionLottieAtomsIds() {
        super(C23049b.f68420a.m73018e(), null);
    }

    /* renamed from: d */
    public final C15222a m33010d() {
        return (C15222a) f27211f.getValue(this, f27210e[0]);
    }
}
