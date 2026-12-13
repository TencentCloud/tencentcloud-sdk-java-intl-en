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
package com.tencentcloudapi.kms.v20190118.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GetServiceStatusResponse extends AbstractModel {

    /**
    * <p>Whether the KMS service is enabled. true means enabled</p>
    */
    @SerializedName("ServiceEnabled")
    @Expose
    private Boolean ServiceEnabled;

    /**
    * <p>Service unavailability type: 0-not purchased, 1-normal, 2-service suspended due to overdue payments, 3-resource release</p>
    */
    @SerializedName("InvalidType")
    @Expose
    private Long InvalidType;

    /**
    * <p>0-Standard Edition, 1-Flagship Edition</p>
    */
    @SerializedName("UserLevel")
    @Expose
    private Long UserLevel;

    /**
    * <p>Expiry time of the flagship edition (Epoch Unix Timestamp).</p>
    */
    @SerializedName("ProExpireTime")
    @Expose
    private Long ProExpireTime;

    /**
    * <p>Whether the flagship edition is automatically renewed: 0-no auto-renewal, 1-auto-renewal</p>
    */
    @SerializedName("ProRenewFlag")
    @Expose
    private Long ProRenewFlag;

    /**
    * <p>Unique identifier of the flagship edition purchase record. If the flagship edition is not activated, the return value is empty.</p>
    */
    @SerializedName("ProResourceId")
    @Expose
    private String ProResourceId;

    /**
    * <p>Whether to enable managed by KMS</p>
    */
    @SerializedName("ExclusiveVSMEnabled")
    @Expose
    private Boolean ExclusiveVSMEnabled;

    /**
    * <p>Whether to enable KMS exclusive edition</p>
    */
    @SerializedName("ExclusiveHSMEnabled")
    @Expose
    private Boolean ExclusiveHSMEnabled;

    /**
    * <p>KMS subscription information.</p>
    */
    @SerializedName("SubscriptionInfo")
    @Expose
    private String SubscriptionInfo;

    /**
    * <p>Return the usage quantity of KMS user secret key</p>
    */
    @SerializedName("CmkUserCount")
    @Expose
    private Long CmkUserCount;

    /**
    * <p>Return the specification quantity of KMS user secret keys</p>
    */
    @SerializedName("CmkLimit")
    @Expose
    private Long CmkLimit;

    /**
    * <p>Return the dedicated cluster group</p>
    */
    @SerializedName("ExclusiveHSMList")
    @Expose
    private ExclusiveHSM [] ExclusiveHSMList;

    /**
    * <p>Indicates whether data key management is supported. 1: supported. 0: not supported.</p>
    */
    @SerializedName("IsAllowedDataKeyHosted")
    @Expose
    private Boolean IsAllowedDataKeyHosted;

    /**
    * <p>Valid when IsAllowedDataKeyHosted is 1. Purchase quota of the data key</p>
    */
    @SerializedName("DataKeyLimit")
    @Expose
    private Long DataKeyLimit;

    /**
    * <p>Valid at that time when IsAllowedDataKeyHosted is 1. Data key free quota.</p>
    */
    @SerializedName("FreeDataKeyLimit")
    @Expose
    private Long FreeDataKeyLimit;

    /**
    * <p>Valid when IsAllowedDataKeyHosted is 1. Number of used data keys.</p>
    */
    @SerializedName("DataKeyUsedCount")
    @Expose
    private Long DataKeyUsedCount;

    /**
    * <p>Target region info of the sync task</p>
    */
    @SerializedName("SyncTaskList")
    @Expose
    private DestinationSyncConfig [] SyncTaskList;

    /**
    * <p>Whether sync task is supported. true: supported, false: unsupported.</p>
    */
    @SerializedName("IsAllowedSync")
    @Expose
    private Boolean IsAllowedSync;

    /**
    * <p>QPS in the region</p>
    */
    @SerializedName("QpsLimit")
    @Expose
    private Long QpsLimit;

    /**
    * <p>Total QPS value</p>
    */
    @SerializedName("QpsTotalLimit")
    @Expose
    private Long QpsTotalLimit;

    /**
    * <p>QPS in the region</p>
    */
    @SerializedName("RegionsQps")
    @Expose
    private RegionQps [] RegionsQps;

    /**
    * <p>Regional information of the resource</p>
    */
    @SerializedName("ResourceZone")
    @Expose
    private Long ResourceZone;

    /**
    * <p>Regional availability zone info of the resource</p>
    */
    @SerializedName("ResourceRegion")
    @Expose
    private Long ResourceRegion;

    /**
    * <p>Multi-account activation limit</p><p>Unit: count</p>
    */
    @SerializedName("MultiAccountLimit")
    @Expose
    private Long MultiAccountLimit;

    /**
    * <p>Multi-account enablement count</p><p>Unit: count</p>
    */
    @SerializedName("MultiAccountUsedCount")
    @Expose
    private Long MultiAccountUsedCount;

    /**
    * <p>Number of expansion packages for the root key</p><p>Unit: count</p>
    */
    @SerializedName("CmkExtPackCount")
    @Expose
    private Long CmkExtPackCount;

    /**
    * The unique request ID, generated by the server, will be returned for every request (if the request fails to reach the server for other reasons, the request will not obtain a RequestId). RequestId is required for locating a problem.
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>Whether the KMS service is enabled. true means enabled</p> 
     * @return ServiceEnabled <p>Whether the KMS service is enabled. true means enabled</p>
     */
    public Boolean getServiceEnabled() {
        return this.ServiceEnabled;
    }

    /**
     * Set <p>Whether the KMS service is enabled. true means enabled</p>
     * @param ServiceEnabled <p>Whether the KMS service is enabled. true means enabled</p>
     */
    public void setServiceEnabled(Boolean ServiceEnabled) {
        this.ServiceEnabled = ServiceEnabled;
    }

    /**
     * Get <p>Service unavailability type: 0-not purchased, 1-normal, 2-service suspended due to overdue payments, 3-resource release</p> 
     * @return InvalidType <p>Service unavailability type: 0-not purchased, 1-normal, 2-service suspended due to overdue payments, 3-resource release</p>
     */
    public Long getInvalidType() {
        return this.InvalidType;
    }

    /**
     * Set <p>Service unavailability type: 0-not purchased, 1-normal, 2-service suspended due to overdue payments, 3-resource release</p>
     * @param InvalidType <p>Service unavailability type: 0-not purchased, 1-normal, 2-service suspended due to overdue payments, 3-resource release</p>
     */
    public void setInvalidType(Long InvalidType) {
        this.InvalidType = InvalidType;
    }

    /**
     * Get <p>0-Standard Edition, 1-Flagship Edition</p> 
     * @return UserLevel <p>0-Standard Edition, 1-Flagship Edition</p>
     */
    public Long getUserLevel() {
        return this.UserLevel;
    }

    /**
     * Set <p>0-Standard Edition, 1-Flagship Edition</p>
     * @param UserLevel <p>0-Standard Edition, 1-Flagship Edition</p>
     */
    public void setUserLevel(Long UserLevel) {
        this.UserLevel = UserLevel;
    }

    /**
     * Get <p>Expiry time of the flagship edition (Epoch Unix Timestamp).</p> 
     * @return ProExpireTime <p>Expiry time of the flagship edition (Epoch Unix Timestamp).</p>
     */
    public Long getProExpireTime() {
        return this.ProExpireTime;
    }

    /**
     * Set <p>Expiry time of the flagship edition (Epoch Unix Timestamp).</p>
     * @param ProExpireTime <p>Expiry time of the flagship edition (Epoch Unix Timestamp).</p>
     */
    public void setProExpireTime(Long ProExpireTime) {
        this.ProExpireTime = ProExpireTime;
    }

    /**
     * Get <p>Whether the flagship edition is automatically renewed: 0-no auto-renewal, 1-auto-renewal</p> 
     * @return ProRenewFlag <p>Whether the flagship edition is automatically renewed: 0-no auto-renewal, 1-auto-renewal</p>
     */
    public Long getProRenewFlag() {
        return this.ProRenewFlag;
    }

    /**
     * Set <p>Whether the flagship edition is automatically renewed: 0-no auto-renewal, 1-auto-renewal</p>
     * @param ProRenewFlag <p>Whether the flagship edition is automatically renewed: 0-no auto-renewal, 1-auto-renewal</p>
     */
    public void setProRenewFlag(Long ProRenewFlag) {
        this.ProRenewFlag = ProRenewFlag;
    }

    /**
     * Get <p>Unique identifier of the flagship edition purchase record. If the flagship edition is not activated, the return value is empty.</p> 
     * @return ProResourceId <p>Unique identifier of the flagship edition purchase record. If the flagship edition is not activated, the return value is empty.</p>
     */
    public String getProResourceId() {
        return this.ProResourceId;
    }

    /**
     * Set <p>Unique identifier of the flagship edition purchase record. If the flagship edition is not activated, the return value is empty.</p>
     * @param ProResourceId <p>Unique identifier of the flagship edition purchase record. If the flagship edition is not activated, the return value is empty.</p>
     */
    public void setProResourceId(String ProResourceId) {
        this.ProResourceId = ProResourceId;
    }

    /**
     * Get <p>Whether to enable managed by KMS</p> 
     * @return ExclusiveVSMEnabled <p>Whether to enable managed by KMS</p>
     */
    public Boolean getExclusiveVSMEnabled() {
        return this.ExclusiveVSMEnabled;
    }

    /**
     * Set <p>Whether to enable managed by KMS</p>
     * @param ExclusiveVSMEnabled <p>Whether to enable managed by KMS</p>
     */
    public void setExclusiveVSMEnabled(Boolean ExclusiveVSMEnabled) {
        this.ExclusiveVSMEnabled = ExclusiveVSMEnabled;
    }

    /**
     * Get <p>Whether to enable KMS exclusive edition</p> 
     * @return ExclusiveHSMEnabled <p>Whether to enable KMS exclusive edition</p>
     */
    public Boolean getExclusiveHSMEnabled() {
        return this.ExclusiveHSMEnabled;
    }

    /**
     * Set <p>Whether to enable KMS exclusive edition</p>
     * @param ExclusiveHSMEnabled <p>Whether to enable KMS exclusive edition</p>
     */
    public void setExclusiveHSMEnabled(Boolean ExclusiveHSMEnabled) {
        this.ExclusiveHSMEnabled = ExclusiveHSMEnabled;
    }

    /**
     * Get <p>KMS subscription information.</p> 
     * @return SubscriptionInfo <p>KMS subscription information.</p>
     */
    public String getSubscriptionInfo() {
        return this.SubscriptionInfo;
    }

    /**
     * Set <p>KMS subscription information.</p>
     * @param SubscriptionInfo <p>KMS subscription information.</p>
     */
    public void setSubscriptionInfo(String SubscriptionInfo) {
        this.SubscriptionInfo = SubscriptionInfo;
    }

    /**
     * Get <p>Return the usage quantity of KMS user secret key</p> 
     * @return CmkUserCount <p>Return the usage quantity of KMS user secret key</p>
     */
    public Long getCmkUserCount() {
        return this.CmkUserCount;
    }

    /**
     * Set <p>Return the usage quantity of KMS user secret key</p>
     * @param CmkUserCount <p>Return the usage quantity of KMS user secret key</p>
     */
    public void setCmkUserCount(Long CmkUserCount) {
        this.CmkUserCount = CmkUserCount;
    }

    /**
     * Get <p>Return the specification quantity of KMS user secret keys</p> 
     * @return CmkLimit <p>Return the specification quantity of KMS user secret keys</p>
     */
    public Long getCmkLimit() {
        return this.CmkLimit;
    }

    /**
     * Set <p>Return the specification quantity of KMS user secret keys</p>
     * @param CmkLimit <p>Return the specification quantity of KMS user secret keys</p>
     */
    public void setCmkLimit(Long CmkLimit) {
        this.CmkLimit = CmkLimit;
    }

    /**
     * Get <p>Return the dedicated cluster group</p> 
     * @return ExclusiveHSMList <p>Return the dedicated cluster group</p>
     */
    public ExclusiveHSM [] getExclusiveHSMList() {
        return this.ExclusiveHSMList;
    }

    /**
     * Set <p>Return the dedicated cluster group</p>
     * @param ExclusiveHSMList <p>Return the dedicated cluster group</p>
     */
    public void setExclusiveHSMList(ExclusiveHSM [] ExclusiveHSMList) {
        this.ExclusiveHSMList = ExclusiveHSMList;
    }

    /**
     * Get <p>Indicates whether data key management is supported. 1: supported. 0: not supported.</p> 
     * @return IsAllowedDataKeyHosted <p>Indicates whether data key management is supported. 1: supported. 0: not supported.</p>
     */
    public Boolean getIsAllowedDataKeyHosted() {
        return this.IsAllowedDataKeyHosted;
    }

    /**
     * Set <p>Indicates whether data key management is supported. 1: supported. 0: not supported.</p>
     * @param IsAllowedDataKeyHosted <p>Indicates whether data key management is supported. 1: supported. 0: not supported.</p>
     */
    public void setIsAllowedDataKeyHosted(Boolean IsAllowedDataKeyHosted) {
        this.IsAllowedDataKeyHosted = IsAllowedDataKeyHosted;
    }

    /**
     * Get <p>Valid when IsAllowedDataKeyHosted is 1. Purchase quota of the data key</p> 
     * @return DataKeyLimit <p>Valid when IsAllowedDataKeyHosted is 1. Purchase quota of the data key</p>
     */
    public Long getDataKeyLimit() {
        return this.DataKeyLimit;
    }

    /**
     * Set <p>Valid when IsAllowedDataKeyHosted is 1. Purchase quota of the data key</p>
     * @param DataKeyLimit <p>Valid when IsAllowedDataKeyHosted is 1. Purchase quota of the data key</p>
     */
    public void setDataKeyLimit(Long DataKeyLimit) {
        this.DataKeyLimit = DataKeyLimit;
    }

    /**
     * Get <p>Valid at that time when IsAllowedDataKeyHosted is 1. Data key free quota.</p> 
     * @return FreeDataKeyLimit <p>Valid at that time when IsAllowedDataKeyHosted is 1. Data key free quota.</p>
     */
    public Long getFreeDataKeyLimit() {
        return this.FreeDataKeyLimit;
    }

    /**
     * Set <p>Valid at that time when IsAllowedDataKeyHosted is 1. Data key free quota.</p>
     * @param FreeDataKeyLimit <p>Valid at that time when IsAllowedDataKeyHosted is 1. Data key free quota.</p>
     */
    public void setFreeDataKeyLimit(Long FreeDataKeyLimit) {
        this.FreeDataKeyLimit = FreeDataKeyLimit;
    }

    /**
     * Get <p>Valid when IsAllowedDataKeyHosted is 1. Number of used data keys.</p> 
     * @return DataKeyUsedCount <p>Valid when IsAllowedDataKeyHosted is 1. Number of used data keys.</p>
     */
    public Long getDataKeyUsedCount() {
        return this.DataKeyUsedCount;
    }

    /**
     * Set <p>Valid when IsAllowedDataKeyHosted is 1. Number of used data keys.</p>
     * @param DataKeyUsedCount <p>Valid when IsAllowedDataKeyHosted is 1. Number of used data keys.</p>
     */
    public void setDataKeyUsedCount(Long DataKeyUsedCount) {
        this.DataKeyUsedCount = DataKeyUsedCount;
    }

    /**
     * Get <p>Target region info of the sync task</p> 
     * @return SyncTaskList <p>Target region info of the sync task</p>
     */
    public DestinationSyncConfig [] getSyncTaskList() {
        return this.SyncTaskList;
    }

    /**
     * Set <p>Target region info of the sync task</p>
     * @param SyncTaskList <p>Target region info of the sync task</p>
     */
    public void setSyncTaskList(DestinationSyncConfig [] SyncTaskList) {
        this.SyncTaskList = SyncTaskList;
    }

    /**
     * Get <p>Whether sync task is supported. true: supported, false: unsupported.</p> 
     * @return IsAllowedSync <p>Whether sync task is supported. true: supported, false: unsupported.</p>
     */
    public Boolean getIsAllowedSync() {
        return this.IsAllowedSync;
    }

    /**
     * Set <p>Whether sync task is supported. true: supported, false: unsupported.</p>
     * @param IsAllowedSync <p>Whether sync task is supported. true: supported, false: unsupported.</p>
     */
    public void setIsAllowedSync(Boolean IsAllowedSync) {
        this.IsAllowedSync = IsAllowedSync;
    }

    /**
     * Get <p>QPS in the region</p> 
     * @return QpsLimit <p>QPS in the region</p>
     */
    public Long getQpsLimit() {
        return this.QpsLimit;
    }

    /**
     * Set <p>QPS in the region</p>
     * @param QpsLimit <p>QPS in the region</p>
     */
    public void setQpsLimit(Long QpsLimit) {
        this.QpsLimit = QpsLimit;
    }

    /**
     * Get <p>Total QPS value</p> 
     * @return QpsTotalLimit <p>Total QPS value</p>
     */
    public Long getQpsTotalLimit() {
        return this.QpsTotalLimit;
    }

    /**
     * Set <p>Total QPS value</p>
     * @param QpsTotalLimit <p>Total QPS value</p>
     */
    public void setQpsTotalLimit(Long QpsTotalLimit) {
        this.QpsTotalLimit = QpsTotalLimit;
    }

    /**
     * Get <p>QPS in the region</p> 
     * @return RegionsQps <p>QPS in the region</p>
     */
    public RegionQps [] getRegionsQps() {
        return this.RegionsQps;
    }

    /**
     * Set <p>QPS in the region</p>
     * @param RegionsQps <p>QPS in the region</p>
     */
    public void setRegionsQps(RegionQps [] RegionsQps) {
        this.RegionsQps = RegionsQps;
    }

    /**
     * Get <p>Regional information of the resource</p> 
     * @return ResourceZone <p>Regional information of the resource</p>
     */
    public Long getResourceZone() {
        return this.ResourceZone;
    }

    /**
     * Set <p>Regional information of the resource</p>
     * @param ResourceZone <p>Regional information of the resource</p>
     */
    public void setResourceZone(Long ResourceZone) {
        this.ResourceZone = ResourceZone;
    }

    /**
     * Get <p>Regional availability zone info of the resource</p> 
     * @return ResourceRegion <p>Regional availability zone info of the resource</p>
     */
    public Long getResourceRegion() {
        return this.ResourceRegion;
    }

    /**
     * Set <p>Regional availability zone info of the resource</p>
     * @param ResourceRegion <p>Regional availability zone info of the resource</p>
     */
    public void setResourceRegion(Long ResourceRegion) {
        this.ResourceRegion = ResourceRegion;
    }

    /**
     * Get <p>Multi-account activation limit</p><p>Unit: count</p> 
     * @return MultiAccountLimit <p>Multi-account activation limit</p><p>Unit: count</p>
     */
    public Long getMultiAccountLimit() {
        return this.MultiAccountLimit;
    }

    /**
     * Set <p>Multi-account activation limit</p><p>Unit: count</p>
     * @param MultiAccountLimit <p>Multi-account activation limit</p><p>Unit: count</p>
     */
    public void setMultiAccountLimit(Long MultiAccountLimit) {
        this.MultiAccountLimit = MultiAccountLimit;
    }

    /**
     * Get <p>Multi-account enablement count</p><p>Unit: count</p> 
     * @return MultiAccountUsedCount <p>Multi-account enablement count</p><p>Unit: count</p>
     */
    public Long getMultiAccountUsedCount() {
        return this.MultiAccountUsedCount;
    }

    /**
     * Set <p>Multi-account enablement count</p><p>Unit: count</p>
     * @param MultiAccountUsedCount <p>Multi-account enablement count</p><p>Unit: count</p>
     */
    public void setMultiAccountUsedCount(Long MultiAccountUsedCount) {
        this.MultiAccountUsedCount = MultiAccountUsedCount;
    }

    /**
     * Get <p>Number of expansion packages for the root key</p><p>Unit: count</p> 
     * @return CmkExtPackCount <p>Number of expansion packages for the root key</p><p>Unit: count</p>
     */
    public Long getCmkExtPackCount() {
        return this.CmkExtPackCount;
    }

    /**
     * Set <p>Number of expansion packages for the root key</p><p>Unit: count</p>
     * @param CmkExtPackCount <p>Number of expansion packages for the root key</p><p>Unit: count</p>
     */
    public void setCmkExtPackCount(Long CmkExtPackCount) {
        this.CmkExtPackCount = CmkExtPackCount;
    }

    /**
     * Get The unique request ID, generated by the server, will be returned for every request (if the request fails to reach the server for other reasons, the request will not obtain a RequestId). RequestId is required for locating a problem. 
     * @return RequestId The unique request ID, generated by the server, will be returned for every request (if the request fails to reach the server for other reasons, the request will not obtain a RequestId). RequestId is required for locating a problem.
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set The unique request ID, generated by the server, will be returned for every request (if the request fails to reach the server for other reasons, the request will not obtain a RequestId). RequestId is required for locating a problem.
     * @param RequestId The unique request ID, generated by the server, will be returned for every request (if the request fails to reach the server for other reasons, the request will not obtain a RequestId). RequestId is required for locating a problem.
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public GetServiceStatusResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetServiceStatusResponse(GetServiceStatusResponse source) {
        if (source.ServiceEnabled != null) {
            this.ServiceEnabled = new Boolean(source.ServiceEnabled);
        }
        if (source.InvalidType != null) {
            this.InvalidType = new Long(source.InvalidType);
        }
        if (source.UserLevel != null) {
            this.UserLevel = new Long(source.UserLevel);
        }
        if (source.ProExpireTime != null) {
            this.ProExpireTime = new Long(source.ProExpireTime);
        }
        if (source.ProRenewFlag != null) {
            this.ProRenewFlag = new Long(source.ProRenewFlag);
        }
        if (source.ProResourceId != null) {
            this.ProResourceId = new String(source.ProResourceId);
        }
        if (source.ExclusiveVSMEnabled != null) {
            this.ExclusiveVSMEnabled = new Boolean(source.ExclusiveVSMEnabled);
        }
        if (source.ExclusiveHSMEnabled != null) {
            this.ExclusiveHSMEnabled = new Boolean(source.ExclusiveHSMEnabled);
        }
        if (source.SubscriptionInfo != null) {
            this.SubscriptionInfo = new String(source.SubscriptionInfo);
        }
        if (source.CmkUserCount != null) {
            this.CmkUserCount = new Long(source.CmkUserCount);
        }
        if (source.CmkLimit != null) {
            this.CmkLimit = new Long(source.CmkLimit);
        }
        if (source.ExclusiveHSMList != null) {
            this.ExclusiveHSMList = new ExclusiveHSM[source.ExclusiveHSMList.length];
            for (int i = 0; i < source.ExclusiveHSMList.length; i++) {
                this.ExclusiveHSMList[i] = new ExclusiveHSM(source.ExclusiveHSMList[i]);
            }
        }
        if (source.IsAllowedDataKeyHosted != null) {
            this.IsAllowedDataKeyHosted = new Boolean(source.IsAllowedDataKeyHosted);
        }
        if (source.DataKeyLimit != null) {
            this.DataKeyLimit = new Long(source.DataKeyLimit);
        }
        if (source.FreeDataKeyLimit != null) {
            this.FreeDataKeyLimit = new Long(source.FreeDataKeyLimit);
        }
        if (source.DataKeyUsedCount != null) {
            this.DataKeyUsedCount = new Long(source.DataKeyUsedCount);
        }
        if (source.SyncTaskList != null) {
            this.SyncTaskList = new DestinationSyncConfig[source.SyncTaskList.length];
            for (int i = 0; i < source.SyncTaskList.length; i++) {
                this.SyncTaskList[i] = new DestinationSyncConfig(source.SyncTaskList[i]);
            }
        }
        if (source.IsAllowedSync != null) {
            this.IsAllowedSync = new Boolean(source.IsAllowedSync);
        }
        if (source.QpsLimit != null) {
            this.QpsLimit = new Long(source.QpsLimit);
        }
        if (source.QpsTotalLimit != null) {
            this.QpsTotalLimit = new Long(source.QpsTotalLimit);
        }
        if (source.RegionsQps != null) {
            this.RegionsQps = new RegionQps[source.RegionsQps.length];
            for (int i = 0; i < source.RegionsQps.length; i++) {
                this.RegionsQps[i] = new RegionQps(source.RegionsQps[i]);
            }
        }
        if (source.ResourceZone != null) {
            this.ResourceZone = new Long(source.ResourceZone);
        }
        if (source.ResourceRegion != null) {
            this.ResourceRegion = new Long(source.ResourceRegion);
        }
        if (source.MultiAccountLimit != null) {
            this.MultiAccountLimit = new Long(source.MultiAccountLimit);
        }
        if (source.MultiAccountUsedCount != null) {
            this.MultiAccountUsedCount = new Long(source.MultiAccountUsedCount);
        }
        if (source.CmkExtPackCount != null) {
            this.CmkExtPackCount = new Long(source.CmkExtPackCount);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ServiceEnabled", this.ServiceEnabled);
        this.setParamSimple(map, prefix + "InvalidType", this.InvalidType);
        this.setParamSimple(map, prefix + "UserLevel", this.UserLevel);
        this.setParamSimple(map, prefix + "ProExpireTime", this.ProExpireTime);
        this.setParamSimple(map, prefix + "ProRenewFlag", this.ProRenewFlag);
        this.setParamSimple(map, prefix + "ProResourceId", this.ProResourceId);
        this.setParamSimple(map, prefix + "ExclusiveVSMEnabled", this.ExclusiveVSMEnabled);
        this.setParamSimple(map, prefix + "ExclusiveHSMEnabled", this.ExclusiveHSMEnabled);
        this.setParamSimple(map, prefix + "SubscriptionInfo", this.SubscriptionInfo);
        this.setParamSimple(map, prefix + "CmkUserCount", this.CmkUserCount);
        this.setParamSimple(map, prefix + "CmkLimit", this.CmkLimit);
        this.setParamArrayObj(map, prefix + "ExclusiveHSMList.", this.ExclusiveHSMList);
        this.setParamSimple(map, prefix + "IsAllowedDataKeyHosted", this.IsAllowedDataKeyHosted);
        this.setParamSimple(map, prefix + "DataKeyLimit", this.DataKeyLimit);
        this.setParamSimple(map, prefix + "FreeDataKeyLimit", this.FreeDataKeyLimit);
        this.setParamSimple(map, prefix + "DataKeyUsedCount", this.DataKeyUsedCount);
        this.setParamArrayObj(map, prefix + "SyncTaskList.", this.SyncTaskList);
        this.setParamSimple(map, prefix + "IsAllowedSync", this.IsAllowedSync);
        this.setParamSimple(map, prefix + "QpsLimit", this.QpsLimit);
        this.setParamSimple(map, prefix + "QpsTotalLimit", this.QpsTotalLimit);
        this.setParamArrayObj(map, prefix + "RegionsQps.", this.RegionsQps);
        this.setParamSimple(map, prefix + "ResourceZone", this.ResourceZone);
        this.setParamSimple(map, prefix + "ResourceRegion", this.ResourceRegion);
        this.setParamSimple(map, prefix + "MultiAccountLimit", this.MultiAccountLimit);
        this.setParamSimple(map, prefix + "MultiAccountUsedCount", this.MultiAccountUsedCount);
        this.setParamSimple(map, prefix + "CmkExtPackCount", this.CmkExtPackCount);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

