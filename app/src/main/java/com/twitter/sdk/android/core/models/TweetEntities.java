package com.twitter.sdk.android.core.models;

import com.aliexpress.module.productdesc.service.pojo.Block;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes5.dex */
public class TweetEntities {

    /* renamed from: a */
    public static final TweetEntities f38685a = new TweetEntities(null, null, null, null, null);

    @SerializedName("hashtags")
    public final List<HashtagEntity> hashtags;

    @SerializedName(Block.BLOCK_TYPE_MEDIA)
    public final List<MediaEntity> media;

    @SerializedName("symbols")
    public final List<SymbolEntity> symbols;

    @SerializedName("urls")
    public final List<UrlEntity> urls;

    @SerializedName("user_mentions")
    public final List<MentionEntity> userMentions;

    private TweetEntities() {
        this(null, null, null, null, null);
    }

    public TweetEntities(List<UrlEntity> list, List<MentionEntity> list2, List<MediaEntity> list3, List<HashtagEntity> list4, List<SymbolEntity> list5) {
        this.urls = AbstractC13048b.m46771a(list);
        this.userMentions = AbstractC13048b.m46771a(list2);
        this.media = AbstractC13048b.m46771a(list3);
        this.hashtags = AbstractC13048b.m46771a(list4);
        this.symbols = AbstractC13048b.m46771a(list5);
    }
}
