package p009a5;

import android.text.TextUtils;
import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import anet.channel.statist.StatObject;
import anet.channel.util.ALog;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import p315j$.util.concurrent.ConcurrentHashMap;
import p424n5.C19388a;
import p424n5.C19389b;
import p601s5.AbstractC21441n;
import p733x5.AbstractC22916b;
import p775ya.AbstractC23168a;

/* renamed from: a5.b */
/* loaded from: classes3.dex */
public class C0116b implements InterfaceC0117c {

    /* renamed from: a */
    public static boolean f222a = false;

    /* renamed from: b */
    public static Map f223b = new ConcurrentHashMap();

    /* renamed from: c */
    public static Map f224c = new ConcurrentHashMap();

    /* renamed from: d */
    public static Map f225d = new ConcurrentHashMap();

    /* renamed from: e */
    public static Random f226e = new Random();

    /* renamed from: f */
    public static Set f227f = Collections.newSetFromMap(new ConcurrentHashMap());

    public C0116b() {
        try {
            f222a = true;
        } catch (Exception unused) {
            f222a = false;
        }
    }

    @Override // p009a5.InterfaceC0117c
    /* renamed from: a */
    public void mo390a(C19388a c19388a) {
        if (!f222a || c19388a == null || TextUtils.isEmpty(c19388a.f56880e) || TextUtils.isEmpty(c19388a.f56881f)) {
            return;
        }
        if (ALog.m14361g(1)) {
            ALog.m14357c("awcn.DefaultAppMonitor", "commit alarm: " + c19388a, null, new Object[0]);
        }
        if (c19388a.f56876a) {
            AbstractC23168a.d.m73448c(c19388a.f56880e, c19388a.f56881f, AbstractC21441n.m68860i(c19388a.f56877b));
        } else {
            AbstractC23168a.d.m73447b(c19388a.f56880e, c19388a.f56881f, AbstractC21441n.m68860i(c19388a.f56877b), AbstractC21441n.m68860i(c19388a.f56878c), AbstractC21441n.m68860i(c19388a.f56879d));
        }
    }

    @Override // p009a5.InterfaceC0117c
    /* renamed from: b */
    public void mo391b(C19389b c19389b) {
        if (!f222a || c19389b == null || TextUtils.isEmpty(c19389b.f56884c) || TextUtils.isEmpty(c19389b.f56885d)) {
            return;
        }
        if (ALog.m14361g(2)) {
            ALog.m14360f("awcn.DefaultAppMonitor", "commit count: " + c19389b, null, new Object[0]);
        }
        AbstractC23168a.e.m73449a(c19389b.f56884c, c19389b.f56885d, AbstractC21441n.m68860i(c19389b.f56882a), c19389b.f56883b);
    }

    @Override // p009a5.InterfaceC0117c
    /* renamed from: c */
    public void mo392c(StatObject statObject) {
        if (!f222a || statObject == null) {
            return;
        }
        Class<?> cls = statObject.getClass();
        Monitor monitor = (Monitor) cls.getAnnotation(Monitor.class);
        if (monitor == null) {
            return;
        }
        if (!f227f.contains(cls)) {
            m393d(cls);
        }
        if (statObject.beforeCommit()) {
            if (monitor.monitorPoint().equals("network")) {
                int iM72603b = AbstractC22916b.m72603b();
                if (iM72603b > 10000 || iM72603b < 0) {
                    iM72603b = 10000;
                }
                if (iM72603b != 10000 && f226e.nextInt(10000) >= iM72603b) {
                    return;
                }
            }
            try {
                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                List<Field> list = (List) f223b.get(cls);
                HashMap map = ALog.m14361g(1) ? new HashMap() : null;
                if (list != null) {
                    for (Field field : list) {
                        Object obj = field.get(statObject);
                        dimensionValueSetCreate.setValue((String) f225d.get(field), obj == null ? "" : obj.toString());
                    }
                    for (Field field2 : (List) f224c.get(cls)) {
                        double d11 = field2.getDouble(statObject);
                        Double dValueOf = Double.valueOf(d11);
                        measureValueSetCreate.setValue((String) f225d.get(field2), d11);
                        if (map != null) {
                            map.put(f225d.get(field2), dValueOf);
                        }
                    }
                }
                AbstractC23168a.f.m73450a(monitor.module(), monitor.monitorPoint(), dimensionValueSetCreate, measureValueSetCreate);
                if (ALog.m14361g(1)) {
                    ALog.m14357c("awcn.DefaultAppMonitor", "commit stat: " + monitor.monitorPoint(), null, "\nDimensions", dimensionValueSetCreate.getMap().toString(), "\nMeasures", map.toString());
                }
            } catch (Throwable th2) {
                ALog.m14358d("awcn.DefaultAppMonitor", "commit monitor point failed", null, th2, new Object[0]);
            }
        }
    }

    /* renamed from: d */
    public synchronized void m393d(Class cls) {
        if (cls != null) {
            try {
                if (f222a) {
                    try {
                    } catch (Exception e11) {
                        ALog.m14358d("awcn.DefaultAppMonitor", "register fail", null, e11, new Object[0]);
                    }
                    if (f227f.contains(cls)) {
                        return;
                    }
                    Monitor monitor = (Monitor) cls.getAnnotation(Monitor.class);
                    if (monitor == null) {
                        return;
                    }
                    Field[] fields = cls.getFields();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    DimensionSet dimensionSetCreate = DimensionSet.create();
                    MeasureSet measureSetCreate = MeasureSet.create();
                    for (Field field : fields) {
                        Dimension dimension = (Dimension) field.getAnnotation(Dimension.class);
                        if (dimension != null) {
                            field.setAccessible(true);
                            arrayList.add(field);
                            String name = dimension.name().equals("") ? field.getName() : dimension.name();
                            f225d.put(field, name);
                            dimensionSetCreate.addDimension(name);
                        } else {
                            Measure measure = (Measure) field.getAnnotation(Measure.class);
                            if (measure != null) {
                                field.setAccessible(true);
                                arrayList2.add(field);
                                String name2 = measure.name().equals("") ? field.getName() : measure.name();
                                f225d.put(field, name2);
                                if (measure.max() != Double.MAX_VALUE) {
                                    measureSetCreate.addMeasure(new com.alibaba.mtl.appmonitor.model.Measure(name2, Double.valueOf(measure.constantValue()), Double.valueOf(measure.min()), Double.valueOf(measure.max())));
                                } else {
                                    measureSetCreate.addMeasure(name2);
                                }
                            }
                        }
                    }
                    f223b.put(cls, arrayList);
                    f224c.put(cls, arrayList2);
                    AbstractC23168a.m73440f(monitor.module(), monitor.monitorPoint(), measureSetCreate, dimensionSetCreate);
                    f227f.add(cls);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
