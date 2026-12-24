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

public class ModifyLogAnalysisAccessAutoSyncConfigRequest extends AbstractModel {

    /**
    * <p>Auto sync switch. true: Enables or updates the policy; false: Disables auto sync (when disabling, only Enabled is required)</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>AppId of the source account used as the configuration template (required when Enabled=true; Either this or SourceMemberId, or both, must be passed in)</p>
    */
    @SerializedName("SourceAppId")
    @Expose
    private Long SourceAppId;

    /**
    * <p>Scope of target accounts for auto sync. ALL: All member accounts in the organization (including accounts newly managed later); SPECIFIED: Specified TargetAppIds + accounts newly managed later</p>
    */
    @SerializedName("AccountScope")
    @Expose
    private String AccountScope;

    /**
    * <p>Sync mode. 1: Sync only accounts that are not configured; 2: Overwrite all (default: 2)</p>
    */
    @SerializedName("SyncMode")
    @Expose
    private Long SyncMode;

    /**
    * <p>Whether to sync the storage language configuration as well. Default: false</p>
    */
    @SerializedName("SyncStorageLanguage")
    @Expose
    private Boolean SyncStorageLanguage;

    /**
    * <p>List of AppIds of existing target members explicitly specified (optional)</p>
    */
    @SerializedName("TargetAppIds")
    @Expose
    private Long [] TargetAppIds;

    /**
     * Get <p>Auto sync switch. true: Enables or updates the policy; false: Disables auto sync (when disabling, only Enabled is required)</p> 
     * @return Enabled <p>Auto sync switch. true: Enables or updates the policy; false: Disables auto sync (when disabling, only Enabled is required)</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>Auto sync switch. true: Enables or updates the policy; false: Disables auto sync (when disabling, only Enabled is required)</p>
     * @param Enabled <p>Auto sync switch. true: Enables or updates the policy; false: Disables auto sync (when disabling, only Enabled is required)</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>AppId of the source account used as the configuration template (required when Enabled=true; Either this or SourceMemberId, or both, must be passed in)</p> 
     * @return SourceAppId <p>AppId of the source account used as the configuration template (required when Enabled=true; Either this or SourceMemberId, or both, must be passed in)</p>
     */
    public Long getSourceAppId() {
        return this.SourceAppId;
    }

    /**
     * Set <p>AppId of the source account used as the configuration template (required when Enabled=true; Either this or SourceMemberId, or both, must be passed in)</p>
     * @param SourceAppId <p>AppId of the source account used as the configuration template (required when Enabled=true; Either this or SourceMemberId, or both, must be passed in)</p>
     */
    public void setSourceAppId(Long SourceAppId) {
        this.SourceAppId = SourceAppId;
    }

    /**
     * Get <p>Scope of target accounts for auto sync. ALL: All member accounts in the organization (including accounts newly managed later); SPECIFIED: Specified TargetAppIds + accounts newly managed later</p> 
     * @return AccountScope <p>Scope of target accounts for auto sync. ALL: All member accounts in the organization (including accounts newly managed later); SPECIFIED: Specified TargetAppIds + accounts newly managed later</p>
     */
    public String getAccountScope() {
        return this.AccountScope;
    }

    /**
     * Set <p>Scope of target accounts for auto sync. ALL: All member accounts in the organization (including accounts newly managed later); SPECIFIED: Specified TargetAppIds + accounts newly managed later</p>
     * @param AccountScope <p>Scope of target accounts for auto sync. ALL: All member accounts in the organization (including accounts newly managed later); SPECIFIED: Specified TargetAppIds + accounts newly managed later</p>
     */
    public void setAccountScope(String AccountScope) {
        this.AccountScope = AccountScope;
    }

    /**
     * Get <p>Sync mode. 1: Sync only accounts that are not configured; 2: Overwrite all (default: 2)</p> 
     * @return SyncMode <p>Sync mode. 1: Sync only accounts that are not configured; 2: Overwrite all (default: 2)</p>
     */
    public Long getSyncMode() {
        return this.SyncMode;
    }

    /**
     * Set <p>Sync mode. 1: Sync only accounts that are not configured; 2: Overwrite all (default: 2)</p>
     * @param SyncMode <p>Sync mode. 1: Sync only accounts that are not configured; 2: Overwrite all (default: 2)</p>
     */
    public void setSyncMode(Long SyncMode) {
        this.SyncMode = SyncMode;
    }

    /**
     * Get <p>Whether to sync the storage language configuration as well. Default: false</p> 
     * @return SyncStorageLanguage <p>Whether to sync the storage language configuration as well. Default: false</p>
     */
    public Boolean getSyncStorageLanguage() {
        return this.SyncStorageLanguage;
    }

    /**
     * Set <p>Whether to sync the storage language configuration as well. Default: false</p>
     * @param SyncStorageLanguage <p>Whether to sync the storage language configuration as well. Default: false</p>
     */
    public void setSyncStorageLanguage(Boolean SyncStorageLanguage) {
        this.SyncStorageLanguage = SyncStorageLanguage;
    }

    /**
     * Get <p>List of AppIds of existing target members explicitly specified (optional)</p> 
     * @return TargetAppIds <p>List of AppIds of existing target members explicitly specified (optional)</p>
     */
    public Long [] getTargetAppIds() {
        return this.TargetAppIds;
    }

    /**
     * Set <p>List of AppIds of existing target members explicitly specified (optional)</p>
     * @param TargetAppIds <p>List of AppIds of existing target members explicitly specified (optional)</p>
     */
    public void setTargetAppIds(Long [] TargetAppIds) {
        this.TargetAppIds = TargetAppIds;
    }

    public ModifyLogAnalysisAccessAutoSyncConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyLogAnalysisAccessAutoSyncConfigRequest(ModifyLogAnalysisAccessAutoSyncConfigRequest source) {
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.SourceAppId != null) {
            this.SourceAppId = new Long(source.SourceAppId);
        }
        if (source.AccountScope != null) {
            this.AccountScope = new String(source.AccountScope);
        }
        if (source.SyncMode != null) {
            this.SyncMode = new Long(source.SyncMode);
        }
        if (source.SyncStorageLanguage != null) {
            this.SyncStorageLanguage = new Boolean(source.SyncStorageLanguage);
        }
        if (source.TargetAppIds != null) {
            this.TargetAppIds = new Long[source.TargetAppIds.length];
            for (int i = 0; i < source.TargetAppIds.length; i++) {
                this.TargetAppIds[i] = new Long(source.TargetAppIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "SourceAppId", this.SourceAppId);
        this.setParamSimple(map, prefix + "AccountScope", this.AccountScope);
        this.setParamSimple(map, prefix + "SyncMode", this.SyncMode);
        this.setParamSimple(map, prefix + "SyncStorageLanguage", this.SyncStorageLanguage);
        this.setParamArraySimple(map, prefix + "TargetAppIds.", this.TargetAppIds);

    }
}

