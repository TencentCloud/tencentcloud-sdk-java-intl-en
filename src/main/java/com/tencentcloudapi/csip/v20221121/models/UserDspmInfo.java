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

public class UserDspmInfo extends AbstractModel {

    /**
    * <p>APPID</p>
    */
    @SerializedName("AppID")
    @Expose
    private Long AppID;

    /**
    * <p>UIN</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>Account nickname.</p>
    */
    @SerializedName("NickName")
    @Expose
    private String NickName;

    /**
    * <p>Number of database assets under the account</p>
    */
    @SerializedName("AssetNum")
    @Expose
    private Long AssetNum;

    /**
    * <p>Number of security analysis database assets enabled under the account</p>
    */
    @SerializedName("UsedAssetNum")
    @Expose
    private Long UsedAssetNum;

    /**
    * <p>Whether it is shared. 1: shared. 2: not shared.</p>
    */
    @SerializedName("IsShared")
    @Expose
    private Long IsShared;

    /**
    * <p>Whether to purchase separately. 1: purchased separately; 2: not purchased separately</p>
    */
    @SerializedName("IsSelfBuy")
    @Expose
    private Long IsSelfBuy;

    /**
    * <p>Quota source account</p>
    */
    @SerializedName("ShareFromAppID")
    @Expose
    private Long ShareFromAppID;

    /**
    * <p>Cloud type (0: Tencent Cloud 1: Amazon Web Services 2: Microsoft Azure 3: Google Cloud 4: Alibaba Cloud 5: Huawei Cloud)</p>
    */
    @SerializedName("CloudType")
    @Expose
    private Long CloudType;

    /**
    * <p>Whether the account is isolated</p>
    */
    @SerializedName("IsIsolating")
    @Expose
    private Boolean IsIsolating;

    /**
    * <p>Whether data clearing is underway</p>
    */
    @SerializedName("IsDataCleaning")
    @Expose
    private Boolean IsDataCleaning;

    /**
    * <p>Group account role (member-ordinary member/admin-admin/delegatedAdmin-delegated admin). It is empty for non-group accounts.</p>
    */
    @SerializedName("Role")
    @Expose
    private String Role;

    /**
    * <p>Department name, empty for unassigned departments or non-group accounts</p>
    */
    @SerializedName("NodeName")
    @Expose
    private String NodeName;

    /**
     * Get <p>APPID</p> 
     * @return AppID <p>APPID</p>
     */
    public Long getAppID() {
        return this.AppID;
    }

    /**
     * Set <p>APPID</p>
     * @param AppID <p>APPID</p>
     */
    public void setAppID(Long AppID) {
        this.AppID = AppID;
    }

    /**
     * Get <p>UIN</p> 
     * @return Uin <p>UIN</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>UIN</p>
     * @param Uin <p>UIN</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>Account nickname.</p> 
     * @return NickName <p>Account nickname.</p>
     */
    public String getNickName() {
        return this.NickName;
    }

    /**
     * Set <p>Account nickname.</p>
     * @param NickName <p>Account nickname.</p>
     */
    public void setNickName(String NickName) {
        this.NickName = NickName;
    }

    /**
     * Get <p>Number of database assets under the account</p> 
     * @return AssetNum <p>Number of database assets under the account</p>
     */
    public Long getAssetNum() {
        return this.AssetNum;
    }

    /**
     * Set <p>Number of database assets under the account</p>
     * @param AssetNum <p>Number of database assets under the account</p>
     */
    public void setAssetNum(Long AssetNum) {
        this.AssetNum = AssetNum;
    }

    /**
     * Get <p>Number of security analysis database assets enabled under the account</p> 
     * @return UsedAssetNum <p>Number of security analysis database assets enabled under the account</p>
     */
    public Long getUsedAssetNum() {
        return this.UsedAssetNum;
    }

    /**
     * Set <p>Number of security analysis database assets enabled under the account</p>
     * @param UsedAssetNum <p>Number of security analysis database assets enabled under the account</p>
     */
    public void setUsedAssetNum(Long UsedAssetNum) {
        this.UsedAssetNum = UsedAssetNum;
    }

    /**
     * Get <p>Whether it is shared. 1: shared. 2: not shared.</p> 
     * @return IsShared <p>Whether it is shared. 1: shared. 2: not shared.</p>
     */
    public Long getIsShared() {
        return this.IsShared;
    }

    /**
     * Set <p>Whether it is shared. 1: shared. 2: not shared.</p>
     * @param IsShared <p>Whether it is shared. 1: shared. 2: not shared.</p>
     */
    public void setIsShared(Long IsShared) {
        this.IsShared = IsShared;
    }

    /**
     * Get <p>Whether to purchase separately. 1: purchased separately; 2: not purchased separately</p> 
     * @return IsSelfBuy <p>Whether to purchase separately. 1: purchased separately; 2: not purchased separately</p>
     */
    public Long getIsSelfBuy() {
        return this.IsSelfBuy;
    }

    /**
     * Set <p>Whether to purchase separately. 1: purchased separately; 2: not purchased separately</p>
     * @param IsSelfBuy <p>Whether to purchase separately. 1: purchased separately; 2: not purchased separately</p>
     */
    public void setIsSelfBuy(Long IsSelfBuy) {
        this.IsSelfBuy = IsSelfBuy;
    }

    /**
     * Get <p>Quota source account</p> 
     * @return ShareFromAppID <p>Quota source account</p>
     */
    public Long getShareFromAppID() {
        return this.ShareFromAppID;
    }

    /**
     * Set <p>Quota source account</p>
     * @param ShareFromAppID <p>Quota source account</p>
     */
    public void setShareFromAppID(Long ShareFromAppID) {
        this.ShareFromAppID = ShareFromAppID;
    }

    /**
     * Get <p>Cloud type (0: Tencent Cloud 1: Amazon Web Services 2: Microsoft Azure 3: Google Cloud 4: Alibaba Cloud 5: Huawei Cloud)</p> 
     * @return CloudType <p>Cloud type (0: Tencent Cloud 1: Amazon Web Services 2: Microsoft Azure 3: Google Cloud 4: Alibaba Cloud 5: Huawei Cloud)</p>
     */
    public Long getCloudType() {
        return this.CloudType;
    }

    /**
     * Set <p>Cloud type (0: Tencent Cloud 1: Amazon Web Services 2: Microsoft Azure 3: Google Cloud 4: Alibaba Cloud 5: Huawei Cloud)</p>
     * @param CloudType <p>Cloud type (0: Tencent Cloud 1: Amazon Web Services 2: Microsoft Azure 3: Google Cloud 4: Alibaba Cloud 5: Huawei Cloud)</p>
     */
    public void setCloudType(Long CloudType) {
        this.CloudType = CloudType;
    }

    /**
     * Get <p>Whether the account is isolated</p> 
     * @return IsIsolating <p>Whether the account is isolated</p>
     */
    public Boolean getIsIsolating() {
        return this.IsIsolating;
    }

    /**
     * Set <p>Whether the account is isolated</p>
     * @param IsIsolating <p>Whether the account is isolated</p>
     */
    public void setIsIsolating(Boolean IsIsolating) {
        this.IsIsolating = IsIsolating;
    }

    /**
     * Get <p>Whether data clearing is underway</p> 
     * @return IsDataCleaning <p>Whether data clearing is underway</p>
     */
    public Boolean getIsDataCleaning() {
        return this.IsDataCleaning;
    }

    /**
     * Set <p>Whether data clearing is underway</p>
     * @param IsDataCleaning <p>Whether data clearing is underway</p>
     */
    public void setIsDataCleaning(Boolean IsDataCleaning) {
        this.IsDataCleaning = IsDataCleaning;
    }

    /**
     * Get <p>Group account role (member-ordinary member/admin-admin/delegatedAdmin-delegated admin). It is empty for non-group accounts.</p> 
     * @return Role <p>Group account role (member-ordinary member/admin-admin/delegatedAdmin-delegated admin). It is empty for non-group accounts.</p>
     */
    public String getRole() {
        return this.Role;
    }

    /**
     * Set <p>Group account role (member-ordinary member/admin-admin/delegatedAdmin-delegated admin). It is empty for non-group accounts.</p>
     * @param Role <p>Group account role (member-ordinary member/admin-admin/delegatedAdmin-delegated admin). It is empty for non-group accounts.</p>
     */
    public void setRole(String Role) {
        this.Role = Role;
    }

    /**
     * Get <p>Department name, empty for unassigned departments or non-group accounts</p> 
     * @return NodeName <p>Department name, empty for unassigned departments or non-group accounts</p>
     */
    public String getNodeName() {
        return this.NodeName;
    }

    /**
     * Set <p>Department name, empty for unassigned departments or non-group accounts</p>
     * @param NodeName <p>Department name, empty for unassigned departments or non-group accounts</p>
     */
    public void setNodeName(String NodeName) {
        this.NodeName = NodeName;
    }

    public UserDspmInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UserDspmInfo(UserDspmInfo source) {
        if (source.AppID != null) {
            this.AppID = new Long(source.AppID);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.NickName != null) {
            this.NickName = new String(source.NickName);
        }
        if (source.AssetNum != null) {
            this.AssetNum = new Long(source.AssetNum);
        }
        if (source.UsedAssetNum != null) {
            this.UsedAssetNum = new Long(source.UsedAssetNum);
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
        if (source.CloudType != null) {
            this.CloudType = new Long(source.CloudType);
        }
        if (source.IsIsolating != null) {
            this.IsIsolating = new Boolean(source.IsIsolating);
        }
        if (source.IsDataCleaning != null) {
            this.IsDataCleaning = new Boolean(source.IsDataCleaning);
        }
        if (source.Role != null) {
            this.Role = new String(source.Role);
        }
        if (source.NodeName != null) {
            this.NodeName = new String(source.NodeName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppID", this.AppID);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "NickName", this.NickName);
        this.setParamSimple(map, prefix + "AssetNum", this.AssetNum);
        this.setParamSimple(map, prefix + "UsedAssetNum", this.UsedAssetNum);
        this.setParamSimple(map, prefix + "IsShared", this.IsShared);
        this.setParamSimple(map, prefix + "IsSelfBuy", this.IsSelfBuy);
        this.setParamSimple(map, prefix + "ShareFromAppID", this.ShareFromAppID);
        this.setParamSimple(map, prefix + "CloudType", this.CloudType);
        this.setParamSimple(map, prefix + "IsIsolating", this.IsIsolating);
        this.setParamSimple(map, prefix + "IsDataCleaning", this.IsDataCleaning);
        this.setParamSimple(map, prefix + "Role", this.Role);
        this.setParamSimple(map, prefix + "NodeName", this.NodeName);

    }
}

