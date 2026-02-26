package com.aliexpress.aer.delivery.address.data;

import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.delivery.address.data.model.CreatePartialAddressLightResponse;
import com.aliexpress.aer.delivery.address.domain.InterfaceC5382b;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CreatePartialAddressLightRepositoryImpl implements InterfaceC5382b {

    /* renamed from: a */
    public final AERNetworkClient f18457a;

    /* renamed from: com.aliexpress.aer.delivery.address.data.CreatePartialAddressLightRepositoryImpl$a */
    public /* synthetic */ class C5358a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18458a;

        static {
            int[] iArr = new int[CreatePartialAddressLightResponse.Status.values().length];
            try {
                iArr[CreatePartialAddressLightResponse.Status.f18467OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CreatePartialAddressLightResponse.Status.VALIDATION_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18458a = iArr;
        }
    }

    public CreatePartialAddressLightRepositoryImpl(AERNetworkClient networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f18457a = networkClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        if (r15 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077 A[Catch: Exception -> 0x00de, AkInvokeException -> 0x00e1, TryCatch #2 {AkInvokeException -> 0x00e1, Exception -> 0x00de, blocks: (B:12:0x0029, B:33:0x008e, B:35:0x0098, B:37:0x009d, B:39:0x00a0, B:42:0x00b0, B:44:0x00ca, B:45:0x00cf, B:46:0x00d0, B:16:0x0035, B:24:0x006d, B:26:0x0077, B:29:0x007d, B:19:0x003c, B:21:0x0064, B:30:0x0085), top: B:51:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[Catch: Exception -> 0x00de, AkInvokeException -> 0x00e1, TryCatch #2 {AkInvokeException -> 0x00e1, Exception -> 0x00de, blocks: (B:12:0x0029, B:33:0x008e, B:35:0x0098, B:37:0x009d, B:39:0x00a0, B:42:0x00b0, B:44:0x00ca, B:45:0x00cf, B:46:0x00d0, B:16:0x0035, B:24:0x006d, B:26:0x0077, B:29:0x007d, B:19:0x003c, B:21:0x0064, B:30:0x0085), top: B:51:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.delivery.address.domain.InterfaceC5382b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21739a(java.lang.String r11, java.lang.String r12, java.lang.String r13, com.aliexpress.aer.delivery.address.domain.model.Location r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.data.CreatePartialAddressLightRepositoryImpl.mo21739a(java.lang.String, java.lang.String, java.lang.String, com.aliexpress.aer.delivery.address.domain.model.Location, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
