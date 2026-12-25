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

public class RiskCenterScanPlanItem extends AbstractModel {

    /**
    * Scan plan ID
    */
    @SerializedName("ID")
    @Expose
    private Long ID;

    /**
    * Plan creator appid.
    */
    @SerializedName("CreateAppID")
    @Expose
    private Long CreateAppID;

    /**
    * Scan plan name
    */
    @SerializedName("ScanPlanName")
    @Expose
    private String ScanPlanName;

    /**
    * Scanning schedule expression
    */
    @SerializedName("ScanPlanContent")
    @Expose
    private String ScanPlanContent;

    /**
    * Scan module (1: Network Scan; 2: agentless scan)
    */
    @SerializedName("ScanModule")
    @Expose
    private Long ScanModule;

    /**
    * Scan items
    */
    @SerializedName("ScanItem")
    @Expose
    private String ScanItem;

    /**
    * Asset scan type (0: all assets; 1: removed assets; 2: custom assets; 3: core assets)
    */
    @SerializedName("ScanAssetType")
    @Expose
    private Long ScanAssetType;

    /**
    * Number of scanned specified accounts
    */
    @SerializedName("TargetAppIDCount")
    @Expose
    private Long TargetAppIDCount;

    /**
    * Number of scanned assets
    */
    @SerializedName("AssetCount")
    @Expose
    private Long AssetCount;

    /**
    * Number of removed assets
    */
    @SerializedName("ExcludeAssetCount")
    @Expose
    private Long ExcludeAssetCount;

    /**
    * Scanning plan enabled status
    */
    @SerializedName("ScanPlanStatus")
    @Expose
    private String ScanPlanStatus;

    /**
    * Number of executed tasks in the plan
    */
    @SerializedName("TaskCount")
    @Expose
    private Long TaskCount;

    /**
    * Time zone
    */
    @SerializedName("ScanPlanTimezone")
    @Expose
    private String ScanPlanTimezone;

    /**
     * Get Scan plan ID 
     * @return ID Scan plan ID
     */
    public Long getID() {
        return this.ID;
    }

    /**
     * Set Scan plan ID
     * @param ID Scan plan ID
     */
    public void setID(Long ID) {
        this.ID = ID;
    }

    /**
     * Get Plan creator appid. 
     * @return CreateAppID Plan creator appid.
     */
    public Long getCreateAppID() {
        return this.CreateAppID;
    }

    /**
     * Set Plan creator appid.
     * @param CreateAppID Plan creator appid.
     */
    public void setCreateAppID(Long CreateAppID) {
        this.CreateAppID = CreateAppID;
    }

    /**
     * Get Scan plan name 
     * @return ScanPlanName Scan plan name
     */
    public String getScanPlanName() {
        return this.ScanPlanName;
    }

    /**
     * Set Scan plan name
     * @param ScanPlanName Scan plan name
     */
    public void setScanPlanName(String ScanPlanName) {
        this.ScanPlanName = ScanPlanName;
    }

    /**
     * Get Scanning schedule expression 
     * @return ScanPlanContent Scanning schedule expression
     */
    public String getScanPlanContent() {
        return this.ScanPlanContent;
    }

    /**
     * Set Scanning schedule expression
     * @param ScanPlanContent Scanning schedule expression
     */
    public void setScanPlanContent(String ScanPlanContent) {
        this.ScanPlanContent = ScanPlanContent;
    }

    /**
     * Get Scan module (1: Network Scan; 2: agentless scan) 
     * @return ScanModule Scan module (1: Network Scan; 2: agentless scan)
     */
    public Long getScanModule() {
        return this.ScanModule;
    }

    /**
     * Set Scan module (1: Network Scan; 2: agentless scan)
     * @param ScanModule Scan module (1: Network Scan; 2: agentless scan)
     */
    public void setScanModule(Long ScanModule) {
        this.ScanModule = ScanModule;
    }

    /**
     * Get Scan items 
     * @return ScanItem Scan items
     */
    public String getScanItem() {
        return this.ScanItem;
    }

    /**
     * Set Scan items
     * @param ScanItem Scan items
     */
    public void setScanItem(String ScanItem) {
        this.ScanItem = ScanItem;
    }

    /**
     * Get Asset scan type (0: all assets; 1: removed assets; 2: custom assets; 3: core assets) 
     * @return ScanAssetType Asset scan type (0: all assets; 1: removed assets; 2: custom assets; 3: core assets)
     */
    public Long getScanAssetType() {
        return this.ScanAssetType;
    }

    /**
     * Set Asset scan type (0: all assets; 1: removed assets; 2: custom assets; 3: core assets)
     * @param ScanAssetType Asset scan type (0: all assets; 1: removed assets; 2: custom assets; 3: core assets)
     */
    public void setScanAssetType(Long ScanAssetType) {
        this.ScanAssetType = ScanAssetType;
    }

    /**
     * Get Number of scanned specified accounts 
     * @return TargetAppIDCount Number of scanned specified accounts
     */
    public Long getTargetAppIDCount() {
        return this.TargetAppIDCount;
    }

    /**
     * Set Number of scanned specified accounts
     * @param TargetAppIDCount Number of scanned specified accounts
     */
    public void setTargetAppIDCount(Long TargetAppIDCount) {
        this.TargetAppIDCount = TargetAppIDCount;
    }

    /**
     * Get Number of scanned assets 
     * @return AssetCount Number of scanned assets
     */
    public Long getAssetCount() {
        return this.AssetCount;
    }

    /**
     * Set Number of scanned assets
     * @param AssetCount Number of scanned assets
     */
    public void setAssetCount(Long AssetCount) {
        this.AssetCount = AssetCount;
    }

    /**
     * Get Number of removed assets 
     * @return ExcludeAssetCount Number of removed assets
     */
    public Long getExcludeAssetCount() {
        return this.ExcludeAssetCount;
    }

    /**
     * Set Number of removed assets
     * @param ExcludeAssetCount Number of removed assets
     */
    public void setExcludeAssetCount(Long ExcludeAssetCount) {
        this.ExcludeAssetCount = ExcludeAssetCount;
    }

    /**
     * Get Scanning plan enabled status 
     * @return ScanPlanStatus Scanning plan enabled status
     */
    public String getScanPlanStatus() {
        return this.ScanPlanStatus;
    }

    /**
     * Set Scanning plan enabled status
     * @param ScanPlanStatus Scanning plan enabled status
     */
    public void setScanPlanStatus(String ScanPlanStatus) {
        this.ScanPlanStatus = ScanPlanStatus;
    }

    /**
     * Get Number of executed tasks in the plan 
     * @return TaskCount Number of executed tasks in the plan
     */
    public Long getTaskCount() {
        return this.TaskCount;
    }

    /**
     * Set Number of executed tasks in the plan
     * @param TaskCount Number of executed tasks in the plan
     */
    public void setTaskCount(Long TaskCount) {
        this.TaskCount = TaskCount;
    }

    /**
     * Get Time zone 
     * @return ScanPlanTimezone Time zone
     */
    public String getScanPlanTimezone() {
        return this.ScanPlanTimezone;
    }

    /**
     * Set Time zone
     * @param ScanPlanTimezone Time zone
     */
    public void setScanPlanTimezone(String ScanPlanTimezone) {
        this.ScanPlanTimezone = ScanPlanTimezone;
    }

    public RiskCenterScanPlanItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RiskCenterScanPlanItem(RiskCenterScanPlanItem source) {
        if (source.ID != null) {
            this.ID = new Long(source.ID);
        }
        if (source.CreateAppID != null) {
            this.CreateAppID = new Long(source.CreateAppID);
        }
        if (source.ScanPlanName != null) {
            this.ScanPlanName = new String(source.ScanPlanName);
        }
        if (source.ScanPlanContent != null) {
            this.ScanPlanContent = new String(source.ScanPlanContent);
        }
        if (source.ScanModule != null) {
            this.ScanModule = new Long(source.ScanModule);
        }
        if (source.ScanItem != null) {
            this.ScanItem = new String(source.ScanItem);
        }
        if (source.ScanAssetType != null) {
            this.ScanAssetType = new Long(source.ScanAssetType);
        }
        if (source.TargetAppIDCount != null) {
            this.TargetAppIDCount = new Long(source.TargetAppIDCount);
        }
        if (source.AssetCount != null) {
            this.AssetCount = new Long(source.AssetCount);
        }
        if (source.ExcludeAssetCount != null) {
            this.ExcludeAssetCount = new Long(source.ExcludeAssetCount);
        }
        if (source.ScanPlanStatus != null) {
            this.ScanPlanStatus = new String(source.ScanPlanStatus);
        }
        if (source.TaskCount != null) {
            this.TaskCount = new Long(source.TaskCount);
        }
        if (source.ScanPlanTimezone != null) {
            this.ScanPlanTimezone = new String(source.ScanPlanTimezone);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ID", this.ID);
        this.setParamSimple(map, prefix + "CreateAppID", this.CreateAppID);
        this.setParamSimple(map, prefix + "ScanPlanName", this.ScanPlanName);
        this.setParamSimple(map, prefix + "ScanPlanContent", this.ScanPlanContent);
        this.setParamSimple(map, prefix + "ScanModule", this.ScanModule);
        this.setParamSimple(map, prefix + "ScanItem", this.ScanItem);
        this.setParamSimple(map, prefix + "ScanAssetType", this.ScanAssetType);
        this.setParamSimple(map, prefix + "TargetAppIDCount", this.TargetAppIDCount);
        this.setParamSimple(map, prefix + "AssetCount", this.AssetCount);
        this.setParamSimple(map, prefix + "ExcludeAssetCount", this.ExcludeAssetCount);
        this.setParamSimple(map, prefix + "ScanPlanStatus", this.ScanPlanStatus);
        this.setParamSimple(map, prefix + "TaskCount", this.TaskCount);
        this.setParamSimple(map, prefix + "ScanPlanTimezone", this.ScanPlanTimezone);

    }
}

