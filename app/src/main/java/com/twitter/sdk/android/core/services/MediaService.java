package com.twitter.sdk.android.core.services;

import com.aliexpress.module.productdesc.service.pojo.Block;
import okhttp3.AbstractC19771z;
import retrofit2.InterfaceC20781b;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

/* loaded from: classes5.dex */
public interface MediaService {
    @POST("https://upload.twitter.com/1.1/media/upload.json")
    @Multipart
    InterfaceC20781b<Object> upload(@Part(Block.BLOCK_TYPE_MEDIA) AbstractC19771z abstractC19771z, @Part("media_data") AbstractC19771z abstractC19771z2, @Part("additional_owners") AbstractC19771z abstractC19771z3);
}
