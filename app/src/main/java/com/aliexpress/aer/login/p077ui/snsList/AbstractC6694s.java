package com.aliexpress.aer.login.p077ui.snsList;

import androidx.view.ViewModelLazy;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: com.aliexpress.aer.login.ui.snsList.s */
/* loaded from: classes4.dex */
public abstract class AbstractC6694s {
    /* renamed from: a */
    public static final Lazy m25783a(KClass viewModelClass, Function0 storeProducer, Function0 factoryProducer) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
        return new ViewModelLazy(viewModelClass, storeProducer, factoryProducer, null, 8, null);
    }
}
