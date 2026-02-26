package com.google.firebase.sessions;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.C12096f;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import com.google.firebase.components.Qualified;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import e50.AbstractC14162h;
import java.util.List;
import k40.InterfaceC17676b;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import l40.InterfaceC18858g;
import org.jetbrains.annotations.NotNull;
import p797yy.InterfaceC23277i;

@Keep
@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, m57991d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lcom/google/firebase/components/c;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", "a", "com.google.firebase-firebase-sessions"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @NotNull
    private static final C12274a Companion = new C12274a(null);

    @Deprecated
    @NotNull
    public static final String LIBRARY_NAME = "fire-sessions";

    @Deprecated
    @NotNull
    public static final String TAG = "FirebaseSessions";

    @NotNull
    private static final Qualified appContext;

    @NotNull
    private static final Qualified backgroundDispatcher;

    @NotNull
    private static final Qualified blockingDispatcher;

    @NotNull
    private static final Qualified firebaseApp;

    @NotNull
    private static final Qualified firebaseInstallationsApi;

    @NotNull
    private static final Qualified firebaseSessionsComponent;

    @NotNull
    private static final Qualified transportFactory;

    /* renamed from: com.google.firebase.sessions.FirebaseSessionsRegistrar$a */
    public static final class C12274a {
        public /* synthetic */ C12274a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C12274a() {
        }
    }

    static {
        Qualified qualifiedM42954b = Qualified.m42954b(Context.class);
        Intrinsics.checkNotNullExpressionValue(qualifiedM42954b, "unqualified(Context::class.java)");
        appContext = qualifiedM42954b;
        Qualified qualifiedM42954b2 = Qualified.m42954b(C12096f.class);
        Intrinsics.checkNotNullExpressionValue(qualifiedM42954b2, "unqualified(FirebaseApp::class.java)");
        firebaseApp = qualifiedM42954b2;
        Qualified qualifiedM42954b3 = Qualified.m42954b(InterfaceC18858g.class);
        Intrinsics.checkNotNullExpressionValue(qualifiedM42954b3, "unqualified(FirebaseInstallationsApi::class.java)");
        firebaseInstallationsApi = qualifiedM42954b3;
        Qualified qualifiedM42953a = Qualified.m42953a(Background.class, AbstractC18385i0.class);
        Intrinsics.checkNotNullExpressionValue(qualifiedM42953a, "qualified(Background::cl…neDispatcher::class.java)");
        backgroundDispatcher = qualifiedM42953a;
        Qualified qualifiedM42953a2 = Qualified.m42953a(Blocking.class, AbstractC18385i0.class);
        Intrinsics.checkNotNullExpressionValue(qualifiedM42953a2, "qualified(Blocking::clas…neDispatcher::class.java)");
        blockingDispatcher = qualifiedM42953a2;
        Qualified qualifiedM42954b4 = Qualified.m42954b(InterfaceC23277i.class);
        Intrinsics.checkNotNullExpressionValue(qualifiedM42954b4, "unqualified(TransportFactory::class.java)");
        transportFactory = qualifiedM42954b4;
        Qualified qualifiedM42954b5 = Qualified.m42954b(FirebaseSessionsComponent.class);
        Intrinsics.checkNotNullExpressionValue(qualifiedM42954b5, "unqualified(FirebaseSessionsComponent::class.java)");
        firebaseSessionsComponent = qualifiedM42954b5;
        try {
            FirebaseSessionsRegistrar$Companion$1.INSTANCE.getClass();
        } catch (NoClassDefFoundError unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FirebaseSessions getComponents$lambda$0(InterfaceC11934e interfaceC11934e) {
        return ((FirebaseSessionsComponent) interfaceC11934e.mo42963e(firebaseSessionsComponent)).mo44336d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FirebaseSessionsComponent getComponents$lambda$1(InterfaceC11934e interfaceC11934e) {
        FirebaseSessionsComponent.InterfaceC12273a interfaceC12273aM44433a = AbstractC12294d.m44433a();
        Object objMo42963e = interfaceC11934e.mo42963e(appContext);
        Intrinsics.checkNotNullExpressionValue(objMo42963e, "container[appContext]");
        FirebaseSessionsComponent.InterfaceC12273a interfaceC12273aMo44348f = interfaceC12273aM44433a.mo44348f((Context) objMo42963e);
        Object objMo42963e2 = interfaceC11934e.mo42963e(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objMo42963e2, "container[backgroundDispatcher]");
        FirebaseSessionsComponent.InterfaceC12273a interfaceC12273aMo44345c = interfaceC12273aMo44348f.mo44345c((CoroutineContext) objMo42963e2);
        Object objMo42963e3 = interfaceC11934e.mo42963e(blockingDispatcher);
        Intrinsics.checkNotNullExpressionValue(objMo42963e3, "container[blockingDispatcher]");
        FirebaseSessionsComponent.InterfaceC12273a interfaceC12273aMo44347e = interfaceC12273aMo44345c.mo44347e((CoroutineContext) objMo42963e3);
        Object objMo42963e4 = interfaceC11934e.mo42963e(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objMo42963e4, "container[firebaseApp]");
        FirebaseSessionsComponent.InterfaceC12273a interfaceC12273aMo44346d = interfaceC12273aMo44347e.mo44346d((C12096f) objMo42963e4);
        Object objMo42963e5 = interfaceC11934e.mo42963e(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(objMo42963e5, "container[firebaseInstallationsApi]");
        FirebaseSessionsComponent.InterfaceC12273a interfaceC12273aMo44344b = interfaceC12273aMo44346d.mo44344b((InterfaceC18858g) objMo42963e5);
        InterfaceC17676b interfaceC17676bMo42960b = interfaceC11934e.mo42960b(transportFactory);
        Intrinsics.checkNotNullExpressionValue(interfaceC17676bMo42960b, "container.getProvider(transportFactory)");
        return interfaceC12273aMo44344b.mo44343a(interfaceC17676bMo42960b).build();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<C11932c> getComponents() {
        return CollectionsKt.listOf((Object[]) new C11932c[]{C11932c.m42972e(FirebaseSessions.class).m42993h(LIBRARY_NAME).m42987b(C11947r.m43044k(firebaseSessionsComponent)).m42991f(new InterfaceC11937h() { // from class: com.google.firebase.sessions.q
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return FirebaseSessionsRegistrar.getComponents$lambda$0(interfaceC11934e);
            }
        }).m42990e().m42989d(), C11932c.m42972e(FirebaseSessionsComponent.class).m42993h("fire-sessions-component").m42987b(C11947r.m43044k(appContext)).m42987b(C11947r.m43044k(backgroundDispatcher)).m42987b(C11947r.m43044k(blockingDispatcher)).m42987b(C11947r.m43044k(firebaseApp)).m42987b(C11947r.m43044k(firebaseInstallationsApi)).m42987b(C11947r.m43046m(transportFactory)).m42991f(new InterfaceC11937h() { // from class: com.google.firebase.sessions.r
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return FirebaseSessionsRegistrar.getComponents$lambda$1(interfaceC11934e);
            }
        }).m42989d(), AbstractC14162h.m50096b(LIBRARY_NAME, "2.1.2")});
    }
}
