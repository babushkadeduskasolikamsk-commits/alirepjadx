package com.aliexpress.module.module_store;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.aliexpress.aer.core.navigation.tracer.NavigationTracer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0002\u001b\u001cB\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, m57991d2 = {"Lcom/aliexpress/module/module_store/StoreDispatcherActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "Lkotlinx/coroutines/n0;", "", "contentLayoutId", "<init>", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "Landroid/net/Uri;", "j2", "(Landroid/content/Intent;)Landroid/net/Uri;", "", "url", "l2", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k2", "Lkotlin/coroutines/CoroutineContext;", "D0", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "D", "UnsupportedStoreLinkException", "a", "module-store_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class StoreDispatcherActivity extends CoreActivity implements InterfaceC18448n0 {

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/module/module_store/StoreDispatcherActivity$UnsupportedStoreLinkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "module-store_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class UnsupportedStoreLinkException extends Exception {
    }

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.module.module_store.StoreDispatcherActivity$onCreate$1", m58029f = "StoreDispatcherActivity.kt", m58030i = {}, m58031l = {40}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.module.module_store.StoreDispatcherActivity$onCreate$1 */
    /* loaded from: classes4.dex */
    public static final class C79821 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $sourceUrl;
        int label;
        final /* synthetic */ StoreDispatcherActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C79821(Uri uri, StoreDispatcherActivity storeDispatcherActivity, Continuation<? super C79821> continuation) {
            super(2, continuation);
            this.$sourceUrl = uri;
            this.this$0 = storeDispatcherActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C79821(this.$sourceUrl, this.this$0, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                java.lang.String r2 = ""
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3c
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L19:
                kotlin.ResultKt.throwOnFailure(r6)
                android.net.Uri r6 = r5.$sourceUrl
                android.net.Uri r1 = android.net.Uri.EMPTY
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
                if (r6 != 0) goto L42
                com.aliexpress.module.module_store.StoreDispatcherActivity r6 = r5.this$0
                android.net.Uri r1 = r5.$sourceUrl
                java.lang.String r1 = r1.toString()
                java.lang.String r4 = "toString(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
                r5.label = r3
                java.lang.Object r6 = com.aliexpress.module.module_store.StoreDispatcherActivity.m30083i2(r6, r1, r5)
                if (r6 != r0) goto L3c
                return r0
            L3c:
                java.lang.String r6 = (java.lang.String) r6
                if (r6 != 0) goto L41
                goto L42
            L41:
                r2 = r6
            L42:
                com.aliexpress.aer.webviewdeeplink.AerWebViewDeeplink$b r6 = com.aliexpress.aer.webviewdeeplink.AerWebViewDeeplink.f23633a
                boolean r6 = r6.m28957b(r2)
                android.content.Intent r0 = new android.content.Intent
                com.aliexpress.module.module_store.StoreDispatcherActivity r1 = r5.this$0
                android.content.Intent r1 = r1.getIntent()
                r0.<init>(r1)
                if (r6 == 0) goto L68
                com.aliexpress.module.module_store.StoreDispatcherActivity r6 = r5.this$0
                android.app.Activity r6 = p271hi.AbstractC15139c.m52871b(r6)
                java.lang.Class<com.aliexpress.aer.webview.presentation.activity.AerInAppBrowserActivity> r1 = com.aliexpress.aer.webview.presentation.activity.AerInAppBrowserActivity.class
                r0.setClass(r6, r1)
                android.net.Uri r6 = android.net.Uri.parse(r2)
                r0.setData(r6)
                goto Lb2
            L68:
                r6 = 63
                r1 = 0
                r3 = 2
                java.lang.String r4 = kotlin.text.StringsKt.substringBefore$default(r2, r6, r1, r3, r1)
                java.lang.String r6 = kotlin.text.StringsKt.substringBefore$default(r2, r6, r1, r3, r1)
                com.aliexpress.module.module_store.StoreDispatcherActivity$UnsupportedStoreLinkException r1 = new com.aliexpress.module.module_store.StoreDispatcherActivity$UnsupportedStoreLinkException
                r1.<init>()
                s30.g$a r2 = new s30.g$a
                r2.<init>()
                java.lang.String r3 = "sourceUrl"
                s30.g$a r2 = r2.m68738c(r3, r4)
                java.lang.String r3 = "resultUrl"
                s30.g$a r6 = r2.m68738c(r3, r6)
                s30.g r6 = r6.m68737b()
                java.lang.String r2 = "build(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)
                s30.i r2 = s30.C21415i.m68740b()
                java.lang.String r3 = "getInstance(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
                com.aliexpress.aer.core.firebase.utils.AbstractC4882b.m20317e(r2, r1, r6)
                com.aliexpress.module.module_store.StoreDispatcherActivity r6 = r5.this$0
                android.app.Activity r6 = p271hi.AbstractC15139c.m52871b(r6)
                java.lang.Class<com.aliexpress.module.webview.SimpleWebViewActivity> r1 = com.aliexpress.module.webview.SimpleWebViewActivity.class
                r0.setClass(r6, r1)
                com.aliexpress.aer.core.firebase.utils.WebViewKnownCallLocationException r6 = new com.aliexpress.aer.core.firebase.utils.WebViewKnownCallLocationException
                r6.<init>()
                com.aliexpress.aer.core.firebase.utils.AbstractC4884d.m20321c(r0, r6)
            Lb2:
                com.aliexpress.module.module_store.StoreDispatcherActivity r6 = r5.this$0
                r6.startActivity(r0)
                com.aliexpress.module.module_store.StoreDispatcherActivity r6 = r5.this$0
                r6.finish()
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.module_store.StoreDispatcherActivity.C79821.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C79821) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public StoreDispatcherActivity() {
        this(0, 1, null);
    }

    @Override // kotlinx.coroutines.InterfaceC18448n0
    /* renamed from: D0 */
    public CoroutineContext getCoroutineContext() {
        return C18527z0.m59437b();
    }

    /* renamed from: j2 */
    public final Uri m30084j2(Intent intent) {
        Uri uriBuild;
        Uri data = intent.getData();
        if (data == null) {
            Uri EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            return EMPTY;
        }
        String path = data.getPath();
        if (path == null || !StringsKt.startsWith$default(path, "/app/storeHome.html", false, 2, (Object) null)) {
            return data;
        }
        String strM30087a = AbstractC7983a.m30087a(intent);
        String strM30088b = AbstractC7983a.m30088b(intent);
        if (strM30087a != null && strM30087a.length() != 0) {
            uriBuild = data.buildUpon().appendQueryParameter("sellerAdminSeq", strM30087a).build();
        } else if (strM30088b == null || strM30088b.length() == 0) {
            uriBuild = Uri.EMPTY;
        } else {
            uriBuild = data.buildUpon().path("/store/" + strM30088b).build();
        }
        Intrinsics.checkNotNull(uriBuild);
        return uriBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: k2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m30085k2(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.aliexpress.module.module_store.StoreDispatcherActivity$retrieveUrlFromServer$1
            if (r0 == 0) goto L14
            r0 = r10
            com.aliexpress.module.module_store.StoreDispatcherActivity$retrieveUrlFromServer$1 r0 = (com.aliexpress.module.module_store.StoreDispatcherActivity$retrieveUrlFromServer$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            com.aliexpress.module.module_store.StoreDispatcherActivity$retrieveUrlFromServer$1 r0 = new com.aliexpress.module.module_store.StoreDispatcherActivity$retrieveUrlFromServer$1
            r0.<init>(r8, r10)
            goto L12
        L1a:
            java.lang.Object r10 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r7 = 0
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L68
            goto L50
        L2c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L34:
            kotlin.ResultKt.throwOnFailure(r10)
            com.aliexpress.aer.aernetwork.core.d$a r10 = com.aliexpress.aer.aernetwork.core.C4603d.f16735t     // Catch: java.lang.Exception -> L68
            com.aliexpress.aer.aernetwork.core.AERNetworkClient r1 = r10.m19289l()     // Catch: java.lang.Exception -> L68
            com.aliexpress.module.module_store.business.request.GetReplaceUrl$a r10 = com.aliexpress.module.module_store.business.request.GetReplaceUrl.f24641i     // Catch: java.lang.Exception -> L68
            com.aliexpress.module.module_store.business.request.GetReplaceUrl r9 = r10.m30091a(r9)     // Catch: java.lang.Exception -> L68
            r4.label = r2     // Catch: java.lang.Exception -> L68
            r3 = 0
            r5 = 2
            r6 = 0
            r2 = r9
            java.lang.Object r10 = com.aliexpress.aer.aernetwork.core.AERNetworkClient.m19193D(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L68
            if (r10 != r0) goto L50
            return r0
        L50:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r10 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r10     // Catch: java.lang.Exception -> L68
            boolean r9 = r10.isSuccessful()     // Catch: java.lang.Exception -> L68
            if (r9 == 0) goto L68
            java.lang.Object r9 = r10.getData()     // Catch: java.lang.Exception -> L68
            java.lang.String r10 = "null cannot be cast to non-null type com.aliexpress.module.module_store.business.request.GetReplaceUrl.ResponseBody"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r10)     // Catch: java.lang.Exception -> L68
            com.aliexpress.module.module_store.business.request.GetReplaceUrl$ResponseBody r9 = (com.aliexpress.module.module_store.business.request.GetReplaceUrl.ResponseBody) r9     // Catch: java.lang.Exception -> L68
            java.lang.String r9 = r9.getValue()     // Catch: java.lang.Exception -> L68
            return r9
        L68:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.module_store.StoreDispatcherActivity.m30085k2(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: l2 */
    public final Object m30086l2(String str, Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59437b(), new StoreDispatcherActivity$tryReplaceUrl$2(this, str, null), continuation);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        Uri uriM30084j2 = m30084j2(intent);
        NavigationTracer.m21113k(this);
        AbstractC18431j.m59116d(this, C18527z0.m59438c().mo57683w0(), null, new C79821(uriM30084j2, this, null), 2, null);
    }

    public /* synthetic */ StoreDispatcherActivity(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11);
    }

    public StoreDispatcherActivity(int i11) {
        super(i11);
    }
}
