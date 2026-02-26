package anet.channel.strategy;

import anet.channel.strategy.AbstractC3054j;
import anet.channel.strategy.utils.SerialLruCache;
import anet.channel.util.ALog;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import p508q5.AbstractC20367b;

/* loaded from: classes.dex */
class StrategyList implements Serializable {
    private static final String TAG = "awcn.StrategyList";
    private static final long serialVersionUID = -258058881561327174L;
    private boolean containsStaticIp;
    private transient Comparator<IPConnStrategy> defaultComparator;
    private Map<Integer, ConnHistoryItem> historyItemMap;
    private List<IPConnStrategy> ipStrategyList;

    /* renamed from: anet.channel.strategy.StrategyList$a */
    /* loaded from: classes3.dex */
    public class C3041a implements InterfaceC3043c {

        /* renamed from: a */
        public final /* synthetic */ AbstractC3054j.a f11106a;

        /* renamed from: b */
        public final /* synthetic */ String f11107b;

        /* renamed from: c */
        public final /* synthetic */ ConnProtocol f11108c;

        public C3041a(AbstractC3054j.a aVar, String str, ConnProtocol connProtocol) {
            this.f11106a = aVar;
            this.f11107b = str;
            this.f11108c = connProtocol;
        }

        @Override // anet.channel.strategy.StrategyList.InterfaceC3043c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(IPConnStrategy iPConnStrategy) {
            return iPConnStrategy.getPort() == this.f11106a.f11130a && iPConnStrategy.getIp().equals(this.f11107b) && iPConnStrategy.protocol.equals(this.f11108c);
        }
    }

    /* renamed from: anet.channel.strategy.StrategyList$b */
    /* loaded from: classes3.dex */
    public class C3042b implements Comparator {
        public C3042b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(IPConnStrategy iPConnStrategy, IPConnStrategy iPConnStrategy2) {
            int i11;
            int i12;
            ConnHistoryItem connHistoryItem = (ConnHistoryItem) StrategyList.this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
            ConnHistoryItem connHistoryItem2 = (ConnHistoryItem) StrategyList.this.historyItemMap.get(Integer.valueOf(iPConnStrategy2.getUniqueId()));
            int iCountFail = connHistoryItem.countFail();
            int iCountFail2 = connHistoryItem2.countFail();
            if (iCountFail != iCountFail2) {
                return iCountFail - iCountFail2;
            }
            if (iPConnStrategy.ipType != iPConnStrategy2.ipType) {
                i11 = iPConnStrategy.ipType;
                i12 = iPConnStrategy2.ipType;
            } else {
                i11 = iPConnStrategy.protocol.isHttp;
                i12 = iPConnStrategy2.protocol.isHttp;
            }
            return i11 - i12;
        }
    }

    /* renamed from: anet.channel.strategy.StrategyList$c */
    /* loaded from: classes3.dex */
    public interface InterfaceC3043c {
        boolean apply(Object obj);
    }

    public StrategyList() {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.defaultComparator = null;
    }

    private static <T> int find(Collection<T> collection, InterfaceC3043c interfaceC3043c) {
        if (collection == null) {
            return -1;
        }
        Iterator<T> it = collection.iterator();
        int i11 = 0;
        while (it.hasNext() && !interfaceC3043c.apply(it.next())) {
            i11++;
        }
        if (i11 == collection.size()) {
            return -1;
        }
        return i11;
    }

    private Comparator getDefaultComparator() {
        if (this.defaultComparator == null) {
            this.defaultComparator = new C3042b();
        }
        return this.defaultComparator;
    }

    private void handleUpdate(String str, int i11, AbstractC3054j.a aVar) {
        int iFind = find(this.ipStrategyList, new C3041a(aVar, str, ConnProtocol.valueOf(aVar)));
        if (iFind != -1) {
            IPConnStrategy iPConnStrategy = this.ipStrategyList.get(iFind);
            iPConnStrategy.cto = aVar.f11132c;
            iPConnStrategy.rto = aVar.f11133d;
            iPConnStrategy.heartbeat = aVar.f11135f;
            iPConnStrategy.ipType = i11;
            iPConnStrategy.ipSource = 0;
            iPConnStrategy.isToRemove = false;
            return;
        }
        IPConnStrategy iPConnStrategyCreate = IPConnStrategy.create(str, aVar);
        if (iPConnStrategyCreate != null) {
            iPConnStrategyCreate.ipType = i11;
            iPConnStrategyCreate.ipSource = 0;
            if (!this.historyItemMap.containsKey(Integer.valueOf(iPConnStrategyCreate.getUniqueId()))) {
                this.historyItemMap.put(Integer.valueOf(iPConnStrategyCreate.getUniqueId()), new ConnHistoryItem());
            }
            this.ipStrategyList.add(iPConnStrategyCreate);
        }
    }

    public void checkInit() {
        if (this.ipStrategyList == null) {
            this.ipStrategyList = new ArrayList();
        }
        if (this.historyItemMap == null) {
            this.historyItemMap = new SerialLruCache(40);
        }
        Iterator<Map.Entry<Integer, ConnHistoryItem>> it = this.historyItemMap.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().isExpire()) {
                it.remove();
            }
        }
        for (IPConnStrategy iPConnStrategy : this.ipStrategyList) {
            if (!this.historyItemMap.containsKey(Integer.valueOf(iPConnStrategy.getUniqueId()))) {
                this.historyItemMap.put(Integer.valueOf(iPConnStrategy.getUniqueId()), new ConnHistoryItem());
            }
        }
        Collections.sort(this.ipStrategyList, getDefaultComparator());
    }

    public List<InterfaceC3046b> getStrategyList() {
        if (this.ipStrategyList.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        LinkedList linkedList = null;
        for (IPConnStrategy iPConnStrategy : this.ipStrategyList) {
            ConnHistoryItem connHistoryItem = this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
            if (connHistoryItem == null || !connHistoryItem.shouldBan()) {
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                linkedList.add(iPConnStrategy);
            } else {
                ALog.m14360f(TAG, "strategy ban!", null, "strategy", iPConnStrategy);
            }
        }
        return linkedList == null ? Collections.EMPTY_LIST : linkedList;
    }

    public void notifyConnEvent(InterfaceC3046b interfaceC3046b, C3045a c3045a) {
        if (!(interfaceC3046b instanceof IPConnStrategy) || this.ipStrategyList.indexOf(interfaceC3046b) == -1) {
            return;
        }
        this.historyItemMap.get(Integer.valueOf(((IPConnStrategy) interfaceC3046b).getUniqueId())).update(c3045a.f11111a);
        Collections.sort(this.ipStrategyList, this.defaultComparator);
    }

    public boolean shouldRefresh() {
        boolean z11 = true;
        boolean z12 = true;
        for (IPConnStrategy iPConnStrategy : this.ipStrategyList) {
            if (!this.historyItemMap.get(Integer.valueOf(iPConnStrategy.getUniqueId())).latestFail()) {
                if (iPConnStrategy.ipType == 0) {
                    z11 = false;
                }
                z12 = false;
            }
        }
        return (this.containsStaticIp && z11) || z12;
    }

    public String toString() {
        return this.ipStrategyList.toString();
    }

    public void update(AbstractC3054j.b bVar) {
        Iterator<IPConnStrategy> it = this.ipStrategyList.iterator();
        while (it.hasNext()) {
            it.next().isToRemove = true;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < bVar.f11145h.length; i12++) {
            int i13 = 0;
            while (true) {
                String[] strArr = bVar.f11143f;
                if (i13 >= strArr.length) {
                    break;
                }
                handleUpdate(strArr[i13], 1, bVar.f11145h[i12]);
                i13++;
            }
            if (bVar.f11144g != null) {
                this.containsStaticIp = true;
                int i14 = 0;
                while (true) {
                    String[] strArr2 = bVar.f11144g;
                    if (i14 < strArr2.length) {
                        handleUpdate(strArr2[i14], 0, bVar.f11145h[i12]);
                        i14++;
                    }
                }
            } else {
                this.containsStaticIp = false;
            }
        }
        if (bVar.f11146i != null) {
            while (true) {
                AbstractC3054j.e[] eVarArr = bVar.f11146i;
                if (i11 >= eVarArr.length) {
                    break;
                }
                AbstractC3054j.e eVar = eVarArr[i11];
                String str = eVar.f11160a;
                handleUpdate(str, AbstractC20367b.m65193a(str) ? -1 : 1, eVar.f11161b);
                i11++;
            }
        }
        ListIterator<IPConnStrategy> listIterator = this.ipStrategyList.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().isToRemove) {
                listIterator.remove();
            }
        }
        Collections.sort(this.ipStrategyList, getDefaultComparator());
    }

    public StrategyList(List<IPConnStrategy> list) {
        this.ipStrategyList = new ArrayList();
        this.historyItemMap = new SerialLruCache(40);
        this.containsStaticIp = false;
        this.defaultComparator = null;
        this.ipStrategyList = list;
    }
}
