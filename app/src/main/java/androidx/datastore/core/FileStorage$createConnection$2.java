package androidx.datastore.core;

import androidx.datastore.core.AbstractC1760i;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(m57990d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m57991d2 = {"<anonymous>", "", "T", "invoke"}, m57992k = 3, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes.dex */
final class FileStorage$createConnection$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ File $file;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileStorage$createConnection$2(File file) {
        super(0);
        this.$file = file;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AbstractC1760i.a aVar = AbstractC1760i.f6572a;
        Object objM8006b = aVar.m8006b();
        File file = this.$file;
        synchronized (objM8006b) {
            aVar.m8005a().remove(file.getAbsolutePath());
            Unit unit = Unit.INSTANCE;
        }
    }
}
