package com.aliexpress.aer.reviews.fileUpload.mixer;

import android.util.Base64;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.aer.reviews.fileUpload.ProgressRequestBody;
import com.aliexpress.aer.reviews.fileUpload.common.C7250a;
import com.aliexpress.aer.reviews.product.data.InterfaceC7271c;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.FilesKt;
import okhttp3.AbstractC19771z;
import okhttp3.C19767v;
import p364kf.C17759a;
import va0.AbstractC22443a;

/* loaded from: classes4.dex */
public final class MixerFileUploadRepository {

    /* renamed from: a */
    public final ClientCompat f22710a;

    public MixerFileUploadRepository(ClientCompat networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f22710a = networkClient;
    }

    /* renamed from: c */
    public Object m27574c(C7250a c7250a, InterfaceC7271c interfaceC7271c, Continuation continuation) {
        AbstractC19771z.a aVar = AbstractC19771z.Companion;
        AbstractC22443a.a aVar2 = AbstractC22443a.f66721d;
        String strM27570b = c7250a.m27570b();
        String strEncodeToString = Base64.encodeToString(FilesKt.readBytes(c7250a.m27569a()), 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        MixerFileUploadRequestBody mixerFileUploadRequestBody = new MixerFileUploadRequestBody(strM27570b, strEncodeToString);
        aVar2.mo65355a();
        ProgressRequestBody progressRequestBody = new ProgressRequestBody(aVar.m63684b(aVar2.mo65388b(MixerFileUploadRequestBody.INSTANCE.serializer(), mixerFileUploadRequestBody), C19767v.f58299g.m63552a(MimeType.JSON)), interfaceC7271c);
        return (C17759a.m57863s0() && C17759a.m57858o0()) ? m27576e(progressRequestBody, continuation) : m27575d(c7250a, progressRequestBody, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m27575d(com.aliexpress.aer.reviews.fileUpload.common.C7250a r5, okhttp3.AbstractC19771z r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository$uploadFileWithLegacyNetworkLayer$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository$uploadFileWithLegacyNetworkLayer$1 r0 = (com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository$uploadFileWithLegacyNetworkLayer$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository$uploadFileWithLegacyNetworkLayer$1 r0 = new com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository$uploadFileWithLegacyNetworkLayer$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L48
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            com.aliexpress.aer.reviews.fileUpload.mixer.b r7 = new com.aliexpress.aer.reviews.fileUpload.mixer.b
            java.lang.String r5 = r5.m27571c()
            r7.<init>(r5)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r5 = r4.f22710a
            r0.label = r3
            java.lang.Object r7 = r5.m19232k(r7, r6, r0)
            if (r7 != r1) goto L48
            return r1
        L48:
            com.aliexpress.service.task.task.BusinessResult r7 = (com.aliexpress.service.task.task.BusinessResult) r7
            java.lang.Object r5 = r7.getData()
            boolean r6 = r5 instanceof com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadResult
            if (r6 == 0) goto L62
            xm.a$c r6 = new xm.a$c
            com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadResult r5 = (com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadResult) r5
            java.lang.String r7 = r5.getFilename()
            java.lang.String r5 = r5.getUrl()
            r6.<init>(r7, r5)
            return r6
        L62:
            xm.a$a r5 = new xm.a$a
            com.aliexpress.aer.reviews.fileUpload.filebroker.UploadResultBackendException r6 = new com.aliexpress.aer.reviews.fileUpload.filebroker.UploadResultBackendException
            int r7 = r7.mResultCode
            r6.<init>(r7)
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository.m27575d(com.aliexpress.aer.reviews.fileUpload.common.a, okhttp3.z, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m27576e(okhttp3.AbstractC19771z r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository$uploadFileWithNewNetworkLayer$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository$uploadFileWithNewNetworkLayer$1 r0 = (com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository$uploadFileWithNewNetworkLayer$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository$uploadFileWithNewNetworkLayer$1 r0 = new com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository$uploadFileWithNewNetworkLayer$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.reviews.fileUpload.mixer.a r6 = new com.aliexpress.aer.reviews.fileUpload.mixer.a
            r6.<init>(r5)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r5 = r4.f22710a
            r0.label = r3
            java.lang.Object r6 = r5.m19228g(r6, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            com.aliexpress.aer.core.network.pojo.Response r6 = (com.aliexpress.aer.core.network.pojo.Response) r6
            com.aliexpress.aer.core.network.pojo.Result r5 = r6.getResult()
            boolean r0 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r0 == 0) goto L89
            com.aliexpress.aer.core.network.pojo.Result$Success r5 = (com.aliexpress.aer.core.network.pojo.Result.Success) r5
            java.lang.Object r0 = r5.getData()
            if (r0 == 0) goto L76
            xm.a$c r6 = new xm.a$c
            java.lang.Object r0 = r5.getData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadResult r0 = (com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadResult) r0
            java.lang.String r0 = r0.getFilename()
            java.lang.Object r5 = r5.getData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadResult r5 = (com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadResult) r5
            java.lang.String r5 = r5.getUrl()
            r6.<init>(r0, r5)
            return r6
        L76:
            xm.a$a r5 = new xm.a$a
            com.aliexpress.aer.reviews.fileUpload.filebroker.UploadResultBackendException r0 = new com.aliexpress.aer.reviews.fileUpload.filebroker.UploadResultBackendException
            com.aliexpress.aer.core.network.pojo.Raw r6 = r6.getRaw()
            int r6 = r6.getNetworkCode()
            r0.<init>(r6)
            r5.<init>(r0)
            return r5
        L89:
            xm.a$a r5 = new xm.a$a
            com.aliexpress.aer.reviews.fileUpload.filebroker.UploadResultBackendException r0 = new com.aliexpress.aer.reviews.fileUpload.filebroker.UploadResultBackendException
            com.aliexpress.aer.core.network.pojo.Raw r6 = r6.getRaw()
            int r6 = r6.getNetworkCode()
            r0.<init>(r6)
            r5.<init>(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository.m27576e(okhttp3.z, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
