package p315j$.time.zone;

import java.security.AccessController;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;
import p315j$.util.Objects;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.zone.h */
/* loaded from: classes2.dex */
public final class C17022h {

    /* renamed from: b */
    public static final CopyOnWriteArrayList f49705b;

    /* renamed from: c */
    public static final ConcurrentHashMap f49706c;

    /* renamed from: d */
    public static volatile Set f49707d;

    /* renamed from: a */
    public final Set f49708a;

    static {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        f49705b = copyOnWriteArrayList;
        f49706c = new ConcurrentHashMap(512, 0.75f, 2);
        ArrayList arrayList = new ArrayList();
        AccessController.doPrivileged(new C17021g(arrayList));
        copyOnWriteArrayList.addAll(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static ZoneRules m56270a(String str) {
        Objects.requireNonNull(str, "zoneId");
        ConcurrentHashMap concurrentHashMap = f49706c;
        C17022h c17022h = (C17022h) concurrentHashMap.get(str);
        if (c17022h == null) {
            if (concurrentHashMap.isEmpty()) {
                throw new C17020f("No time-zone data files registered");
            }
            throw new C17020f("Unknown time-zone ID: " + str);
        }
        if (c17022h.f49708a.contains(str)) {
            return new ZoneRules(TimeZone.getTimeZone(str));
        }
        throw new C17020f("Not a built-in time zone: " + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void m56271b(C17022h c17022h) {
        Objects.requireNonNull(c17022h, "provider");
        synchronized (C17022h.class) {
            try {
                for (String str : c17022h.f49708a) {
                    Objects.requireNonNull(str, "zoneId");
                    if (((C17022h) f49706c.putIfAbsent(str, c17022h)) != null) {
                        throw new C17020f("Unable to register zone as one already registered with that ID: " + str + ", currently loading from provider: " + c17022h);
                    }
                }
                f49707d = Collections.unmodifiableSet(new HashSet(f49706c.keySet()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        f49705b.add(c17022h);
    }

    public C17022h() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : TimeZone.getAvailableIDs()) {
            linkedHashSet.add(str);
        }
        this.f49708a = Collections.unmodifiableSet(linkedHashSet);
    }
}
