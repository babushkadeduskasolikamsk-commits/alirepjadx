package androidx.datastore.preferences;

import android.content.Context;
import androidx.datastore.core.InterfaceC1756e;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import p206f3.C14408b;

/* loaded from: classes.dex */
public abstract class PreferenceDataStoreDelegateKt {
    /* renamed from: a */
    public static final ReadOnlyProperty m8047a(String name, C14408b c14408b, Function1 produceMigrations, InterfaceC18448n0 scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new PreferenceDataStoreSingletonDelegate(name, c14408b, produceMigrations, scope);
    }

    /* renamed from: b */
    public static /* synthetic */ ReadOnlyProperty m8048b(String str, C14408b c14408b, Function1 function1, InterfaceC18448n0 interfaceC18448n0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c14408b = null;
        }
        if ((i11 & 4) != 0) {
            function1 = new Function1<Context, List<? extends InterfaceC1756e>>() { // from class: androidx.datastore.preferences.PreferenceDataStoreDelegateKt$preferencesDataStore$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final List<InterfaceC1756e> invoke(@NotNull Context it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return CollectionsKt.emptyList();
                }
            };
        }
        if ((i11 & 8) != 0) {
            interfaceC18448n0 = AbstractC18452o0.m59180a(C18527z0.m59437b().plus(AbstractC18450n2.m59144b(null, 1, null)));
        }
        return m8047a(str, c14408b, function1, interfaceC18448n0);
    }
}
