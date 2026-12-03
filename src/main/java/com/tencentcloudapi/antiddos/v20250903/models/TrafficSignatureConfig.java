/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.antiddos.v20250903.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TrafficSignatureConfig extends AbstractModel {

    /**
    * <p>Switch for traffic signature configuration.</p>
    */
    @SerializedName("Switch")
    @Expose
    private String Switch;

    /**
    * <p>Traffic signature key.</p>
    */
    @SerializedName("TrafficSignatureKeys")
    @Expose
    private String [] TrafficSignatureKeys;

    /**
    * <p>Port range for UDP protocol verification. Multiple ports or port ranges are supported.</p>
    */
    @SerializedName("UdpCheckPortRanges")
    @Expose
    private PortRange [] UdpCheckPortRanges;

    /**
    * <p>Port range for TCP protocol verification. Multiple ports or port ranges are supported.</p>
    */
    @SerializedName("TcpCheckPortRanges")
    @Expose
    private PortRange [] TcpCheckPortRanges;

    /**
    * <p>Start offset of the signature in the packet payload for the UDP protocol. The offset ranges from 0 to 100 bytes. Default value: 0.</p>
    */
    @SerializedName("UdpTrafficSignatureOffset")
    @Expose
    private Long UdpTrafficSignatureOffset;

    /**
    * <p>Start offset of the signature in the packet payload for the TCP protocol. The offset ranges from 0 to 100 bytes. Default value: 0.</p>
    */
    @SerializedName("TcpTrafficSignatureOffset")
    @Expose
    private Long TcpTrafficSignatureOffset;

    /**
     * Get <p>Switch for traffic signature configuration.</p> 
     * @return Switch <p>Switch for traffic signature configuration.</p>
     */
    public String getSwitch() {
        return this.Switch;
    }

    /**
     * Set <p>Switch for traffic signature configuration.</p>
     * @param Switch <p>Switch for traffic signature configuration.</p>
     */
    public void setSwitch(String Switch) {
        this.Switch = Switch;
    }

    /**
     * Get <p>Traffic signature key.</p> 
     * @return TrafficSignatureKeys <p>Traffic signature key.</p>
     */
    public String [] getTrafficSignatureKeys() {
        return this.TrafficSignatureKeys;
    }

    /**
     * Set <p>Traffic signature key.</p>
     * @param TrafficSignatureKeys <p>Traffic signature key.</p>
     */
    public void setTrafficSignatureKeys(String [] TrafficSignatureKeys) {
        this.TrafficSignatureKeys = TrafficSignatureKeys;
    }

    /**
     * Get <p>Port range for UDP protocol verification. Multiple ports or port ranges are supported.</p> 
     * @return UdpCheckPortRanges <p>Port range for UDP protocol verification. Multiple ports or port ranges are supported.</p>
     */
    public PortRange [] getUdpCheckPortRanges() {
        return this.UdpCheckPortRanges;
    }

    /**
     * Set <p>Port range for UDP protocol verification. Multiple ports or port ranges are supported.</p>
     * @param UdpCheckPortRanges <p>Port range for UDP protocol verification. Multiple ports or port ranges are supported.</p>
     */
    public void setUdpCheckPortRanges(PortRange [] UdpCheckPortRanges) {
        this.UdpCheckPortRanges = UdpCheckPortRanges;
    }

    /**
     * Get <p>Port range for TCP protocol verification. Multiple ports or port ranges are supported.</p> 
     * @return TcpCheckPortRanges <p>Port range for TCP protocol verification. Multiple ports or port ranges are supported.</p>
     */
    public PortRange [] getTcpCheckPortRanges() {
        return this.TcpCheckPortRanges;
    }

    /**
     * Set <p>Port range for TCP protocol verification. Multiple ports or port ranges are supported.</p>
     * @param TcpCheckPortRanges <p>Port range for TCP protocol verification. Multiple ports or port ranges are supported.</p>
     */
    public void setTcpCheckPortRanges(PortRange [] TcpCheckPortRanges) {
        this.TcpCheckPortRanges = TcpCheckPortRanges;
    }

    /**
     * Get <p>Start offset of the signature in the packet payload for the UDP protocol. The offset ranges from 0 to 100 bytes. Default value: 0.</p> 
     * @return UdpTrafficSignatureOffset <p>Start offset of the signature in the packet payload for the UDP protocol. The offset ranges from 0 to 100 bytes. Default value: 0.</p>
     */
    public Long getUdpTrafficSignatureOffset() {
        return this.UdpTrafficSignatureOffset;
    }

    /**
     * Set <p>Start offset of the signature in the packet payload for the UDP protocol. The offset ranges from 0 to 100 bytes. Default value: 0.</p>
     * @param UdpTrafficSignatureOffset <p>Start offset of the signature in the packet payload for the UDP protocol. The offset ranges from 0 to 100 bytes. Default value: 0.</p>
     */
    public void setUdpTrafficSignatureOffset(Long UdpTrafficSignatureOffset) {
        this.UdpTrafficSignatureOffset = UdpTrafficSignatureOffset;
    }

    /**
     * Get <p>Start offset of the signature in the packet payload for the TCP protocol. The offset ranges from 0 to 100 bytes. Default value: 0.</p> 
     * @return TcpTrafficSignatureOffset <p>Start offset of the signature in the packet payload for the TCP protocol. The offset ranges from 0 to 100 bytes. Default value: 0.</p>
     */
    public Long getTcpTrafficSignatureOffset() {
        return this.TcpTrafficSignatureOffset;
    }

    /**
     * Set <p>Start offset of the signature in the packet payload for the TCP protocol. The offset ranges from 0 to 100 bytes. Default value: 0.</p>
     * @param TcpTrafficSignatureOffset <p>Start offset of the signature in the packet payload for the TCP protocol. The offset ranges from 0 to 100 bytes. Default value: 0.</p>
     */
    public void setTcpTrafficSignatureOffset(Long TcpTrafficSignatureOffset) {
        this.TcpTrafficSignatureOffset = TcpTrafficSignatureOffset;
    }

    public TrafficSignatureConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TrafficSignatureConfig(TrafficSignatureConfig source) {
        if (source.Switch != null) {
            this.Switch = new String(source.Switch);
        }
        if (source.TrafficSignatureKeys != null) {
            this.TrafficSignatureKeys = new String[source.TrafficSignatureKeys.length];
            for (int i = 0; i < source.TrafficSignatureKeys.length; i++) {
                this.TrafficSignatureKeys[i] = new String(source.TrafficSignatureKeys[i]);
            }
        }
        if (source.UdpCheckPortRanges != null) {
            this.UdpCheckPortRanges = new PortRange[source.UdpCheckPortRanges.length];
            for (int i = 0; i < source.UdpCheckPortRanges.length; i++) {
                this.UdpCheckPortRanges[i] = new PortRange(source.UdpCheckPortRanges[i]);
            }
        }
        if (source.TcpCheckPortRanges != null) {
            this.TcpCheckPortRanges = new PortRange[source.TcpCheckPortRanges.length];
            for (int i = 0; i < source.TcpCheckPortRanges.length; i++) {
                this.TcpCheckPortRanges[i] = new PortRange(source.TcpCheckPortRanges[i]);
            }
        }
        if (source.UdpTrafficSignatureOffset != null) {
            this.UdpTrafficSignatureOffset = new Long(source.UdpTrafficSignatureOffset);
        }
        if (source.TcpTrafficSignatureOffset != null) {
            this.TcpTrafficSignatureOffset = new Long(source.TcpTrafficSignatureOffset);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Switch", this.Switch);
        this.setParamArraySimple(map, prefix + "TrafficSignatureKeys.", this.TrafficSignatureKeys);
        this.setParamArrayObj(map, prefix + "UdpCheckPortRanges.", this.UdpCheckPortRanges);
        this.setParamArrayObj(map, prefix + "TcpCheckPortRanges.", this.TcpCheckPortRanges);
        this.setParamSimple(map, prefix + "UdpTrafficSignatureOffset", this.UdpTrafficSignatureOffset);
        this.setParamSimple(map, prefix + "TcpTrafficSignatureOffset", this.TcpTrafficSignatureOffset);

    }
}

