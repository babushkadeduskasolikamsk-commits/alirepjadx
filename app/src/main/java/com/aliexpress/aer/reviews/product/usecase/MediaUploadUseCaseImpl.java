package com.aliexpress.aer.reviews.product.usecase;

import com.aliexpress.aer.reviews.fileUpload.common.InterfaceC7251b;
import com.aliexpress.aer.reviews.product.viewmodel.model.Photo;
import com.aliexpress.aer.reviews.product.viewmodel.model.Status;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import p750xm.AbstractC23018a;

/* loaded from: classes4.dex */
public final class MediaUploadUseCaseImpl implements InterfaceC7360e {

    /* renamed from: a */
    public final Function1 f22925a;

    /* renamed from: b */
    public final InterfaceC18448n0 f22926b;

    /* renamed from: c */
    public final InterfaceC7251b f22927c;

    /* renamed from: d */
    public final AbstractC18385i0 f22928d;

    public MediaUploadUseCaseImpl(Function1 bizEventSender, InterfaceC18448n0 scope, InterfaceC7251b mediaUploadRepository, AbstractC18385i0 ioDispatcher) {
        Intrinsics.checkNotNullParameter(bizEventSender, "bizEventSender");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(mediaUploadRepository, "mediaUploadRepository");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.f22925a = bizEventSender;
        this.f22926b = scope;
        this.f22927c = mediaUploadRepository;
        this.f22928d = AbstractC18385i0.m58951v0(ioDispatcher, 2, null, 2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (kotlinx.coroutines.AwaitKt.m58187b(r7, r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.reviews.product.usecase.InterfaceC7360e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo27887a(java.util.List r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadPhotosAsync$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadPhotosAsync$1 r0 = (com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadPhotosAsync$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadPhotosAsync$1 r0 = new com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadPhotosAsync$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r8)
            goto L72
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L65
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            kotlinx.coroutines.flow.d r7 = kotlinx.coroutines.flow.AbstractC18300f.m58807c(r7)
            com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadPhotosAsync$$inlined$map$1 r2 = new com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadPhotosAsync$$inlined$map$1
            r2.<init>()
            com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadPhotosAsync$3 r7 = new com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadPhotosAsync$3
            r7.<init>(r8, r6, r3)
            kotlinx.coroutines.flow.d r7 = kotlinx.coroutines.flow.AbstractC18300f.m58798V(r2, r7)
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r7 = kotlinx.coroutines.flow.AbstractC18300f.m58826m(r7, r0)
            if (r7 != r1) goto L64
            goto L71
        L64:
            r7 = r8
        L65:
            java.util.Collection r7 = (java.util.Collection) r7
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.AwaitKt.m58187b(r7, r0)
            if (r7 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.jvm.functions.Function1 r7 = r6.m27889f()
            com.aliexpress.aer.reviews.product.usecase.a$g$g r8 = com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a.g.C23666g.f22964a
            r7.invoke(r8)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl.mo27887a(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.aliexpress.aer.reviews.product.usecase.InterfaceC7360e
    /* renamed from: b */
    public Object mo27888b(Photo photo, Continuation continuation) {
        Object objMo27887a = mo27887a(CollectionsKt.listOf(photo), continuation);
        return objMo27887a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo27887a : Unit.INSTANCE;
    }

    /* renamed from: f */
    public Function1 m27889f() {
        return this.f22925a;
    }

    /* renamed from: g */
    public final Photo m27890g(AbstractC23018a abstractC23018a, Photo photo) {
        if (abstractC23018a instanceof AbstractC23018a.a) {
            return Photo.copy$default(photo, null, new Status.Error(((AbstractC23018a.a) abstractC23018a).m72905a()), null, null, 13, null);
        }
        if (abstractC23018a instanceof AbstractC23018a.b) {
            return Photo.copy$default(photo, null, new Status.Loading(((AbstractC23018a.b) abstractC23018a).m72906a()), null, null, 13, null);
        }
        if (!(abstractC23018a instanceof AbstractC23018a.c)) {
            throw new NoWhenBranchMatchedException();
        }
        AbstractC23018a.c cVar = (AbstractC23018a.c) abstractC23018a;
        return Photo.copy$default(photo, null, new Status.Completed(cVar.m72907a(), cVar.m72908b()), null, null, 13, null);
    }

    /* renamed from: h */
    public final Pair m27891h(Photo photo) {
        return TuplesKt.m57998to(photo.getId(), AbstractC18431j.m59114b(this.f22926b, this.f22928d, null, new MediaUploadUseCaseImpl$uploadAsync$1(this, photo, null), 2, null));
    }
}
