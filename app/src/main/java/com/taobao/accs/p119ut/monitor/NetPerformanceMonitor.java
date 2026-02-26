package com.taobao.accs.p119ut.monitor;

import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.BaseMonitor;

@Monitor(module = "accs", monitorPoint = "netperformance")
/* loaded from: classes5.dex */
public class NetPerformanceMonitor extends BaseMonitor {

    @Dimension
    public int accs_sdk_version;

    @Dimension
    public int accs_type;
    public String data_id;
    public String device_id;
    private long enter_queue_date;

    @Dimension
    public int error_code;

    @Dimension
    public String fail_reasons;

    @Dimension
    public String host;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long in_queue_time;
    private long receive_ack_date;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long receive_to_call_back_time;

    @Dimension
    public String ret;

    @Dimension
    public int retry_times;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long send_to_receive_time;

    @Dimension
    public String service_id = "none";
    private long start_send_date;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long start_to_enter_queue_time;
    public long take_date;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long talk_to_send_time;
    private long to_bz_date;
    public long to_tnet_date;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long total_time;

    private long computeTime(long j11, long j12) {
        if (j11 <= 0 || j12 <= 0) {
            return 0L;
        }
        return j12 - j11;
    }

    @Override // com.taobao.accs.utl.BaseMonitor, anet.channel.statist.StatObject
    public boolean beforeCommit() {
        this.accs_sdk_version = Constants.SDK_VERSION_CODE;
        this.total_time = computeTime(this.start_send_date, this.to_bz_date);
        this.start_to_enter_queue_time = computeTime(this.start_send_date, this.enter_queue_date);
        this.in_queue_time = computeTime(this.enter_queue_date, this.take_date);
        this.talk_to_send_time = computeTime(this.take_date, this.to_tnet_date);
        this.send_to_receive_time = computeTime(this.to_tnet_date, this.receive_ack_date);
        this.receive_to_call_back_time = computeTime(this.receive_ack_date, this.to_bz_date);
        return super.beforeCommit();
    }

    public void onEnterQueueData() {
        this.enter_queue_date = System.currentTimeMillis();
    }

    public void onRecAck() {
        this.receive_ack_date = System.currentTimeMillis();
    }

    public void onSend() {
        this.start_send_date = System.currentTimeMillis();
    }

    public void onSendData() {
        this.to_tnet_date = System.currentTimeMillis();
    }

    public void onTakeFromQueue() {
        this.take_date = System.currentTimeMillis();
    }

    public void onToBizDate() {
        this.to_bz_date = System.currentTimeMillis();
    }

    public void setConnType(int i11) {
        this.accs_type = i11;
    }

    public void setDataId(String str) {
        this.data_id = str;
    }

    public void setDeviceId(String str) {
        this.device_id = str;
    }

    public void setFailReason(String str) {
        this.fail_reasons = str;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setRet(boolean z11) {
        this.ret = z11 ? "y" : "n";
    }

    public void setServiceId(String str) {
        this.service_id = str;
    }

    public void setFailReason(int i11) {
        this.error_code = i11;
        if (i11 == -4) {
            setFailReason("msg too large");
            return;
        }
        if (i11 == -3) {
            setFailReason("service not available");
            return;
        }
        if (i11 == -2) {
            setFailReason("param error");
            return;
        }
        if (i11 == -1) {
            setFailReason("network fail");
        } else if (i11 != 200) {
            if (i11 != 300) {
                setFailReason(String.valueOf(i11));
            } else {
                setFailReason("app not bind");
            }
        }
    }
}
