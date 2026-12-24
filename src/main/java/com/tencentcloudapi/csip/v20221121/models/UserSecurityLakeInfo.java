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

public class UserSecurityLakeInfo extends AbstractModel {

    /**
    * APPID
    */
    @SerializedName("AppID")
    @Expose
    private Long AppID;

    /**
    * UIN
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * Account nickname.
    */
    @SerializedName("NickName")
    @Expose
    private String NickName;

    /**
    * Affiliated department.
    */
    @SerializedName("NodeName")
    @Expose
    private String NodeName;

    /**
    * Log access volume under the account.
    */
    @SerializedName("LogIngestion")
    @Expose
    private Long LogIngestion;

    /**
    * Log storage volume under the account.
    */
    @SerializedName("LogStorage")
    @Expose
    private Long LogStorage;

    /**
    * Whether it is shared. 1: shared; 2: not shared.
    */
    @SerializedName("IsShared")
    @Expose
    private Long IsShared;

    /**
    * Whether it is purchased separately. 1-Purchased separately; 2-Not purchased separately.
    */
    @SerializedName("IsSelfBuy")
    @Expose
    private Long IsSelfBuy;

    /**
    * Quota source account.
    */
    @SerializedName("ShareFromAppID")
    @Expose
    private Long ShareFromAppID;

    /**
    * Whether it is isolated.
    */
    @SerializedName("IsIsolating")
    @Expose
    private Boolean IsIsolating;

    /**
    * Whether it is being cleaned.
    */
    @SerializedName("IsDataCleaning")
    @Expose
    private Boolean IsDataCleaning;

    /**
    * Cloud type.
    */
    @SerializedName("CloudType")
    @Expose
    private Long CloudType;

    /**
     * Get APPID 
     * @return AppID APPID
     */
    public Long getAppID() {
        return this.AppID;
    }

    /**
     * Set APPID
     * @param AppID APPID
     */
    public void setAppID(Long AppID) {
        this.AppID = AppID;
    }

    /**
     * Get UIN 
     * @return Uin UIN
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set UIN
     * @param Uin UIN
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get Account nickname. 
     * @return NickName Account nickname.
     */
    public String getNickName() {
        return this.NickName;
    }

    /**
     * Set Account nickname.
     * @param NickName Account nickname.
     */
    public void setNickName(String NickName) {
        this.NickName = NickName;
    }

    /**
     * Get Affiliated department. 
     * @return NodeName Affiliated department.
     */
    public String getNodeName() {
        return this.NodeName;
    }

    /**
     * Set Affiliated department.
     * @param NodeName Affiliated department.
     */
    public void setNodeName(String NodeName) {
        this.NodeName = NodeName;
    }

    /**
     * Get Log access volume under the account. 
     * @return LogIngestion Log access volume under the account.
     */
    public Long getLogIngestion() {
        return this.LogIngestion;
    }

    /**
     * Set Log access volume under the account.
     * @param LogIngestion Log access volume under the account.
     */
    public void setLogIngestion(Long LogIngestion) {
        this.LogIngestion = LogIngestion;
    }

    /**
     * Get Log storage volume under the account. 
     * @return LogStorage Log storage volume under the account.
     */
    public Long getLogStorage() {
        return this.LogStorage;
    }

    /**
     * Set Log storage volume under the account.
     * @param LogStorage Log storage volume under the account.
     */
    public void setLogStorage(Long LogStorage) {
        this.LogStorage = LogStorage;
    }

    /**
     * Get Whether it is shared. 1: shared; 2: not shared. 
     * @return IsShared Whether it is shared. 1: shared; 2: not shared.
     */
    public Long getIsShared() {
        return this.IsShared;
    }

    /**
     * Set Whether it is shared. 1: shared; 2: not shared.
     * @param IsShared Whether it is shared. 1: shared; 2: not shared.
     */
    public void setIsShared(Long IsShared) {
        this.IsShared = IsShared;
    }

    /**
     * Get Whether it is purchased separately. 1-Purchased separately; 2-Not purchased separately. 
     * @return IsSelfBuy Whether it is purchased separately. 1-Purchased separately; 2-Not purchased separately.
     */
    public Long getIsSelfBuy() {
        return this.IsSelfBuy;
    }

    /**
     * Set Whether it is purchased separately. 1-Purchased separately; 2-Not purchased separately.
     * @param IsSelfBuy Whether it is purchased separately. 1-Purchased separately; 2-Not purchased separately.
     */
    public void setIsSelfBuy(Long IsSelfBuy) {
        this.IsSelfBuy = IsSelfBuy;
    }

    /**
     * Get Quota source account. 
     * @return ShareFromAppID Quota source account.
     */
    public Long getShareFromAppID() {
        return this.ShareFromAppID;
    }

    /**
     * Set Quota source account.
     * @param ShareFromAppID Quota source account.
     */
    public void setShareFromAppID(Long ShareFromAppID) {
        this.ShareFromAppID = ShareFromAppID;
    }

    /**
     * Get Whether it is isolated. 
     * @return IsIsolating Whether it is isolated.
     */
    public Boolean getIsIsolating() {
        return this.IsIsolating;
    }

    /**
     * Set Whether it is isolated.
     * @param IsIsolating Whether it is isolated.
     */
    public void setIsIsolating(Boolean IsIsolating) {
        this.IsIsolating = IsIsolating;
    }

    /**
     * Get Whether it is being cleaned. 
     * @return IsDataCleaning Whether it is being cleaned.
     */
    public Boolean getIsDataCleaning() {
        return this.IsDataCleaning;
    }

    /**
     * Set Whether it is being cleaned.
     * @param IsDataCleaning Whether it is being cleaned.
     */
    public void setIsDataCleaning(Boolean IsDataCleaning) {
        this.IsDataCleaning = IsDataCleaning;
    }

    /**
     * Get Cloud type. 
     * @return CloudType Cloud type.
     */
    public Long getCloudType() {
        return this.CloudType;
    }

    /**
     * Set Cloud type.
     * @param CloudType Cloud type.
     */
    public void setCloudType(Long CloudType) {
        this.CloudType = CloudType;
    }

    public UserSecurityLakeInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UserSecurityLakeInfo(UserSecurityLakeInfo source) {
        if (source.AppID != null) {
            this.AppID = new Long(source.AppID);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.NickName != null) {
            this.NickName = new String(source.NickName);
        }
        if (source.NodeName != null) {
            this.NodeName = new String(source.NodeName);
        }
        if (source.LogIngestion != null) {
            this.LogIngestion = new Long(source.LogIngestion);
        }
        if (source.LogStorage != null) {
            this.LogStorage = new Long(source.LogStorage);
        }
        if (source.IsShared != null) {
            this.IsShared = new Long(source.IsShared);
        }
        if (source.IsSelfBuy != null) {
            this.IsSelfBuy = new Long(source.IsSelfBuy);
        }
        if (source.ShareFromAppID != null) {
            this.ShareFromAppID = new Long(source.ShareFromAppID);
        }
        if (source.IsIsolating != null) {
            this.IsIsolating = new Boolean(source.IsIsolating);
        }
        if (source.IsDataCleaning != null) {
            this.IsDataCleaning = new Boolean(source.IsDataCleaning);
        }
        if (source.CloudType != null) {
            this.CloudType = new Long(source.CloudType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppID", this.AppID);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "NickName", this.NickName);
        this.setParamSimple(map, prefix + "NodeName", this.NodeName);
        this.setParamSimple(map, prefix + "LogIngestion", this.LogIngestion);
        this.setParamSimple(map, prefix + "LogStorage", this.LogStorage);
        this.setParamSimple(map, prefix + "IsShared", this.IsShared);
        this.setParamSimple(map, prefix + "IsSelfBuy", this.IsSelfBuy);
        this.setParamSimple(map, prefix + "ShareFromAppID", this.ShareFromAppID);
        this.setParamSimple(map, prefix + "IsIsolating", this.IsIsolating);
        this.setParamSimple(map, prefix + "IsDataCleaning", this.IsDataCleaning);
        this.setParamSimple(map, prefix + "CloudType", this.CloudType);

    }
}

