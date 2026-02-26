package io.appmetrica.analytics.appsetid.internal;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Task;
import i10.InterfaceC15260e;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdScope;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\n"}, m57991d2 = {"Lio/appmetrica/analytics/appsetid/internal/AppSetIdRetriever;", "Lio/appmetrica/analytics/appsetid/internal/IAppSetIdRetriever;", "Landroid/content/Context;", "context", "Lio/appmetrica/analytics/appsetid/internal/AppSetIdListener;", "listener", "", "retrieveAppSetId", "<init>", "()V", "appsetid_release"}, m57992k = 1, m57993mv = {1, 6, 0})
/* loaded from: classes5.dex */
public final class AppSetIdRetriever implements IAppSetIdRetriever {

    /* renamed from: a */
    private final Object f45607a = new Object();

    /* renamed from: b */
    private final ArrayList f45608b = new ArrayList();

    public static final AppSetIdScope access$convertScope(AppSetIdRetriever appSetIdRetriever, int i11) {
        appSetIdRetriever.getClass();
        return i11 != 1 ? i11 != 2 ? AppSetIdScope.UNKNOWN : AppSetIdScope.DEVELOPER : AppSetIdScope.APP;
    }

    @Override // io.appmetrica.analytics.appsetid.internal.IAppSetIdRetriever
    public void retrieveAppSetId(@NotNull Context context, @NotNull final AppSetIdListener listener) throws Throwable {
        Task taskMo34355g = AppSet.m33832a(context).mo34355g();
        InterfaceC15260e interfaceC15260e = new InterfaceC15260e() { // from class: io.appmetrica.analytics.appsetid.internal.AppSetIdRetriever$retrieveAppSetId$onCompleteListener$1
            @Override // i10.InterfaceC15260e
            public void onComplete(@NotNull Task completedTask) {
                Object obj = this.f45609a.f45607a;
                AppSetIdRetriever appSetIdRetriever = this.f45609a;
                synchronized (obj) {
                    appSetIdRetriever.f45608b.remove(this);
                }
                if (completedTask.mo37733q()) {
                    listener.onAppSetIdRetrieved(((AppSetIdInfo) completedTask.mo37729m()).m33833a(), AppSetIdRetriever.access$convertScope(this.f45609a, ((AppSetIdInfo) completedTask.mo37729m()).m33834b()));
                } else {
                    listener.onFailure(completedTask.mo37728l());
                }
            }
        };
        synchronized (this.f45607a) {
            this.f45608b.add(interfaceC15260e);
        }
        taskMo34355g.mo37719c(interfaceC15260e);
    }
}
