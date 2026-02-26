package com.google.gson.internal;

import android.support.v4.media.AbstractC0272a;
import com.google.gson.ReflectionAccessFilter$FilterResult;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.gson.internal.h */
/* loaded from: classes.dex */
public abstract class AbstractC12437h {

    /* renamed from: com.google.gson.internal.h$b */
    /* loaded from: classes5.dex */
    public static abstract class b {

        /* renamed from: a */
        public static final b f37385a;

        /* renamed from: com.google.gson.internal.h$b$a */
        public class a extends b {

            /* renamed from: b */
            public final /* synthetic */ Method f37386b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Method method) {
                super();
                this.f37386b = method;
            }

            @Override // com.google.gson.internal.AbstractC12437h.b
            /* renamed from: a */
            public boolean mo44829a(AccessibleObject accessibleObject, Object obj) {
                try {
                    return ((Boolean) this.f37386b.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e11) {
                    throw new RuntimeException("Failed invoking canAccess", e11);
                }
            }
        }

        /* renamed from: com.google.gson.internal.h$b$b, reason: collision with other inner class name */
        public class C23699b extends b {
            public C23699b() {
                super();
            }

            @Override // com.google.gson.internal.AbstractC12437h.b
            /* renamed from: a */
            public boolean mo44829a(AccessibleObject accessibleObject, Object obj) {
                return true;
            }
        }

        static {
            b aVar;
            if (AbstractC12432c.m44820d()) {
                try {
                    aVar = new a(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
                } catch (NoSuchMethodException unused) {
                }
            } else {
                aVar = null;
            }
            if (aVar == null) {
                aVar = new C23699b();
            }
            f37385a = aVar;
        }

        public b() {
        }

        /* renamed from: a */
        public abstract boolean mo44829a(AccessibleObject accessibleObject, Object obj);
    }

    /* renamed from: a */
    public static boolean m44827a(AccessibleObject accessibleObject, Object obj) {
        return b.f37385a.mo44829a(accessibleObject, obj);
    }

    /* renamed from: b */
    public static ReflectionAccessFilter$FilterResult m44828b(List list, Class cls) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return ReflectionAccessFilter$FilterResult.ALLOW;
        }
        AbstractC0272a.m854a(it.next());
        throw null;
    }
}
