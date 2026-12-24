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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyAgentSecurityConfigRequest extends AbstractModel {

    /**
    * <p>Member id of the organization account</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>Enhanced log mode: 0: disabled, 1: enabled. If omitted, no modification is made.</p>
    */
    @SerializedName("EnhanceLogMode")
    @Expose
    private Long EnhanceLogMode;

    /**
    * <p>Adaptive threat detection: 0: Disabled, 1: Enabled. If omitted, no modification is made.</p>
    */
    @SerializedName("MalwarePocMode")
    @Expose
    private Long MalwarePocMode;

    /**
    * <p>Log collection types: tcp_src_port, tcp_ingress, http_egress, http_ingress, app_access. If omitted, no modification is made. To select none, pass ["none"] or an explicit empty array. "none" cannot be mixed with other types.</p>
    */
    @SerializedName("LogCollectSettings")
    @Expose
    private String [] LogCollectSettings;

    /**
    * <p>Asset selection method: all, tag, or direct. If omitted, the scope is not modified. Required when updating the scope.</p>
    */
    @SerializedName("AssetSelectionType")
    @Expose
    private String AssetSelectionType;

    /**
    * <p>ID of the tag selected in tag mode</p>
    */
    @SerializedName("TagIds")
    @Expose
    private String [] TagIds;

    /**
    * <p>ID of the host instance directly selected in direct mode</p>
    */
    @SerializedName("InstanceIDs")
    @Expose
    private String [] InstanceIDs;

    /**
    * <p>IDs of host instances excluded in all mode</p>
    */
    @SerializedName("ExcludeInstanceIDs")
    @Expose
    private String [] ExcludeInstanceIDs;

    /**
     * Get <p>Member id of the organization account</p> 
     * @return MemberId <p>Member id of the organization account</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Member id of the organization account</p>
     * @param MemberId <p>Member id of the organization account</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>Enhanced log mode: 0: disabled, 1: enabled. If omitted, no modification is made.</p> 
     * @return EnhanceLogMode <p>Enhanced log mode: 0: disabled, 1: enabled. If omitted, no modification is made.</p>
     */
    public Long getEnhanceLogMode() {
        return this.EnhanceLogMode;
    }

    /**
     * Set <p>Enhanced log mode: 0: disabled, 1: enabled. If omitted, no modification is made.</p>
     * @param EnhanceLogMode <p>Enhanced log mode: 0: disabled, 1: enabled. If omitted, no modification is made.</p>
     */
    public void setEnhanceLogMode(Long EnhanceLogMode) {
        this.EnhanceLogMode = EnhanceLogMode;
    }

    /**
     * Get <p>Adaptive threat detection: 0: Disabled, 1: Enabled. If omitted, no modification is made.</p> 
     * @return MalwarePocMode <p>Adaptive threat detection: 0: Disabled, 1: Enabled. If omitted, no modification is made.</p>
     */
    public Long getMalwarePocMode() {
        return this.MalwarePocMode;
    }

    /**
     * Set <p>Adaptive threat detection: 0: Disabled, 1: Enabled. If omitted, no modification is made.</p>
     * @param MalwarePocMode <p>Adaptive threat detection: 0: Disabled, 1: Enabled. If omitted, no modification is made.</p>
     */
    public void setMalwarePocMode(Long MalwarePocMode) {
        this.MalwarePocMode = MalwarePocMode;
    }

    /**
     * Get <p>Log collection types: tcp_src_port, tcp_ingress, http_egress, http_ingress, app_access. If omitted, no modification is made. To select none, pass ["none"] or an explicit empty array. "none" cannot be mixed with other types.</p> 
     * @return LogCollectSettings <p>Log collection types: tcp_src_port, tcp_ingress, http_egress, http_ingress, app_access. If omitted, no modification is made. To select none, pass ["none"] or an explicit empty array. "none" cannot be mixed with other types.</p>
     */
    public String [] getLogCollectSettings() {
        return this.LogCollectSettings;
    }

    /**
     * Set <p>Log collection types: tcp_src_port, tcp_ingress, http_egress, http_ingress, app_access. If omitted, no modification is made. To select none, pass ["none"] or an explicit empty array. "none" cannot be mixed with other types.</p>
     * @param LogCollectSettings <p>Log collection types: tcp_src_port, tcp_ingress, http_egress, http_ingress, app_access. If omitted, no modification is made. To select none, pass ["none"] or an explicit empty array. "none" cannot be mixed with other types.</p>
     */
    public void setLogCollectSettings(String [] LogCollectSettings) {
        this.LogCollectSettings = LogCollectSettings;
    }

    /**
     * Get <p>Asset selection method: all, tag, or direct. If omitted, the scope is not modified. Required when updating the scope.</p> 
     * @return AssetSelectionType <p>Asset selection method: all, tag, or direct. If omitted, the scope is not modified. Required when updating the scope.</p>
     */
    public String getAssetSelectionType() {
        return this.AssetSelectionType;
    }

    /**
     * Set <p>Asset selection method: all, tag, or direct. If omitted, the scope is not modified. Required when updating the scope.</p>
     * @param AssetSelectionType <p>Asset selection method: all, tag, or direct. If omitted, the scope is not modified. Required when updating the scope.</p>
     */
    public void setAssetSelectionType(String AssetSelectionType) {
        this.AssetSelectionType = AssetSelectionType;
    }

    /**
     * Get <p>ID of the tag selected in tag mode</p> 
     * @return TagIds <p>ID of the tag selected in tag mode</p>
     */
    public String [] getTagIds() {
        return this.TagIds;
    }

    /**
     * Set <p>ID of the tag selected in tag mode</p>
     * @param TagIds <p>ID of the tag selected in tag mode</p>
     */
    public void setTagIds(String [] TagIds) {
        this.TagIds = TagIds;
    }

    /**
     * Get <p>ID of the host instance directly selected in direct mode</p> 
     * @return InstanceIDs <p>ID of the host instance directly selected in direct mode</p>
     */
    public String [] getInstanceIDs() {
        return this.InstanceIDs;
    }

    /**
     * Set <p>ID of the host instance directly selected in direct mode</p>
     * @param InstanceIDs <p>ID of the host instance directly selected in direct mode</p>
     */
    public void setInstanceIDs(String [] InstanceIDs) {
        this.InstanceIDs = InstanceIDs;
    }

    /**
     * Get <p>IDs of host instances excluded in all mode</p> 
     * @return ExcludeInstanceIDs <p>IDs of host instances excluded in all mode</p>
     */
    public String [] getExcludeInstanceIDs() {
        return this.ExcludeInstanceIDs;
    }

    /**
     * Set <p>IDs of host instances excluded in all mode</p>
     * @param ExcludeInstanceIDs <p>IDs of host instances excluded in all mode</p>
     */
    public void setExcludeInstanceIDs(String [] ExcludeInstanceIDs) {
        this.ExcludeInstanceIDs = ExcludeInstanceIDs;
    }

    public ModifyAgentSecurityConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAgentSecurityConfigRequest(ModifyAgentSecurityConfigRequest source) {
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.EnhanceLogMode != null) {
            this.EnhanceLogMode = new Long(source.EnhanceLogMode);
        }
        if (source.MalwarePocMode != null) {
            this.MalwarePocMode = new Long(source.MalwarePocMode);
        }
        if (source.LogCollectSettings != null) {
            this.LogCollectSettings = new String[source.LogCollectSettings.length];
            for (int i = 0; i < source.LogCollectSettings.length; i++) {
                this.LogCollectSettings[i] = new String(source.LogCollectSettings[i]);
            }
        }
        if (source.AssetSelectionType != null) {
            this.AssetSelectionType = new String(source.AssetSelectionType);
        }
        if (source.TagIds != null) {
            this.TagIds = new String[source.TagIds.length];
            for (int i = 0; i < source.TagIds.length; i++) {
                this.TagIds[i] = new String(source.TagIds[i]);
            }
        }
        if (source.InstanceIDs != null) {
            this.InstanceIDs = new String[source.InstanceIDs.length];
            for (int i = 0; i < source.InstanceIDs.length; i++) {
                this.InstanceIDs[i] = new String(source.InstanceIDs[i]);
            }
        }
        if (source.ExcludeInstanceIDs != null) {
            this.ExcludeInstanceIDs = new String[source.ExcludeInstanceIDs.length];
            for (int i = 0; i < source.ExcludeInstanceIDs.length; i++) {
                this.ExcludeInstanceIDs[i] = new String(source.ExcludeInstanceIDs[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamSimple(map, prefix + "EnhanceLogMode", this.EnhanceLogMode);
        this.setParamSimple(map, prefix + "MalwarePocMode", this.MalwarePocMode);
        this.setParamArraySimple(map, prefix + "LogCollectSettings.", this.LogCollectSettings);
        this.setParamSimple(map, prefix + "AssetSelectionType", this.AssetSelectionType);
        this.setParamArraySimple(map, prefix + "TagIds.", this.TagIds);
        this.setParamArraySimple(map, prefix + "InstanceIDs.", this.InstanceIDs);
        this.setParamArraySimple(map, prefix + "ExcludeInstanceIDs.", this.ExcludeInstanceIDs);

    }
}

