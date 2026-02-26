package com.google.firebase.sessions;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.InterfaceC1757f;
import androidx.datastore.preferences.AbstractC1788a;
import androidx.datastore.preferences.core.AbstractC1794c;
import androidx.datastore.preferences.core.AbstractC1795d;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import com.google.firebase.C12096f;
import com.google.firebase.sessions.settings.SessionsSettings;
import java.io.File;
import k40.InterfaceC17676b;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import l40.InterfaceC18858g;
import org.jetbrains.annotations.NotNull;
import p206f3.C14408b;

/* loaded from: classes5.dex */
public interface FirebaseSessionsComponent {

    public interface MainModule {

        /* renamed from: a */
        public static final Companion f36881a = Companion.f36882a;

        public static final class Companion {

            /* renamed from: a */
            public static final /* synthetic */ Companion f36882a = new Companion();

            /* renamed from: a */
            public final C12290b m44338a(C12096f firebaseApp) {
                Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
                return C12287a0.f36926a.m44405b(firebaseApp);
            }

            /* renamed from: b */
            public final InterfaceC1757f m44339b(final Context appContext) {
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                return PreferenceDataStoreFactory.m8099c(PreferenceDataStoreFactory.f6624a, new C14408b(new Function1<CorruptionException, AbstractC1794c>() { // from class: com.google.firebase.sessions.FirebaseSessionsComponent$MainModule$Companion$sessionConfigsDataStore$1
                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final AbstractC1794c invoke(@NotNull CorruptionException ex2) throws Throwable {
                        Intrinsics.checkNotNullParameter(ex2, "ex");
                        C12336u.f37093a.m44553e();
                        return AbstractC1795d.m8110a();
                    }
                }), null, null, new Function0<File>() { // from class: com.google.firebase.sessions.FirebaseSessionsComponent$MainModule$Companion$sessionConfigsDataStore$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final File invoke() {
                        return AbstractC1788a.m8088a(appContext, C12337v.f37094a.m44555b());
                    }
                }, 6, null);
            }

            /* renamed from: c */
            public final InterfaceC1757f m44340c(final Context appContext) {
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                return PreferenceDataStoreFactory.m8099c(PreferenceDataStoreFactory.f6624a, new C14408b(new Function1<CorruptionException, AbstractC1794c>() { // from class: com.google.firebase.sessions.FirebaseSessionsComponent$MainModule$Companion$sessionDetailsDataStore$1
                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final AbstractC1794c invoke(@NotNull CorruptionException ex2) throws Throwable {
                        Intrinsics.checkNotNullParameter(ex2, "ex");
                        C12336u.f37093a.m44553e();
                        return AbstractC1795d.m8110a();
                    }
                }), null, null, new Function0<File>() { // from class: com.google.firebase.sessions.FirebaseSessionsComponent$MainModule$Companion$sessionDetailsDataStore$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final File invoke() {
                        return AbstractC1788a.m8088a(appContext, C12337v.f37094a.m44554a());
                    }
                }, 6, null);
            }

            /* renamed from: d */
            public final InterfaceC12309k0 m44341d() {
                return C12311l0.f37040a;
            }

            /* renamed from: e */
            public final InterfaceC12313m0 m44342e() {
                return C12315n0.f37043a;
            }
        }
    }

    /* renamed from: com.google.firebase.sessions.FirebaseSessionsComponent$a */
    public interface InterfaceC12273a {
        /* renamed from: a */
        InterfaceC12273a mo44343a(InterfaceC17676b interfaceC17676b);

        /* renamed from: b */
        InterfaceC12273a mo44344b(InterfaceC18858g interfaceC18858g);

        FirebaseSessionsComponent build();

        /* renamed from: c */
        InterfaceC12273a mo44345c(CoroutineContext coroutineContext);

        /* renamed from: d */
        InterfaceC12273a mo44346d(C12096f c12096f);

        /* renamed from: e */
        InterfaceC12273a mo44347e(CoroutineContext coroutineContext);

        /* renamed from: f */
        InterfaceC12273a mo44348f(Context context);
    }

    /* renamed from: a */
    C12295d0 mo44333a();

    /* renamed from: b */
    SessionsSettings mo44334b();

    /* renamed from: c */
    InterfaceC12291b0 mo44335c();

    /* renamed from: d */
    FirebaseSessions mo44336d();

    /* renamed from: e */
    InterfaceC12338w mo44337e();
}
