package com.p130vk.sdk.api;

import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m57991d2 = {"<anonymous>", "", "T", "it", "Lcom/vk/dto/common/id/UserId;", "invoke"}, m57992k = 3, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
final class NewApiRequest$addParam$1 extends Lambda implements Function1<UserId, CharSequence> {
    final /* synthetic */ long $max;
    final /* synthetic */ long $min;
    final /* synthetic */ String $name;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewApiRequest$addParam$1(long j11, long j12, String str) {
        super(1);
        this.$min = j11;
        this.$max = j12;
        this.$name = str;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final CharSequence invoke(@NotNull UserId it) {
        Intrinsics.checkNotNullParameter(it, "it");
        long value = it.getValue();
        if (this.$min <= value && value <= this.$max) {
            return String.valueOf(it.getValue());
        }
        throw new IllegalArgumentException("Param " + this.$name + " not in " + this.$min + ".." + this.$max);
    }
}
