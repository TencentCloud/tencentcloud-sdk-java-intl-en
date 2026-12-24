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

public class CreateOrModifyCloudNativeAPIGatewayIPRestrictionRequest extends AbstractModel {

    /**
    * cidr｜ip
    */
    @SerializedName("AddressList")
    @Expose
    private String [] AddressList;

    /**
    * Whether to enable the plugin.
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * Gateway ID.
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * Access control type. Valid values: whiteList and blackList.
    */
    @SerializedName("RestrictionType")
    @Expose
    private String RestrictionType;

    /**
    * id of the route or service.
    */
    @SerializedName("SourceId")
    @Expose
    private String SourceId;

    /**
    * Type of the resource bound to the access control plugin: route|service.
    */
    @SerializedName("SourceType")
    @Expose
    private String SourceType;

    /**
     * Get cidr｜ip 
     * @return AddressList cidr｜ip
     */
    public String [] getAddressList() {
        return this.AddressList;
    }

    /**
     * Set cidr｜ip
     * @param AddressList cidr｜ip
     */
    public void setAddressList(String [] AddressList) {
        this.AddressList = AddressList;
    }

    /**
     * Get Whether to enable the plugin. 
     * @return Enabled Whether to enable the plugin.
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set Whether to enable the plugin.
     * @param Enabled Whether to enable the plugin.
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get Gateway ID. 
     * @return GatewayId Gateway ID.
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set Gateway ID.
     * @param GatewayId Gateway ID.
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get Access control type. Valid values: whiteList and blackList. 
     * @return RestrictionType Access control type. Valid values: whiteList and blackList.
     */
    public String getRestrictionType() {
        return this.RestrictionType;
    }

    /**
     * Set Access control type. Valid values: whiteList and blackList.
     * @param RestrictionType Access control type. Valid values: whiteList and blackList.
     */
    public void setRestrictionType(String RestrictionType) {
        this.RestrictionType = RestrictionType;
    }

    /**
     * Get id of the route or service. 
     * @return SourceId id of the route or service.
     */
    public String getSourceId() {
        return this.SourceId;
    }

    /**
     * Set id of the route or service.
     * @param SourceId id of the route or service.
     */
    public void setSourceId(String SourceId) {
        this.SourceId = SourceId;
    }

    /**
     * Get Type of the resource bound to the access control plugin: route|service. 
     * @return SourceType Type of the resource bound to the access control plugin: route|service.
     */
    public String getSourceType() {
        return this.SourceType;
    }

    /**
     * Set Type of the resource bound to the access control plugin: route|service.
     * @param SourceType Type of the resource bound to the access control plugin: route|service.
     */
    public void setSourceType(String SourceType) {
        this.SourceType = SourceType;
    }

    public CreateOrModifyCloudNativeAPIGatewayIPRestrictionRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateOrModifyCloudNativeAPIGatewayIPRestrictionRequest(CreateOrModifyCloudNativeAPIGatewayIPRestrictionRequest source) {
        if (source.AddressList != null) {
            this.AddressList = new String[source.AddressList.length];
            for (int i = 0; i < source.AddressList.length; i++) {
                this.AddressList[i] = new String(source.AddressList[i]);
            }
        }
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.RestrictionType != null) {
            this.RestrictionType = new String(source.RestrictionType);
        }
        if (source.SourceId != null) {
            this.SourceId = new String(source.SourceId);
        }
        if (source.SourceType != null) {
            this.SourceType = new String(source.SourceType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "AddressList.", this.AddressList);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "RestrictionType", this.RestrictionType);
        this.setParamSimple(map, prefix + "SourceId", this.SourceId);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);

    }
}

