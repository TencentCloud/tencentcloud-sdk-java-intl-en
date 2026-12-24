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

public class OrganizationUserLogAccess extends AbstractModel {

    /**
    * <p>Account AppID.</p>
    */
    @SerializedName("AppId")
    @Expose
    private Long AppId;

    /**
    * <p>Account Uin information.</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>Nickname.</p>
    */
    @SerializedName("NickName")
    @Expose
    private String NickName;

    /**
    * <p>Department.</p>
    */
    @SerializedName("NodeName")
    @Expose
    private String NodeName;

    /**
    * <p>Join method.</p>
    */
    @SerializedName("JoinType")
    @Expose
    private String JoinType;

    /**
    * <p>List of enabled products.</p>
    */
    @SerializedName("ProductList")
    @Expose
    private String [] ProductList;

    /**
    * <p>Cloud account type.</p>
    */
    @SerializedName("CloudType")
    @Expose
    private Long CloudType;

    /**
    * <p>Member ID.</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String MemberId;

    /**
    * <p>Whether it is shared: 1 indicates shared, and 2 indicates not shared.</p>
    */
    @SerializedName("IsShared")
    @Expose
    private Long IsShared;

    /**
    * <p>Whether it is self-purchased: 1 indicates self-purchased, and 2 indicates not self-purchased.</p>
    */
    @SerializedName("IsSelfBuy")
    @Expose
    private Long IsSelfBuy;

    /**
    * <p>Version of the currently written log format. If no version is recorded, it is V1.</p>Valid values: V1: old version; V2: new version.
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * <p>Upgrade phase. If this parameter is empty, no upgrade is in progress, and the version during upgrade remains the current write version.</p>Valid values: Empty: Not upgrading; PREPARING: Creating resources of the new version; HANDOVER: Switching.
    */
    @SerializedName("MigrationPhase")
    @Expose
    private String MigrationPhase;

    /**
     * Get <p>Account AppID.</p> 
     * @return AppId <p>Account AppID.</p>
     */
    public Long getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>Account AppID.</p>
     * @param AppId <p>Account AppID.</p>
     */
    public void setAppId(Long AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>Account Uin information.</p> 
     * @return Uin <p>Account Uin information.</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>Account Uin information.</p>
     * @param Uin <p>Account Uin information.</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>Nickname.</p> 
     * @return NickName <p>Nickname.</p>
     */
    public String getNickName() {
        return this.NickName;
    }

    /**
     * Set <p>Nickname.</p>
     * @param NickName <p>Nickname.</p>
     */
    public void setNickName(String NickName) {
        this.NickName = NickName;
    }

    /**
     * Get <p>Department.</p> 
     * @return NodeName <p>Department.</p>
     */
    public String getNodeName() {
        return this.NodeName;
    }

    /**
     * Set <p>Department.</p>
     * @param NodeName <p>Department.</p>
     */
    public void setNodeName(String NodeName) {
        this.NodeName = NodeName;
    }

    /**
     * Get <p>Join method.</p> 
     * @return JoinType <p>Join method.</p>
     */
    public String getJoinType() {
        return this.JoinType;
    }

    /**
     * Set <p>Join method.</p>
     * @param JoinType <p>Join method.</p>
     */
    public void setJoinType(String JoinType) {
        this.JoinType = JoinType;
    }

    /**
     * Get <p>List of enabled products.</p> 
     * @return ProductList <p>List of enabled products.</p>
     */
    public String [] getProductList() {
        return this.ProductList;
    }

    /**
     * Set <p>List of enabled products.</p>
     * @param ProductList <p>List of enabled products.</p>
     */
    public void setProductList(String [] ProductList) {
        this.ProductList = ProductList;
    }

    /**
     * Get <p>Cloud account type.</p> 
     * @return CloudType <p>Cloud account type.</p>
     */
    public Long getCloudType() {
        return this.CloudType;
    }

    /**
     * Set <p>Cloud account type.</p>
     * @param CloudType <p>Cloud account type.</p>
     */
    public void setCloudType(Long CloudType) {
        this.CloudType = CloudType;
    }

    /**
     * Get <p>Member ID.</p> 
     * @return MemberId <p>Member ID.</p>
     */
    public String getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Member ID.</p>
     * @param MemberId <p>Member ID.</p>
     */
    public void setMemberId(String MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>Whether it is shared: 1 indicates shared, and 2 indicates not shared.</p> 
     * @return IsShared <p>Whether it is shared: 1 indicates shared, and 2 indicates not shared.</p>
     */
    public Long getIsShared() {
        return this.IsShared;
    }

    /**
     * Set <p>Whether it is shared: 1 indicates shared, and 2 indicates not shared.</p>
     * @param IsShared <p>Whether it is shared: 1 indicates shared, and 2 indicates not shared.</p>
     */
    public void setIsShared(Long IsShared) {
        this.IsShared = IsShared;
    }

    /**
     * Get <p>Whether it is self-purchased: 1 indicates self-purchased, and 2 indicates not self-purchased.</p> 
     * @return IsSelfBuy <p>Whether it is self-purchased: 1 indicates self-purchased, and 2 indicates not self-purchased.</p>
     */
    public Long getIsSelfBuy() {
        return this.IsSelfBuy;
    }

    /**
     * Set <p>Whether it is self-purchased: 1 indicates self-purchased, and 2 indicates not self-purchased.</p>
     * @param IsSelfBuy <p>Whether it is self-purchased: 1 indicates self-purchased, and 2 indicates not self-purchased.</p>
     */
    public void setIsSelfBuy(Long IsSelfBuy) {
        this.IsSelfBuy = IsSelfBuy;
    }

    /**
     * Get <p>Version of the currently written log format. If no version is recorded, it is V1.</p>Valid values: V1: old version; V2: new version. 
     * @return Version <p>Version of the currently written log format. If no version is recorded, it is V1.</p>Valid values: V1: old version; V2: new version.
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set <p>Version of the currently written log format. If no version is recorded, it is V1.</p>Valid values: V1: old version; V2: new version.
     * @param Version <p>Version of the currently written log format. If no version is recorded, it is V1.</p>Valid values: V1: old version; V2: new version.
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get <p>Upgrade phase. If this parameter is empty, no upgrade is in progress, and the version during upgrade remains the current write version.</p>Valid values: Empty: Not upgrading; PREPARING: Creating resources of the new version; HANDOVER: Switching. 
     * @return MigrationPhase <p>Upgrade phase. If this parameter is empty, no upgrade is in progress, and the version during upgrade remains the current write version.</p>Valid values: Empty: Not upgrading; PREPARING: Creating resources of the new version; HANDOVER: Switching.
     */
    public String getMigrationPhase() {
        return this.MigrationPhase;
    }

    /**
     * Set <p>Upgrade phase. If this parameter is empty, no upgrade is in progress, and the version during upgrade remains the current write version.</p>Valid values: Empty: Not upgrading; PREPARING: Creating resources of the new version; HANDOVER: Switching.
     * @param MigrationPhase <p>Upgrade phase. If this parameter is empty, no upgrade is in progress, and the version during upgrade remains the current write version.</p>Valid values: Empty: Not upgrading; PREPARING: Creating resources of the new version; HANDOVER: Switching.
     */
    public void setMigrationPhase(String MigrationPhase) {
        this.MigrationPhase = MigrationPhase;
    }

    public OrganizationUserLogAccess() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public OrganizationUserLogAccess(OrganizationUserLogAccess source) {
        if (source.AppId != null) {
            this.AppId = new Long(source.AppId);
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
        if (source.JoinType != null) {
            this.JoinType = new String(source.JoinType);
        }
        if (source.ProductList != null) {
            this.ProductList = new String[source.ProductList.length];
            for (int i = 0; i < source.ProductList.length; i++) {
                this.ProductList[i] = new String(source.ProductList[i]);
            }
        }
        if (source.CloudType != null) {
            this.CloudType = new Long(source.CloudType);
        }
        if (source.MemberId != null) {
            this.MemberId = new String(source.MemberId);
        }
        if (source.IsShared != null) {
            this.IsShared = new Long(source.IsShared);
        }
        if (source.IsSelfBuy != null) {
            this.IsSelfBuy = new Long(source.IsSelfBuy);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.MigrationPhase != null) {
            this.MigrationPhase = new String(source.MigrationPhase);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "NickName", this.NickName);
        this.setParamSimple(map, prefix + "NodeName", this.NodeName);
        this.setParamSimple(map, prefix + "JoinType", this.JoinType);
        this.setParamArraySimple(map, prefix + "ProductList.", this.ProductList);
        this.setParamSimple(map, prefix + "CloudType", this.CloudType);
        this.setParamSimple(map, prefix + "MemberId", this.MemberId);
        this.setParamSimple(map, prefix + "IsShared", this.IsShared);
        this.setParamSimple(map, prefix + "IsSelfBuy", this.IsSelfBuy);
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "MigrationPhase", this.MigrationPhase);

    }
}

