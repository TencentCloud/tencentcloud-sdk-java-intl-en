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

public class PacketFilterRule extends AbstractModel {

    /**
    * <p>Action to perform after a match.</p><p>Valid values:</p><ul><li>drop: Drop the traffic.</li><li>allow: Allow the traffic.</li><li>drop_and_block: Drop the traffic and block the source.</li><li>forward: Continue protection, that is, continue to execute the next protection sub-policy instead of other rules in feature filtering.</li></ul>
    */
    @SerializedName("Action")
    @Expose
    private String Action;

    /**
    * <p>Protocol type.</p><p>Valid values:</p><ul><li>tcp: TCP protocol.</li><li>udp: UDP protocol.</li><li>all: All protocols.</li></ul>
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * <p>Packet length range.</p>
    */
    @SerializedName("PacketSizeRange")
    @Expose
    private SizeRange PacketSizeRange;

    /**
    * <p>Source port range.</p>
    */
    @SerializedName("SourcePortRange")
    @Expose
    private PortRange SourcePortRange;

    /**
    * <p>Destination port range.</p>
    */
    @SerializedName("DestinationPortRange")
    @Expose
    private PortRange DestinationPortRange;

    /**
    * <p>List of packet matching conditions.</p>
    */
    @SerializedName("PacketFilterConditions")
    @Expose
    private PacketFilterCondition [] PacketFilterConditions;

    /**
     * Get <p>Action to perform after a match.</p><p>Valid values:</p><ul><li>drop: Drop the traffic.</li><li>allow: Allow the traffic.</li><li>drop_and_block: Drop the traffic and block the source.</li><li>forward: Continue protection, that is, continue to execute the next protection sub-policy instead of other rules in feature filtering.</li></ul> 
     * @return Action <p>Action to perform after a match.</p><p>Valid values:</p><ul><li>drop: Drop the traffic.</li><li>allow: Allow the traffic.</li><li>drop_and_block: Drop the traffic and block the source.</li><li>forward: Continue protection, that is, continue to execute the next protection sub-policy instead of other rules in feature filtering.</li></ul>
     */
    public String getAction() {
        return this.Action;
    }

    /**
     * Set <p>Action to perform after a match.</p><p>Valid values:</p><ul><li>drop: Drop the traffic.</li><li>allow: Allow the traffic.</li><li>drop_and_block: Drop the traffic and block the source.</li><li>forward: Continue protection, that is, continue to execute the next protection sub-policy instead of other rules in feature filtering.</li></ul>
     * @param Action <p>Action to perform after a match.</p><p>Valid values:</p><ul><li>drop: Drop the traffic.</li><li>allow: Allow the traffic.</li><li>drop_and_block: Drop the traffic and block the source.</li><li>forward: Continue protection, that is, continue to execute the next protection sub-policy instead of other rules in feature filtering.</li></ul>
     */
    public void setAction(String Action) {
        this.Action = Action;
    }

    /**
     * Get <p>Protocol type.</p><p>Valid values:</p><ul><li>tcp: TCP protocol.</li><li>udp: UDP protocol.</li><li>all: All protocols.</li></ul> 
     * @return Protocol <p>Protocol type.</p><p>Valid values:</p><ul><li>tcp: TCP protocol.</li><li>udp: UDP protocol.</li><li>all: All protocols.</li></ul>
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set <p>Protocol type.</p><p>Valid values:</p><ul><li>tcp: TCP protocol.</li><li>udp: UDP protocol.</li><li>all: All protocols.</li></ul>
     * @param Protocol <p>Protocol type.</p><p>Valid values:</p><ul><li>tcp: TCP protocol.</li><li>udp: UDP protocol.</li><li>all: All protocols.</li></ul>
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get <p>Packet length range.</p> 
     * @return PacketSizeRange <p>Packet length range.</p>
     */
    public SizeRange getPacketSizeRange() {
        return this.PacketSizeRange;
    }

    /**
     * Set <p>Packet length range.</p>
     * @param PacketSizeRange <p>Packet length range.</p>
     */
    public void setPacketSizeRange(SizeRange PacketSizeRange) {
        this.PacketSizeRange = PacketSizeRange;
    }

    /**
     * Get <p>Source port range.</p> 
     * @return SourcePortRange <p>Source port range.</p>
     */
    public PortRange getSourcePortRange() {
        return this.SourcePortRange;
    }

    /**
     * Set <p>Source port range.</p>
     * @param SourcePortRange <p>Source port range.</p>
     */
    public void setSourcePortRange(PortRange SourcePortRange) {
        this.SourcePortRange = SourcePortRange;
    }

    /**
     * Get <p>Destination port range.</p> 
     * @return DestinationPortRange <p>Destination port range.</p>
     */
    public PortRange getDestinationPortRange() {
        return this.DestinationPortRange;
    }

    /**
     * Set <p>Destination port range.</p>
     * @param DestinationPortRange <p>Destination port range.</p>
     */
    public void setDestinationPortRange(PortRange DestinationPortRange) {
        this.DestinationPortRange = DestinationPortRange;
    }

    /**
     * Get <p>List of packet matching conditions.</p> 
     * @return PacketFilterConditions <p>List of packet matching conditions.</p>
     */
    public PacketFilterCondition [] getPacketFilterConditions() {
        return this.PacketFilterConditions;
    }

    /**
     * Set <p>List of packet matching conditions.</p>
     * @param PacketFilterConditions <p>List of packet matching conditions.</p>
     */
    public void setPacketFilterConditions(PacketFilterCondition [] PacketFilterConditions) {
        this.PacketFilterConditions = PacketFilterConditions;
    }

    public PacketFilterRule() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PacketFilterRule(PacketFilterRule source) {
        if (source.Action != null) {
            this.Action = new String(source.Action);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.PacketSizeRange != null) {
            this.PacketSizeRange = new SizeRange(source.PacketSizeRange);
        }
        if (source.SourcePortRange != null) {
            this.SourcePortRange = new PortRange(source.SourcePortRange);
        }
        if (source.DestinationPortRange != null) {
            this.DestinationPortRange = new PortRange(source.DestinationPortRange);
        }
        if (source.PacketFilterConditions != null) {
            this.PacketFilterConditions = new PacketFilterCondition[source.PacketFilterConditions.length];
            for (int i = 0; i < source.PacketFilterConditions.length; i++) {
                this.PacketFilterConditions[i] = new PacketFilterCondition(source.PacketFilterConditions[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Action", this.Action);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamObj(map, prefix + "PacketSizeRange.", this.PacketSizeRange);
        this.setParamObj(map, prefix + "SourcePortRange.", this.SourcePortRange);
        this.setParamObj(map, prefix + "DestinationPortRange.", this.DestinationPortRange);
        this.setParamArrayObj(map, prefix + "PacketFilterConditions.", this.PacketFilterConditions);

    }
}

