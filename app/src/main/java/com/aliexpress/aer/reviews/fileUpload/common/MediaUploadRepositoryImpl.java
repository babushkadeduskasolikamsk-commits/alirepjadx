package com.aliexpress.aer.reviews.fileUpload.common;

import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18356q;
import kotlinx.coroutines.flow.InterfaceC18294d;

/* loaded from: classes4.dex */
public final class MediaUploadRepositoryImpl implements InterfaceC7251b {

    /* renamed from: a */
    public final MixerFileUploadRepository f22707a;

    public MediaUploadRepositoryImpl(ClientCompat client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.f22707a = new MixerFileUploadRepository(client);
    }

    @Override // com.aliexpress.aer.reviews.fileUpload.common.InterfaceC7251b
    /* renamed from: a */
    public InterfaceC18294d mo27568a(C7250a media) {
        Intrinsics.checkNotNullParameter(media, "media");
        return AbstractC18356q.m58888b(AbstractC18300f.m58819i(AbstractC18300f.m58817h(new MediaUploadRepositoryImpl$uploadFile$1(this, media, null))), Integer.MAX_VALUE, null, 2, null);
    }
}
