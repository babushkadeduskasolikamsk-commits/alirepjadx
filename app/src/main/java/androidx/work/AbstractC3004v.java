package androidx.work;

import android.content.Context;

/* renamed from: androidx.work.v */
/* loaded from: classes.dex */
public abstract class AbstractC3004v {

    /* renamed from: a */
    public static final String f10895a = AbstractC2995m.m14049i("WorkerFactory");

    /* renamed from: androidx.work.v$a */
    public class a extends AbstractC3004v {
        @Override // androidx.work.AbstractC3004v
        /* renamed from: a */
        public AbstractC2994l mo14083a(Context context, String str, WorkerParameters workerParameters) {
            return null;
        }
    }

    /* renamed from: c */
    public static AbstractC3004v m14082c() {
        return new a();
    }

    /* renamed from: a */
    public abstract AbstractC2994l mo14083a(Context context, String str, WorkerParameters workerParameters);

    /* renamed from: b */
    public final AbstractC2994l m14084b(Context context, String str, WorkerParameters workerParameters) {
        Class clsAsSubclass;
        AbstractC2994l abstractC2994lMo14083a = mo14083a(context, str, workerParameters);
        if (abstractC2994lMo14083a == null) {
            try {
                clsAsSubclass = Class.forName(str).asSubclass(AbstractC2994l.class);
            } catch (Throwable th2) {
                AbstractC2995m.m14047e().mo14053d(f10895a, "Invalid class: " + str, th2);
                clsAsSubclass = null;
            }
            if (clsAsSubclass != null) {
                try {
                    abstractC2994lMo14083a = (AbstractC2994l) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                } catch (Throwable th3) {
                    AbstractC2995m.m14047e().mo14053d(f10895a, "Could not instantiate " + str, th3);
                }
            }
        }
        if (abstractC2994lMo14083a == null || !abstractC2994lMo14083a.isUsed()) {
            return abstractC2994lMo14083a;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}
