package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.p305io.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: io.appmetrica.analytics.impl.a7 */
/* loaded from: classes6.dex */
public final class C16124a7 {

    /* renamed from: a */
    public final InterfaceC15716J6 f47285a;

    /* renamed from: b */
    public final List f47286b;

    /* renamed from: c */
    public final boolean f47287c;

    public C16124a7(InterfaceC15716J6 interfaceC15716J6, ArrayList arrayList, boolean z11) {
        this.f47285a = interfaceC15716J6;
        this.f47286b = arrayList;
        this.f47287c = z11;
    }

    /* renamed from: a */
    public final String m54553a(Context context, InterfaceC16051X6 interfaceC16051X6) {
        File parentFile;
        try {
            File fileMo53920a = this.f47285a.mo53920a(context, interfaceC16051X6.mo53726b());
            if (!fileMo53920a.exists() && (parentFile = fileMo53920a.getParentFile()) != null && (parentFile.exists() || parentFile.mkdirs())) {
                m54554a(context, interfaceC16051X6.mo53725a(), fileMo53920a);
            }
            return fileMo53920a.getPath();
        } catch (Throwable unused) {
            return interfaceC16051X6.mo53726b();
        }
    }

    /* renamed from: a */
    public final void m54554a(Context context, String str, File file) {
        List list = this.f47286b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File fileMo53920a = ((InterfaceC15716J6) it.next()).mo53920a(context, str);
            if (fileMo53920a.exists()) {
                try {
                    if (this.f47287c) {
                        FileUtils.copyToNullable(fileMo53920a, file);
                    } else {
                        FileUtils.move(fileMo53920a, file);
                    }
                    String path = fileMo53920a.getPath();
                    String path2 = file.getPath();
                    for (String str2 : CollectionsKt.listOf((Object[]) new String[]{"-journal", "-shm", "-wal"})) {
                        File file2 = new File(path + str2);
                        File file3 = new File(path2 + str2);
                        if (this.f47287c) {
                            FileUtils.copyToNullable(file2, file3);
                        } else {
                            FileUtils.move(file2, file3);
                        }
                    }
                    return;
                } catch (Throwable unused) {
                }
            }
        }
    }
}
