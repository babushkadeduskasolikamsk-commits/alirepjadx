package com.aliexpress.aer.module.reviews.gallery.data.repository;

import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LoadMediaRepositoryImpl implements InterfaceC7057b {

    /* renamed from: b */
    public final long f22213b;

    /* renamed from: c */
    public final long f22214c;

    /* renamed from: d */
    public final int f22215d;

    /* renamed from: e */
    public final ClientCompat f22216e;

    public LoadMediaRepositoryImpl(long j11, long j12, int i11, ClientCompat mixerClient) {
        Intrinsics.checkNotNullParameter(mixerClient, "mixerClient");
        this.f22213b = j11;
        this.f22214c = j12;
        this.f22215d = i11;
        this.f22216e = mixerClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        if (r15 == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009e, code lost:
    
        if (r15 == r1) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.module.reviews.gallery.data.repository.InterfaceC7057b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo26923a(int r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.aliexpress.aer.module.reviews.gallery.data.repository.LoadMediaRepositoryImpl$loadMedia$1
            if (r0 == 0) goto L13
            r0 = r15
            com.aliexpress.aer.module.reviews.gallery.data.repository.LoadMediaRepositoryImpl$loadMedia$1 r0 = (com.aliexpress.aer.module.reviews.gallery.data.repository.LoadMediaRepositoryImpl$loadMedia$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.module.reviews.gallery.data.repository.LoadMediaRepositoryImpl$loadMedia$1 r0 = new com.aliexpress.aer.module.reviews.gallery.data.repository.LoadMediaRepositoryImpl$loadMedia$1
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r15)
            goto La1
        L2e:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L36:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L65
        L3a:
            kotlin.ResultKt.throwOnFailure(r15)
            com.aliexpress.aer.module.reviews.gallery.data.request.RequestBody r6 = new com.aliexpress.aer.module.reviews.gallery.data.request.RequestBody
            long r7 = r13.f22213b
            long r9 = r13.f22214c
            int r12 = r13.f22215d
            r11 = r14
            r6.<init>(r7, r9, r11, r12)
            boolean r14 = p364kf.C17759a.m57863s0()
            if (r14 == 0) goto L91
            boolean r14 = p364kf.C17759a.m57858o0()
            if (r14 == 0) goto L91
            sl.a r14 = new sl.a
            r14.<init>(r6)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r15 = r13.f22216e
            r0.label = r4
            java.lang.Object r15 = r15.m19228g(r14, r0)
            if (r15 != r1) goto L65
            goto La0
        L65:
            com.aliexpress.aer.core.network.pojo.Response r15 = (com.aliexpress.aer.core.network.pojo.Response) r15
            com.aliexpress.aer.core.network.pojo.Result r14 = r15.getResult()
            boolean r15 = r14 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r15 == 0) goto L83
            com.aliexpress.aer.module.reviews.gallery.data.repository.a$b r15 = new com.aliexpress.aer.module.reviews.gallery.data.repository.a$b
            com.aliexpress.aer.core.network.pojo.Result$Success r14 = (com.aliexpress.aer.core.network.pojo.Result.Success) r14
            java.lang.Object r14 = r14.getData()
            com.aliexpress.aer.module.reviews.gallery.data.pojo.MediaPaginationResult r14 = (com.aliexpress.aer.module.reviews.gallery.data.pojo.MediaPaginationResult) r14
            if (r14 == 0) goto L7f
            java.util.List r5 = r14.getItems()
        L7f:
            r15.<init>(r5)
            return r15
        L83:
            com.aliexpress.aer.module.reviews.gallery.data.repository.a$a r15 = new com.aliexpress.aer.module.reviews.gallery.data.repository.a$a
            boolean r0 = r14 instanceof java.lang.Exception
            if (r0 == 0) goto L8c
            java.lang.Exception r14 = (java.lang.Exception) r14
            goto L8d
        L8c:
            r14 = r5
        L8d:
            r15.<init>(r5, r14, r4, r5)
            return r15
        L91:
            sl.b r14 = new sl.b
            r14.<init>(r6, r5, r3, r5)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r15 = r13.f22216e
            r0.label = r3
            java.lang.Object r15 = r15.m19231j(r14, r0)
            if (r15 != r1) goto La1
        La0:
            return r1
        La1:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r15 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r15
            java.lang.Object r14 = r15.getData()
            boolean r15 = r14 instanceof com.aliexpress.aer.module.reviews.gallery.data.pojo.MediaPaginationResult
            if (r15 == 0) goto Lb7
            com.aliexpress.aer.module.reviews.gallery.data.repository.a$b r15 = new com.aliexpress.aer.module.reviews.gallery.data.repository.a$b
            com.aliexpress.aer.module.reviews.gallery.data.pojo.MediaPaginationResult r14 = (com.aliexpress.aer.module.reviews.gallery.data.pojo.MediaPaginationResult) r14
            java.util.List r14 = r14.getItems()
            r15.<init>(r14)
            return r15
        Lb7:
            com.aliexpress.aer.module.reviews.gallery.data.repository.a$a r15 = new com.aliexpress.aer.module.reviews.gallery.data.repository.a$a
            boolean r0 = r14 instanceof java.lang.Exception
            if (r0 == 0) goto Lc0
            java.lang.Exception r14 = (java.lang.Exception) r14
            goto Lc1
        Lc0:
            r14 = r5
        Lc1:
            r15.<init>(r5, r14, r4, r5)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.module.reviews.gallery.data.repository.LoadMediaRepositoryImpl.mo26923a(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.module.reviews.gallery.data.repository.InterfaceC7057b
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo26924b(java.util.Set r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.module.reviews.gallery.data.repository.LoadMediaRepositoryImpl$loadReviews$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.module.reviews.gallery.data.repository.LoadMediaRepositoryImpl$loadReviews$1 r0 = (com.aliexpress.aer.module.reviews.gallery.data.repository.LoadMediaRepositoryImpl$loadReviews$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.module.reviews.gallery.data.repository.LoadMediaRepositoryImpl$loadReviews$1 r0 = new com.aliexpress.aer.module.reviews.gallery.data.repository.LoadMediaRepositoryImpl$loadReviews$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r9)
            goto L51
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            kotlin.ResultKt.throwOnFailure(r9)
            com.aliexpress.aer.module.reviews.gallery.data.request.ProductGalleryItemsDescriptionRequest r9 = new com.aliexpress.aer.module.reviews.gallery.data.request.ProductGalleryItemsDescriptionRequest
            com.aliexpress.aer.module.reviews.gallery.data.request.ProductGalleryItemsDescriptionRequest$RequestBody r2 = new com.aliexpress.aer.module.reviews.gallery.data.request.ProductGalleryItemsDescriptionRequest$RequestBody
            long r5 = r7.f22213b
            java.util.List r8 = kotlin.collections.CollectionsKt.toList(r8)
            r2.<init>(r5, r8)
            r8 = 2
            r9.<init>(r2, r4, r8, r4)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r8 = r7.f22216e
            r0.label = r3
            java.lang.Object r9 = r8.m19231j(r9, r0)
            if (r9 != r1) goto L51
            return r1
        L51:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r9 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r9
            java.lang.Object r8 = r9.getData()
            boolean r9 = r8 instanceof com.aliexpress.aer.module.reviews.gallery.data.pojo.ItemsDescriptionResult
            if (r9 == 0) goto L77
            r9 = r8
            com.aliexpress.aer.module.reviews.gallery.data.pojo.ItemsDescriptionResult r9 = (com.aliexpress.aer.module.reviews.gallery.data.pojo.ItemsDescriptionResult) r9
            java.util.List r0 = r9.getDescriptions()
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L77
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L6d
            goto L77
        L6d:
            com.aliexpress.aer.module.reviews.gallery.data.repository.a$b r8 = new com.aliexpress.aer.module.reviews.gallery.data.repository.a$b
            java.util.List r9 = r9.getDescriptions()
            r8.<init>(r9)
            return r8
        L77:
            com.aliexpress.aer.module.reviews.gallery.data.repository.a$a r9 = new com.aliexpress.aer.module.reviews.gallery.data.repository.a$a
            boolean r0 = r8 instanceof java.lang.Exception
            if (r0 == 0) goto L80
            java.lang.Exception r8 = (java.lang.Exception) r8
            goto L81
        L80:
            r8 = r4
        L81:
            r9.<init>(r4, r8, r3, r4)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.module.reviews.gallery.data.repository.LoadMediaRepositoryImpl.mo26924b(java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
