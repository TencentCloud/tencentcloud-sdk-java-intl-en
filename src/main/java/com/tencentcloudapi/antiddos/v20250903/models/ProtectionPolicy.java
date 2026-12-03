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

public class ProtectionPolicy extends AbstractModel {

    /**
    * <p>Default protection configuration.</p>
    */
    @SerializedName("DefaultProtection")
    @Expose
    private DefaultProtectionConfig DefaultProtection;

    /**
    * <p>List of IP allowlist and blocklist rules.</p>
    */
    @SerializedName("IPACLRules")
    @Expose
    private IPACLRules IPACLRules;

    /**
    * <p>List of port filtering rules.</p>
    */
    @SerializedName("PortACLRules")
    @Expose
    private PortACLRules PortACLRules;

    /**
    * <p>List of rate limiting rules.</p>
    */
    @SerializedName("SpeedLimitRules")
    @Expose
    private SpeedLimitRules SpeedLimitRules;

    /**
    * <p>List of packet feature filtering rules.</p>
    */
    @SerializedName("PacketFilterRules")
    @Expose
    private PacketFilterRules PacketFilterRules;

    /**
    * <p>Region blocking configuration.</p>
    */
    @SerializedName("GeoBlocking")
    @Expose
    private GeoBlockingConfig GeoBlocking;

    /**
    * <p>Protocol blocking configuration.</p>
    */
    @SerializedName("ProtocolBlocking")
    @Expose
    private ProtocolBlockingConfig ProtocolBlocking;

    /**
    * <p>Connection attack protection configuration.</p>
    */
    @SerializedName("ConnectionProtection")
    @Expose
    private ConnectionProtectionConfig ConnectionProtection;

    /**
    * <p>Traffic signature configuration.</p>
    */
    @SerializedName("TrafficSignature")
    @Expose
    private TrafficSignatureConfig TrafficSignature;

    /**
     * Get <p>Default protection configuration.</p> 
     * @return DefaultProtection <p>Default protection configuration.</p>
     */
    public DefaultProtectionConfig getDefaultProtection() {
        return this.DefaultProtection;
    }

    /**
     * Set <p>Default protection configuration.</p>
     * @param DefaultProtection <p>Default protection configuration.</p>
     */
    public void setDefaultProtection(DefaultProtectionConfig DefaultProtection) {
        this.DefaultProtection = DefaultProtection;
    }

    /**
     * Get <p>List of IP allowlist and blocklist rules.</p> 
     * @return IPACLRules <p>List of IP allowlist and blocklist rules.</p>
     */
    public IPACLRules getIPACLRules() {
        return this.IPACLRules;
    }

    /**
     * Set <p>List of IP allowlist and blocklist rules.</p>
     * @param IPACLRules <p>List of IP allowlist and blocklist rules.</p>
     */
    public void setIPACLRules(IPACLRules IPACLRules) {
        this.IPACLRules = IPACLRules;
    }

    /**
     * Get <p>List of port filtering rules.</p> 
     * @return PortACLRules <p>List of port filtering rules.</p>
     */
    public PortACLRules getPortACLRules() {
        return this.PortACLRules;
    }

    /**
     * Set <p>List of port filtering rules.</p>
     * @param PortACLRules <p>List of port filtering rules.</p>
     */
    public void setPortACLRules(PortACLRules PortACLRules) {
        this.PortACLRules = PortACLRules;
    }

    /**
     * Get <p>List of rate limiting rules.</p> 
     * @return SpeedLimitRules <p>List of rate limiting rules.</p>
     */
    public SpeedLimitRules getSpeedLimitRules() {
        return this.SpeedLimitRules;
    }

    /**
     * Set <p>List of rate limiting rules.</p>
     * @param SpeedLimitRules <p>List of rate limiting rules.</p>
     */
    public void setSpeedLimitRules(SpeedLimitRules SpeedLimitRules) {
        this.SpeedLimitRules = SpeedLimitRules;
    }

    /**
     * Get <p>List of packet feature filtering rules.</p> 
     * @return PacketFilterRules <p>List of packet feature filtering rules.</p>
     */
    public PacketFilterRules getPacketFilterRules() {
        return this.PacketFilterRules;
    }

    /**
     * Set <p>List of packet feature filtering rules.</p>
     * @param PacketFilterRules <p>List of packet feature filtering rules.</p>
     */
    public void setPacketFilterRules(PacketFilterRules PacketFilterRules) {
        this.PacketFilterRules = PacketFilterRules;
    }

    /**
     * Get <p>Region blocking configuration.</p> 
     * @return GeoBlocking <p>Region blocking configuration.</p>
     */
    public GeoBlockingConfig getGeoBlocking() {
        return this.GeoBlocking;
    }

    /**
     * Set <p>Region blocking configuration.</p>
     * @param GeoBlocking <p>Region blocking configuration.</p>
     */
    public void setGeoBlocking(GeoBlockingConfig GeoBlocking) {
        this.GeoBlocking = GeoBlocking;
    }

    /**
     * Get <p>Protocol blocking configuration.</p> 
     * @return ProtocolBlocking <p>Protocol blocking configuration.</p>
     */
    public ProtocolBlockingConfig getProtocolBlocking() {
        return this.ProtocolBlocking;
    }

    /**
     * Set <p>Protocol blocking configuration.</p>
     * @param ProtocolBlocking <p>Protocol blocking configuration.</p>
     */
    public void setProtocolBlocking(ProtocolBlockingConfig ProtocolBlocking) {
        this.ProtocolBlocking = ProtocolBlocking;
    }

    /**
     * Get <p>Connection attack protection configuration.</p> 
     * @return ConnectionProtection <p>Connection attack protection configuration.</p>
     */
    public ConnectionProtectionConfig getConnectionProtection() {
        return this.ConnectionProtection;
    }

    /**
     * Set <p>Connection attack protection configuration.</p>
     * @param ConnectionProtection <p>Connection attack protection configuration.</p>
     */
    public void setConnectionProtection(ConnectionProtectionConfig ConnectionProtection) {
        this.ConnectionProtection = ConnectionProtection;
    }

    /**
     * Get <p>Traffic signature configuration.</p> 
     * @return TrafficSignature <p>Traffic signature configuration.</p>
     */
    public TrafficSignatureConfig getTrafficSignature() {
        return this.TrafficSignature;
    }

    /**
     * Set <p>Traffic signature configuration.</p>
     * @param TrafficSignature <p>Traffic signature configuration.</p>
     */
    public void setTrafficSignature(TrafficSignatureConfig TrafficSignature) {
        this.TrafficSignature = TrafficSignature;
    }

    public ProtectionPolicy() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ProtectionPolicy(ProtectionPolicy source) {
        if (source.DefaultProtection != null) {
            this.DefaultProtection = new DefaultProtectionConfig(source.DefaultProtection);
        }
        if (source.IPACLRules != null) {
            this.IPACLRules = new IPACLRules(source.IPACLRules);
        }
        if (source.PortACLRules != null) {
            this.PortACLRules = new PortACLRules(source.PortACLRules);
        }
        if (source.SpeedLimitRules != null) {
            this.SpeedLimitRules = new SpeedLimitRules(source.SpeedLimitRules);
        }
        if (source.PacketFilterRules != null) {
            this.PacketFilterRules = new PacketFilterRules(source.PacketFilterRules);
        }
        if (source.GeoBlocking != null) {
            this.GeoBlocking = new GeoBlockingConfig(source.GeoBlocking);
        }
        if (source.ProtocolBlocking != null) {
            this.ProtocolBlocking = new ProtocolBlockingConfig(source.ProtocolBlocking);
        }
        if (source.ConnectionProtection != null) {
            this.ConnectionProtection = new ConnectionProtectionConfig(source.ConnectionProtection);
        }
        if (source.TrafficSignature != null) {
            this.TrafficSignature = new TrafficSignatureConfig(source.TrafficSignature);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "DefaultProtection.", this.DefaultProtection);
        this.setParamObj(map, prefix + "IPACLRules.", this.IPACLRules);
        this.setParamObj(map, prefix + "PortACLRules.", this.PortACLRules);
        this.setParamObj(map, prefix + "SpeedLimitRules.", this.SpeedLimitRules);
        this.setParamObj(map, prefix + "PacketFilterRules.", this.PacketFilterRules);
        this.setParamObj(map, prefix + "GeoBlocking.", this.GeoBlocking);
        this.setParamObj(map, prefix + "ProtocolBlocking.", this.ProtocolBlocking);
        this.setParamObj(map, prefix + "ConnectionProtection.", this.ConnectionProtection);
        this.setParamObj(map, prefix + "TrafficSignature.", this.TrafficSignature);

    }
}

