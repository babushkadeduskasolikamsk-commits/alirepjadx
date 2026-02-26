package com.aliexpress.module.share.mixer;

import at.AbstractC3088c;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MixerShareRepository {

    /* renamed from: a */
    public final ClientCompat f24844a;

    /* renamed from: b */
    public final Lazy f24845b;

    public MixerShareRepository(ClientCompat clientCompat) {
        Intrinsics.checkNotNullParameter(clientCompat, "clientCompat");
        this.f24844a = clientCompat;
        this.f24845b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.module.share.mixer.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MixerShareRepository.m30322b();
            }
        });
    }

    /* renamed from: b */
    public static final String m30322b() {
        return AbstractC8160a.m30717b().getString(AbstractC3088c.f11263a);
    }

    /* renamed from: c */
    public final String m30323c() {
        return (String) this.f24845b.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        if (r8 == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
    
        if (r8 == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m30324d(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aliexpress.module.share.mixer.MixerShareRepository$getShareChannels$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.module.share.mixer.MixerShareRepository$getShareChannels$1 r0 = (com.aliexpress.module.share.mixer.MixerShareRepository$getShareChannels$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.module.share.mixer.MixerShareRepository$getShareChannels$1 r0 = new com.aliexpress.module.share.mixer.MixerShareRepository$getShareChannels$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L3b
            if (r2 == r3) goto L37
            if (r2 != r4) goto L2f
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L2d
            goto L7a
        L2d:
            r7 = move-exception
            goto L81
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L54
        L3b:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = p364kf.C17759a.m57865t0()
            if (r8 == 0) goto L68
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r8 = r6.f24844a
            com.aliexpress.module.share.mixer.GetShareChannelsRequest2 r2 = new com.aliexpress.module.share.mixer.GetShareChannelsRequest2
            r2.<init>(r7)
            r0.label = r3
            java.lang.Object r8 = r8.m19228g(r2, r0)
            if (r8 != r1) goto L54
            goto L79
        L54:
            com.aliexpress.aer.core.network.pojo.Response r8 = (com.aliexpress.aer.core.network.pojo.Response) r8
            com.aliexpress.aer.core.network.pojo.Result r7 = r8.getResult()
            boolean r8 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r8 == 0) goto L67
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r7 = r7.getData()
            com.aliexpress.module.share.mixer.GetShareChannelsResponse r7 = (com.aliexpress.module.share.mixer.GetShareChannelsResponse) r7
            return r7
        L67:
            return r5
        L68:
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L2d
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r8 = r6.f24844a     // Catch: java.lang.Throwable -> L2d
            com.aliexpress.module.share.mixer.GetShareChannelsRequest r2 = new com.aliexpress.module.share.mixer.GetShareChannelsRequest     // Catch: java.lang.Throwable -> L2d
            r2.<init>(r7, r5, r4, r5)     // Catch: java.lang.Throwable -> L2d
            r0.label = r4     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r8 = r8.m19231j(r2, r0)     // Catch: java.lang.Throwable -> L2d
            if (r8 != r1) goto L7a
        L79:
            return r1
        L7a:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r8 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r8     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r7 = kotlin.Result.m74317constructorimpl(r8)     // Catch: java.lang.Throwable -> L2d
            goto L8b
        L81:
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m74317constructorimpl(r7)
        L8b:
            boolean r8 = kotlin.Result.m74323isFailureimpl(r7)
            if (r8 == 0) goto L92
            r7 = r5
        L92:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r7 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r7
            if (r7 == 0) goto L9b
            java.lang.Object r7 = r7.getData()
            goto L9c
        L9b:
            r7 = r5
        L9c:
            boolean r8 = r7 instanceof com.aliexpress.module.share.mixer.GetShareChannelsResponse
            if (r8 == 0) goto La3
            r5 = r7
            com.aliexpress.module.share.mixer.GetShareChannelsResponse r5 = (com.aliexpress.module.share.mixer.GetShareChannelsResponse) r5
        La3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.share.mixer.MixerShareRepository.m30324d(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m30325e(p166dt.AbstractC14079b r9, com.aliexpress.module.share.service.IShareCallback r10, com.aliexpress.module.share.service.pojo.message.ShareMessage r11, java.lang.String r12, kotlin.coroutines.Continuation r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.aliexpress.module.share.mixer.MixerShareRepository$getShareContent$1
            if (r0 == 0) goto L13
            r0 = r13
            com.aliexpress.module.share.mixer.MixerShareRepository$getShareContent$1 r0 = (com.aliexpress.module.share.mixer.MixerShareRepository$getShareContent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.module.share.mixer.MixerShareRepository$getShareContent$1 r0 = new com.aliexpress.module.share.mixer.MixerShareRepository$getShareContent$1
            r0.<init>(r8, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 1
            r5 = 2
            r6 = 0
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L48
            if (r2 == r5) goto L39
            if (r2 != r3) goto L31
            kotlin.ResultKt.throwOnFailure(r13)
            goto Ldd
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L39:
            java.lang.Object r9 = r0.L$1
            r10 = r9
            com.aliexpress.module.share.service.IShareCallback r10 = (com.aliexpress.module.share.service.IShareCallback) r10
            java.lang.Object r9 = r0.L$0
            dt.b r9 = (p166dt.AbstractC14079b) r9
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L46
            goto Lae
        L46:
            r11 = move-exception
            goto Lb5
        L48:
            kotlin.ResultKt.throwOnFailure(r13)
            return r13
        L4c:
            kotlin.ResultKt.throwOnFailure(r13)
            boolean r13 = p364kf.C17759a.m57865t0()
            if (r13 == 0) goto L7f
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r9 = r8.f24844a
            com.aliexpress.module.share.mixer.a r10 = new com.aliexpress.module.share.mixer.a
            com.aliexpress.module.share.mixer.MixerShareContentBody r13 = new com.aliexpress.module.share.mixer.MixerShareContentBody
            java.lang.String r2 = r11.getTitle()
            if (r2 != 0) goto L65
            java.lang.String r2 = r8.m30323c()
        L65:
            java.lang.String r11 = r11.getContent()
            if (r11 != 0) goto L6f
            java.lang.String r11 = r8.m30323c()
        L6f:
            r13.<init>(r12, r2, r11)
            r10.<init>(r13)
            r0.label = r4
            java.lang.Object r9 = r9.m19228g(r10, r0)
            if (r9 != r1) goto L7e
            goto Ldc
        L7e:
            return r9
        L7f:
            kotlin.Result$Companion r13 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L46
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r13 = r8.f24844a     // Catch: java.lang.Throwable -> L46
            com.aliexpress.module.share.mixer.b r2 = new com.aliexpress.module.share.mixer.b     // Catch: java.lang.Throwable -> L46
            com.aliexpress.module.share.mixer.MixerShareContentBody r4 = new com.aliexpress.module.share.mixer.MixerShareContentBody     // Catch: java.lang.Throwable -> L46
            java.lang.String r7 = r11.getTitle()     // Catch: java.lang.Throwable -> L46
            if (r7 != 0) goto L91
            java.lang.String r7 = r8.m30323c()     // Catch: java.lang.Throwable -> L46
        L91:
            java.lang.String r11 = r11.getContent()     // Catch: java.lang.Throwable -> L46
            if (r11 != 0) goto L9b
            java.lang.String r11 = r8.m30323c()     // Catch: java.lang.Throwable -> L46
        L9b:
            r4.<init>(r12, r7, r11)     // Catch: java.lang.Throwable -> L46
            r2.<init>(r4, r6, r5, r6)     // Catch: java.lang.Throwable -> L46
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L46
            r0.L$1 = r10     // Catch: java.lang.Throwable -> L46
            r0.label = r5     // Catch: java.lang.Throwable -> L46
            java.lang.Object r13 = r13.m19231j(r2, r0)     // Catch: java.lang.Throwable -> L46
            if (r13 != r1) goto Lae
            goto Ldc
        Lae:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r13 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r13     // Catch: java.lang.Throwable -> L46
            java.lang.Object r11 = kotlin.Result.m74317constructorimpl(r13)     // Catch: java.lang.Throwable -> L46
            goto Lbf
        Lb5:
            kotlin.Result$Companion r12 = kotlin.Result.INSTANCE
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r11)
            java.lang.Object r11 = kotlin.Result.m74317constructorimpl(r11)
        Lbf:
            java.lang.Throwable r12 = kotlin.Result.m74320exceptionOrNullimpl(r11)
            if (r12 != 0) goto Lc7
            r6 = r11
            goto Ldd
        Lc7:
            kotlinx.coroutines.c2 r11 = kotlinx.coroutines.C18527z0.m59438c()
            com.aliexpress.module.share.mixer.MixerShareRepository$getShareContent$3$1 r13 = new com.aliexpress.module.share.mixer.MixerShareRepository$getShareContent$3$1
            r13.<init>(r9, r10, r12, r6)
            r0.L$0 = r6
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r9 = kotlinx.coroutines.AbstractC18380h.m58946g(r11, r13, r0)
            if (r9 != r1) goto Ldd
        Ldc:
            return r1
        Ldd:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.share.mixer.MixerShareRepository.m30325e(dt.b, com.aliexpress.module.share.service.IShareCallback, com.aliexpress.module.share.service.pojo.message.ShareMessage, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
