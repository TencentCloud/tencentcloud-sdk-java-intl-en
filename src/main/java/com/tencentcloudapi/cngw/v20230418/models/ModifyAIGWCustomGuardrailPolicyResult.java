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

public class ModifyAIGWCustomGuardrailPolicyResult extends AbstractModel {

    /**
    * <p>Whether this configuration synchronization is fully successful. Even if the TencentCloud API does not return Response.Error, you still need to check this value, SyncStatus, and FailedResources.</p>
    */
    @SerializedName("Success")
    @Expose
    private Boolean Success;

    /**
    * <p>Updated policy.</p>
    */
    @SerializedName("Policy")
    @Expose
    private CustomGuardrailPolicy Policy;

    /**
    * <p>Business resource references successfully synchronized this time. The Modify response does not return a strict incremental difference set.</p>
    */
    @SerializedName("AddedResources")
    @Expose
    private CustomGuardrailResourceRef [] AddedResources;

    /**
    * <p>Number of Route bindings removed compared with those before modification. A business resource can have multiple routes, so this number is not equal to the number of business resources.</p>
    */
    @SerializedName("RemovedCount")
    @Expose
    private Long RemovedCount;

    /**
    * <p>Failed resources and reasons. If this field is not empty, configuration synchronization still needs to be processed. Do not determine that all operations are successful based on HTTP 200.</p>
    */
    @SerializedName("FailedResources")
    @Expose
    private CustomGuardrailSyncFailure [] FailedResources;

    /**
    * <p>Synchronization status. pending: pending synchronization. synced: this configuration synchronization is completed. partial: some resources failed. failed: failed. This field needs to be used together with FailedResources/SyncError. synced does not mean that end-to-end service verification is completed for all data plane instances.</p>
    */
    @SerializedName("SyncStatus")
    @Expose
    private String SyncStatus;

    /**
     * Get <p>Whether this configuration synchronization is fully successful. Even if the TencentCloud API does not return Response.Error, you still need to check this value, SyncStatus, and FailedResources.</p> 
     * @return Success <p>Whether this configuration synchronization is fully successful. Even if the TencentCloud API does not return Response.Error, you still need to check this value, SyncStatus, and FailedResources.</p>
     */
    public Boolean getSuccess() {
        return this.Success;
    }

    /**
     * Set <p>Whether this configuration synchronization is fully successful. Even if the TencentCloud API does not return Response.Error, you still need to check this value, SyncStatus, and FailedResources.</p>
     * @param Success <p>Whether this configuration synchronization is fully successful. Even if the TencentCloud API does not return Response.Error, you still need to check this value, SyncStatus, and FailedResources.</p>
     */
    public void setSuccess(Boolean Success) {
        this.Success = Success;
    }

    /**
     * Get <p>Updated policy.</p> 
     * @return Policy <p>Updated policy.</p>
     */
    public CustomGuardrailPolicy getPolicy() {
        return this.Policy;
    }

    /**
     * Set <p>Updated policy.</p>
     * @param Policy <p>Updated policy.</p>
     */
    public void setPolicy(CustomGuardrailPolicy Policy) {
        this.Policy = Policy;
    }

    /**
     * Get <p>Business resource references successfully synchronized this time. The Modify response does not return a strict incremental difference set.</p> 
     * @return AddedResources <p>Business resource references successfully synchronized this time. The Modify response does not return a strict incremental difference set.</p>
     */
    public CustomGuardrailResourceRef [] getAddedResources() {
        return this.AddedResources;
    }

    /**
     * Set <p>Business resource references successfully synchronized this time. The Modify response does not return a strict incremental difference set.</p>
     * @param AddedResources <p>Business resource references successfully synchronized this time. The Modify response does not return a strict incremental difference set.</p>
     */
    public void setAddedResources(CustomGuardrailResourceRef [] AddedResources) {
        this.AddedResources = AddedResources;
    }

    /**
     * Get <p>Number of Route bindings removed compared with those before modification. A business resource can have multiple routes, so this number is not equal to the number of business resources.</p> 
     * @return RemovedCount <p>Number of Route bindings removed compared with those before modification. A business resource can have multiple routes, so this number is not equal to the number of business resources.</p>
     */
    public Long getRemovedCount() {
        return this.RemovedCount;
    }

    /**
     * Set <p>Number of Route bindings removed compared with those before modification. A business resource can have multiple routes, so this number is not equal to the number of business resources.</p>
     * @param RemovedCount <p>Number of Route bindings removed compared with those before modification. A business resource can have multiple routes, so this number is not equal to the number of business resources.</p>
     */
    public void setRemovedCount(Long RemovedCount) {
        this.RemovedCount = RemovedCount;
    }

    /**
     * Get <p>Failed resources and reasons. If this field is not empty, configuration synchronization still needs to be processed. Do not determine that all operations are successful based on HTTP 200.</p> 
     * @return FailedResources <p>Failed resources and reasons. If this field is not empty, configuration synchronization still needs to be processed. Do not determine that all operations are successful based on HTTP 200.</p>
     */
    public CustomGuardrailSyncFailure [] getFailedResources() {
        return this.FailedResources;
    }

    /**
     * Set <p>Failed resources and reasons. If this field is not empty, configuration synchronization still needs to be processed. Do not determine that all operations are successful based on HTTP 200.</p>
     * @param FailedResources <p>Failed resources and reasons. If this field is not empty, configuration synchronization still needs to be processed. Do not determine that all operations are successful based on HTTP 200.</p>
     */
    public void setFailedResources(CustomGuardrailSyncFailure [] FailedResources) {
        this.FailedResources = FailedResources;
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

    public ModifyAIGWCustomGuardrailPolicyResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAIGWCustomGuardrailPolicyResult(ModifyAIGWCustomGuardrailPolicyResult source) {
        if (source.Success != null) {
            this.Success = new Boolean(source.Success);
        }
        if (source.Policy != null) {
            this.Policy = new CustomGuardrailPolicy(source.Policy);
        }
        if (source.AddedResources != null) {
            this.AddedResources = new CustomGuardrailResourceRef[source.AddedResources.length];
            for (int i = 0; i < source.AddedResources.length; i++) {
                this.AddedResources[i] = new CustomGuardrailResourceRef(source.AddedResources[i]);
            }
        }
        if (source.RemovedCount != null) {
            this.RemovedCount = new Long(source.RemovedCount);
        }
        if (source.FailedResources != null) {
            this.FailedResources = new CustomGuardrailSyncFailure[source.FailedResources.length];
            for (int i = 0; i < source.FailedResources.length; i++) {
                this.FailedResources[i] = new CustomGuardrailSyncFailure(source.FailedResources[i]);
            }
        }
        if (source.SyncStatus != null) {
            this.SyncStatus = new String(source.SyncStatus);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Success", this.Success);
        this.setParamObj(map, prefix + "Policy.", this.Policy);
        this.setParamArrayObj(map, prefix + "AddedResources.", this.AddedResources);
        this.setParamSimple(map, prefix + "RemovedCount", this.RemovedCount);
        this.setParamArrayObj(map, prefix + "FailedResources.", this.FailedResources);
        this.setParamSimple(map, prefix + "SyncStatus", this.SyncStatus);

    }
}

