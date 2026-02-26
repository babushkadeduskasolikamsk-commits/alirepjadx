package androidx.datastore.preferences;

import android.content.Context;
import androidx.datastore.core.InterfaceC1757f;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import p206f3.C14408b;

/* loaded from: classes.dex */
public final class PreferenceDataStoreSingletonDelegate implements ReadOnlyProperty {

    /* renamed from: a */
    public final String f6613a;

    /* renamed from: b */
    public final C14408b f6614b;

    /* renamed from: c */
    public final Function1 f6615c;

    /* renamed from: d */
    public final InterfaceC18448n0 f6616d;

    /* renamed from: e */
    public final Object f6617e;

    /* renamed from: f */
    public volatile InterfaceC1757f f6618f;

    public PreferenceDataStoreSingletonDelegate(String name, C14408b c14408b, Function1 produceMigrations, InterfaceC18448n0 scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f6613a = name;
        this.f6614b = c14408b;
        this.f6615c = produceMigrations;
        this.f6616d = scope;
        this.f6617e = new Object();
    }

    @Override // kotlin.properties.ReadOnlyProperty
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1757f getValue(Context thisRef, KProperty property) {
        InterfaceC1757f interfaceC1757f;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        InterfaceC1757f interfaceC1757f2 = this.f6618f;
        if (interfaceC1757f2 != null) {
            return interfaceC1757f2;
        }
        synchronized (this.f6617e) {
            try {
                if (this.f6618f == null) {
                    final Context applicationContext = thisRef.getApplicationContext();
                    PreferenceDataStoreFactory preferenceDataStoreFactory = PreferenceDataStoreFactory.f6624a;
                    C14408b c14408b = this.f6614b;
                    Function1 function1 = this.f6615c;
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                    this.f6618f = preferenceDataStoreFactory.m8101b(c14408b, (List) function1.invoke(applicationContext), this.f6616d, new Function0<File>() { // from class: androidx.datastore.preferences.PreferenceDataStoreSingletonDelegate$getValue$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final File invoke() {
                            Context applicationContext2 = applicationContext;
                            Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
                            return AbstractC1788a.m8088a(applicationContext2, this.f6613a);
                        }
                    });
                }
                interfaceC1757f = this.f6618f;
                Intrinsics.checkNotNull(interfaceC1757f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC1757f;
    }
}
