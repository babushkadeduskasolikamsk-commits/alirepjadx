package androidx.datastore.preferences.core;

import androidx.datastore.core.C1758g;
import androidx.datastore.core.InterfaceC1757f;
import androidx.datastore.core.InterfaceC1781w;
import androidx.datastore.core.okio.OkioStorage;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.FilesKt;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import okio.AbstractC19801k;
import okio.C19778c0;
import org.jetbrains.annotations.NotNull;
import p206f3.C14408b;

/* loaded from: classes.dex */
public final class PreferenceDataStoreFactory {

    /* renamed from: a */
    public static final PreferenceDataStoreFactory f6624a = new PreferenceDataStoreFactory();

    /* renamed from: c */
    public static /* synthetic */ InterfaceC1757f m8099c(PreferenceDataStoreFactory preferenceDataStoreFactory, C14408b c14408b, List list, InterfaceC18448n0 interfaceC18448n0, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c14408b = null;
        }
        if ((i11 & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i11 & 4) != 0) {
            interfaceC18448n0 = AbstractC18452o0.m59180a(C18527z0.m59437b().plus(AbstractC18450n2.m59144b(null, 1, null)));
        }
        return preferenceDataStoreFactory.m8101b(c14408b, list, interfaceC18448n0, function0);
    }

    /* renamed from: a */
    public final InterfaceC1757f m8100a(InterfaceC1781w storage, C14408b c14408b, List migrations, InterfaceC18448n0 scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new PreferenceDataStore(C1758g.f6570a.m7999a(storage, c14408b, migrations, scope));
    }

    /* renamed from: b */
    public final InterfaceC1757f m8101b(C14408b c14408b, List migrations, InterfaceC18448n0 scope, final Function0 produceFile) {
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        return new PreferenceDataStore(m8100a(new OkioStorage(AbstractC19801k.f58517b, C1797f.f6627a, null, new Function0<C19778c0>() { // from class: androidx.datastore.preferences.core.PreferenceDataStoreFactory$create$delegate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C19778c0 invoke() {
                File fileInvoke = produceFile.invoke();
                if (Intrinsics.areEqual(FilesKt.getExtension(fileInvoke), "preferences_pb")) {
                    C19778c0.a aVar = C19778c0.f58428b;
                    File absoluteFile = fileInvoke.getAbsoluteFile();
                    Intrinsics.checkNotNullExpressionValue(absoluteFile, "file.absoluteFile");
                    return C19778c0.a.m63769d(aVar, absoluteFile, false, 1, null);
                }
                throw new IllegalStateException(("File extension for file: " + fileInvoke + " does not match required extension for Preferences file: preferences_pb").toString());
            }
        }, 4, null), c14408b, migrations, scope));
    }
}
