package com.aliexpress.module.imagesearch.irp;

import com.aliexpress.module.imagesearch.irp.IrpActivityInterceptor;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd0.InterfaceC19430a;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u00150\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/module/imagesearch/irp/IrpActivityInterceptor;", "Lnd0/a;", "Lsg/a;", "<init>", "()V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "c", "Ljava/util/List;", "()Ljava/util/List;", "activitiesClassList", "Lrg/d;", "d", "a", "filters", "module-search_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nIrpActivityInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IrpActivityInterceptor.kt\ncom/aliexpress/module/imagesearch/irp/IrpActivityInterceptor\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,66:1\n29#2:67\n*S KotlinDebug\n*F\n+ 1 IrpActivityInterceptor.kt\ncom/aliexpress/module/imagesearch/irp/IrpActivityInterceptor\n*L\n47#1:67\n*E\n"})
/* loaded from: classes.dex */
public final class IrpActivityInterceptor implements InterfaceC19430a, InterfaceC21534a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf(IrpActivity.class);

    /* renamed from: d, reason: from kotlin metadata */
    public final List filters = AbstractC21537d.m69134b(this, new Function1() { // from class: is.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return IrpActivityInterceptor.m30058f((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final Unit m30058f(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: is.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IrpActivityInterceptor.m30059g((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final Unit m30059g(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("https");
        filter.mo66656a("m\\.aliexpress\\.com");
        filter.mo66657b("/app/imagesearch/uploading\\.html");
        return Unit.INSTANCE;
    }

    @Override // sg.InterfaceC21534a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[PHI: r0
  0x005c: PHI (r0v13 java.lang.String) = (r0v12 java.lang.String), (r0v17 java.lang.String) binds: [B:14:0x003e, B:19:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // sg.InterfaceC21534a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo16852b(sg.InterfaceC21536c r6, android.net.Uri r7, java.util.Map r8, com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d r9, sg.InterfaceC21536c.a r10) {
        /*
            r5 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r1 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            java.lang.String r1 = "presenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            java.lang.String r1 = "screenCloseCallbackList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            java.lang.String r1 = "imageurl"
            java.lang.Object r2 = r8.get(r1)
            boolean r3 = r2 instanceof java.lang.String
            r4 = 0
            if (r3 == 0) goto L27
            java.lang.String r2 = (java.lang.String) r2
            goto L28
        L27:
            r2 = r4
        L28:
            if (r2 != 0) goto L5e
            java.lang.Object r0 = r8.get(r0)
            boolean r2 = r0 instanceof android.net.Uri
            if (r2 == 0) goto L35
            android.net.Uri r0 = (android.net.Uri) r0
            goto L36
        L35:
            r0 = r4
        L36:
            if (r0 == 0) goto L3d
            java.lang.String r0 = r0.toString()
            goto L3e
        L3d:
            r0 = r4
        L3e:
            if (r0 != 0) goto L5c
            java.lang.String r0 = "localpath"
            java.lang.Object r0 = r8.get(r0)
            boolean r2 = r0 instanceof java.lang.String
            if (r2 == 0) goto L4d
            java.lang.String r0 = (java.lang.String) r0
            goto L4e
        L4d:
            r0 = r4
        L4e:
            if (r0 != 0) goto L5c
            java.lang.Object r0 = r8.get(r1)
            boolean r2 = r0 instanceof java.lang.String
            if (r2 == 0) goto L5f
            r4 = r0
            java.lang.String r4 = (java.lang.String) r4
            goto L5f
        L5c:
            r4 = r0
            goto L5f
        L5e:
            r4 = r2
        L5f:
            if (r4 != 0) goto L72
            s30.i r0 = s30.C21415i.m68740b()
            java.lang.String r1 = "getInstance(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            com.aliexpress.module.imagesearch.irp.IrpFirebaseCrashlytics.m30061b(r0, r8, r7)
            boolean r6 = r6.mo69127a(r7, r8, r9, r10)
            return r6
        L72:
            java.lang.String r0 = "https://m.aliexpress.com/aer/search/imageResult.html"
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r0 = r0.buildUpon()
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r1, r4)
            android.net.Uri r0 = r0.build()
            java.lang.String r1 = "searchTrigger"
            boolean r2 = r8.containsKey(r1)
            if (r2 == 0) goto L8d
            goto L98
        L8d:
            java.util.Map r8 = kotlin.collections.MapsKt.toMutableMap(r8)
            java.lang.String r7 = r7.getQueryParameter(r1)
            r8.put(r1, r7)
        L98:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r6 = r6.mo69127a(r0, r8, r9, r10)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.imagesearch.irp.IrpActivityInterceptor.mo16852b(sg.c, android.net.Uri, java.util.Map, com.aliexpress.aer.core.navigation.presenter.d, sg.c$a):boolean");
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c, reason: from getter */
    public List getActivitiesClassList() {
        return this.activitiesClassList;
    }
}
