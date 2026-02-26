package com.google.firebase.sessions;

import android.content.Context;
import androidx.datastore.core.InterfaceC1756e;
import androidx.datastore.core.InterfaceC1757f;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p206f3.C14408b;

@Metadata(m57992k = 3, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class FirebaseSessionsRegistrar$Companion$1 extends FunctionReferenceImpl implements Function4<String, C14408b, Function1<? super Context, ? extends List<? extends InterfaceC1756e>>, InterfaceC18448n0, ReadOnlyProperty<? super Context, ? extends InterfaceC1757f>> {
    public static final FirebaseSessionsRegistrar$Companion$1 INSTANCE = new FirebaseSessionsRegistrar$Companion$1();

    public FirebaseSessionsRegistrar$Companion$1() {
        super(4, PreferenceDataStoreDelegateKt.class, "preferencesDataStore", "preferencesDataStore(Ljava/lang/String;Landroidx/datastore/core/handlers/ReplaceFileCorruptionHandler;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/CoroutineScope;)Lkotlin/properties/ReadOnlyProperty;", 1);
    }

    @Override // kotlin.jvm.functions.Function4
    @NotNull
    public final ReadOnlyProperty<Context, InterfaceC1757f> invoke(@NotNull String p02, @Nullable C14408b c14408b, @NotNull Function1<? super Context, ? extends List<? extends InterfaceC1756e>> p22, @NotNull InterfaceC18448n0 p32) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        Intrinsics.checkNotNullParameter(p22, "p2");
        Intrinsics.checkNotNullParameter(p32, "p3");
        return PreferenceDataStoreDelegateKt.m8047a(p02, c14408b, p22, p32);
    }
}
