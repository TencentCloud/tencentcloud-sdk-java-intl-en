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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyAIGWLLMModelAPIIPRestrictionRequest extends AbstractModel {

    /**
    * <p>Gateway instance id.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>ModelAPI ID.</p>
    */
    @SerializedName("ModelAPIId")
    @Expose
    private String ModelAPIId;

    /**
    * <p>Whether to enable the IP allowlist and blocklist. If omitted, it is enabled by default. Pass false to disable it. When enabled, RestrictionType and AddressList must also be passed in.</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>Restriction type.</p><p>Enumeration values:</p><ul><li>whiteList: allowlist</li><li>blackList: blocklist</li></ul>
    */
    @SerializedName("RestrictionType")
    @Expose
    private String RestrictionType;

    /**
    * <p>List of IPs or CIDRs. Each item must be a valid IP/CIDR (IPv4/IPv6 supported), with a length of [1,400].</p>
    */
    @SerializedName("AddressList")
    @Expose
    private String [] AddressList;

    /**
     * Get <p>Gateway instance id.</p> 
     * @return GatewayId <p>Gateway instance id.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Gateway instance id.</p>
     * @param GatewayId <p>Gateway instance id.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>ModelAPI ID.</p> 
     * @return ModelAPIId <p>ModelAPI ID.</p>
     */
    public String getModelAPIId() {
        return this.ModelAPIId;
    }

    /**
     * Set <p>ModelAPI ID.</p>
     * @param ModelAPIId <p>ModelAPI ID.</p>
     */
    public void setModelAPIId(String ModelAPIId) {
        this.ModelAPIId = ModelAPIId;
    }

    /**
     * Get <p>Whether to enable the IP allowlist and blocklist. If omitted, it is enabled by default. Pass false to disable it. When enabled, RestrictionType and AddressList must also be passed in.</p> 
     * @return Enable <p>Whether to enable the IP allowlist and blocklist. If omitted, it is enabled by default. Pass false to disable it. When enabled, RestrictionType and AddressList must also be passed in.</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>Whether to enable the IP allowlist and blocklist. If omitted, it is enabled by default. Pass false to disable it. When enabled, RestrictionType and AddressList must also be passed in.</p>
     * @param Enable <p>Whether to enable the IP allowlist and blocklist. If omitted, it is enabled by default. Pass false to disable it. When enabled, RestrictionType and AddressList must also be passed in.</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>Restriction type.</p><p>Enumeration values:</p><ul><li>whiteList: allowlist</li><li>blackList: blocklist</li></ul> 
     * @return RestrictionType <p>Restriction type.</p><p>Enumeration values:</p><ul><li>whiteList: allowlist</li><li>blackList: blocklist</li></ul>
     */
    public String getRestrictionType() {
        return this.RestrictionType;
    }

    /**
     * Set <p>Restriction type.</p><p>Enumeration values:</p><ul><li>whiteList: allowlist</li><li>blackList: blocklist</li></ul>
     * @param RestrictionType <p>Restriction type.</p><p>Enumeration values:</p><ul><li>whiteList: allowlist</li><li>blackList: blocklist</li></ul>
     */
    public void setRestrictionType(String RestrictionType) {
        this.RestrictionType = RestrictionType;
    }

    /**
     * Get <p>List of IPs or CIDRs. Each item must be a valid IP/CIDR (IPv4/IPv6 supported), with a length of [1,400].</p> 
     * @return AddressList <p>List of IPs or CIDRs. Each item must be a valid IP/CIDR (IPv4/IPv6 supported), with a length of [1,400].</p>
     */
    public String [] getAddressList() {
        return this.AddressList;
    }

    /**
     * Set <p>List of IPs or CIDRs. Each item must be a valid IP/CIDR (IPv4/IPv6 supported), with a length of [1,400].</p>
     * @param AddressList <p>List of IPs or CIDRs. Each item must be a valid IP/CIDR (IPv4/IPv6 supported), with a length of [1,400].</p>
     */
    public void setAddressList(String [] AddressList) {
        this.AddressList = AddressList;
    }

    public ModifyAIGWLLMModelAPIIPRestrictionRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAIGWLLMModelAPIIPRestrictionRequest(ModifyAIGWLLMModelAPIIPRestrictionRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ModelAPIId != null) {
            this.ModelAPIId = new String(source.ModelAPIId);
        }
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.RestrictionType != null) {
            this.RestrictionType = new String(source.RestrictionType);
        }
        if (source.AddressList != null) {
            this.AddressList = new String[source.AddressList.length];
            for (int i = 0; i < source.AddressList.length; i++) {
                this.AddressList[i] = new String(source.AddressList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ModelAPIId", this.ModelAPIId);
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamSimple(map, prefix + "RestrictionType", this.RestrictionType);
        this.setParamArraySimple(map, prefix + "AddressList.", this.AddressList);

    }
}

