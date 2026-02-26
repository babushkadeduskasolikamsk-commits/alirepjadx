package androidx.datastore.preferences.core;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okio.C19778c0;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m57991d2 = {"<anonymous>", "Ljava/io/File;", "invoke"}, m57992k = 3, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
final class PreferenceDataStoreFactory$createWithPath$1 extends Lambda implements Function0<File> {
    final /* synthetic */ Function0<C19778c0> $produceFile;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferenceDataStoreFactory$createWithPath$1(Function0<C19778c0> function0) {
        super(0);
        this.$produceFile = function0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final File invoke() {
        return this.$produceFile.invoke().toFile();
    }
}
