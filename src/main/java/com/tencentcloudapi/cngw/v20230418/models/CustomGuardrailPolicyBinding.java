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

public class CustomGuardrailPolicyBinding extends AbstractModel {

    /**
    * <p>Business resource type.</p>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>Business resource ID.</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>Business resource name.</p>
    */
    @SerializedName("ResourceName")
    @Expose
    private String ResourceName;

    /**
    * <p>Resource access path.</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>Data plane parsing protocol.</p>
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * <p>Underlying Kong Route ID.</p>
    */
    @SerializedName("RouteId")
    @Expose
    private String RouteId;

    /**
    * <p>ID of the cngw-ai-custom-guardrail plugin instance bound to the Route. This field may not exist if the plugin is not projected, disabled, or fails to synchronize.</p>
    */
    @SerializedName("PluginId")
    @Expose
    private String PluginId;

    /**
    * <p>Synchronization status. pending: pending synchronization. synced: this configuration synchronization is completed. partial: some resources failed. failed: failed. This field needs to be used together with FailedResources/SyncError. synced does not mean that end-to-end service verification is completed for all data plane instances.</p>
    */
    @SerializedName("SyncStatus")
    @Expose
    private String SyncStatus;

    /**
    * <p>Summary of the last synchronization error.</p>
    */
    @SerializedName("SyncError")
    @Expose
    private String SyncError;

    /**
     * Get <p>Business resource type.</p> 
     * @return ResourceType <p>Business resource type.</p>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>Business resource type.</p>
     * @param ResourceType <p>Business resource type.</p>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>Business resource ID.</p> 
     * @return ResourceId <p>Business resource ID.</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>Business resource ID.</p>
     * @param ResourceId <p>Business resource ID.</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>Business resource name.</p> 
     * @return ResourceName <p>Business resource name.</p>
     */
    public String getResourceName() {
        return this.ResourceName;
    }

    /**
     * Set <p>Business resource name.</p>
     * @param ResourceName <p>Business resource name.</p>
     */
    public void setResourceName(String ResourceName) {
        this.ResourceName = ResourceName;
    }

    /**
     * Get <p>Resource access path.</p> 
     * @return Path <p>Resource access path.</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>Resource access path.</p>
     * @param Path <p>Resource access path.</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>Data plane parsing protocol.</p> 
     * @return Protocol <p>Data plane parsing protocol.</p>
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set <p>Data plane parsing protocol.</p>
     * @param Protocol <p>Data plane parsing protocol.</p>
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get <p>Underlying Kong Route ID.</p> 
     * @return RouteId <p>Underlying Kong Route ID.</p>
     */
    public String getRouteId() {
        return this.RouteId;
    }

    /**
     * Set <p>Underlying Kong Route ID.</p>
     * @param RouteId <p>Underlying Kong Route ID.</p>
     */
    public void setRouteId(String RouteId) {
        this.RouteId = RouteId;
    }

    /**
     * Get <p>ID of the cngw-ai-custom-guardrail plugin instance bound to the Route. This field may not exist if the plugin is not projected, disabled, or fails to synchronize.</p> 
     * @return PluginId <p>ID of the cngw-ai-custom-guardrail plugin instance bound to the Route. This field may not exist if the plugin is not projected, disabled, or fails to synchronize.</p>
     */
    public String getPluginId() {
        return this.PluginId;
    }

    /**
     * Set <p>ID of the cngw-ai-custom-guardrail plugin instance bound to the Route. This field may not exist if the plugin is not projected, disabled, or fails to synchronize.</p>
     * @param PluginId <p>ID of the cngw-ai-custom-guardrail plugin instance bound to the Route. This field may not exist if the plugin is not projected, disabled, or fails to synchronize.</p>
     */
    public void setPluginId(String PluginId) {
        this.PluginId = PluginId;
    }

    /**
     * Get <p>Synchronization status. pending: pending synchronization. synced: this configuration synchronization is completed. partial: some resources failed. failed: failed. This field needs to be used together with FailedResources/SyncError. synced does not mean that end-to-end service verification is completed for all data plane instances.</p> 
     * @return SyncStatus <p>Synchronization status. pending: pending synchronization. synced: this configuration synchronization is completed. partial: some resources failed. failed: failed. This field needs to be used together with FailedResources/SyncError. synced does not mean that end-to-end service verification is completed for all data plane instances.</p>
     */
    public String getSyncStatus() {
        return this.SyncStatus;
    }

    /**
     * Set <p>Synchronization status. pending: pending synchronization. synced: this configuration synchronization is completed. partial: some resources failed. failed: failed. This field needs to be used together with FailedResources/SyncError. synced does not mean that end-to-end service verification is completed for all data plane instances.</p>
     * @param SyncStatus <p>Synchronization status. pending: pending synchronization. synced: this configuration synchronization is completed. partial: some resources failed. failed: failed. This field needs to be used together with FailedResources/SyncError. synced does not mean that end-to-end service verification is completed for all data plane instances.</p>
     */
    public void setSyncStatus(String SyncStatus) {
        this.SyncStatus = SyncStatus;
    }

    /**
     * Get <p>Summary of the last synchronization error.</p> 
     * @return SyncError <p>Summary of the last synchronization error.</p>
     */
    public String getSyncError() {
        return this.SyncError;
    }

    /**
     * Set <p>Summary of the last synchronization error.</p>
     * @param SyncError <p>Summary of the last synchronization error.</p>
     */
    public void setSyncError(String SyncError) {
        this.SyncError = SyncError;
    }

    public CustomGuardrailPolicyBinding() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomGuardrailPolicyBinding(CustomGuardrailPolicyBinding source) {
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ResourceName != null) {
            this.ResourceName = new String(source.ResourceName);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.RouteId != null) {
            this.RouteId = new String(source.RouteId);
        }
        if (source.PluginId != null) {
            this.PluginId = new String(source.PluginId);
        }
        if (source.SyncStatus != null) {
            this.SyncStatus = new String(source.SyncStatus);
        }
        if (source.SyncError != null) {
            this.SyncError = new String(source.SyncError);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "ResourceName", this.ResourceName);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamSimple(map, prefix + "RouteId", this.RouteId);
        this.setParamSimple(map, prefix + "PluginId", this.PluginId);
        this.setParamSimple(map, prefix + "SyncStatus", this.SyncStatus);
        this.setParamSimple(map, prefix + "SyncError", this.SyncError);

    }
}

