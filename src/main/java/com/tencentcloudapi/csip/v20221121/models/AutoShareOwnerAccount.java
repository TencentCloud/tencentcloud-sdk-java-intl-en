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

public class AutoShareOwnerAccount extends AbstractModel {

    /**
    * Account AppID.
    */
    @SerializedName("AppID")
    @Expose
    private Long AppID;

    /**
    * Account UIN.
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * Account nickname. For multi-cloud accounts, the identifier name set by the account is returned first.
    */
    @SerializedName("NickName")
    @Expose
    private String NickName;

    /**
    * Cloud type of the account
Valid values:
0: Tencent Cloud
1: AWS
2: Microsoft Azure
3: Google Cloud
4: Alibaba Cloud
5: Huawei Cloud
    */
    @SerializedName("CloudType")
    @Expose
    private Long CloudType;

    /**
    * Indicates whether the account can manage all group members. true: Can manage all members; false: A delegated administrator that can manage only some members and cannot be saved as an order account.
    */
    @SerializedName("ManageAllMembers")
    @Expose
    private Boolean ManageAllMembers;

    /**
     * Get Account AppID. 
     * @return AppID Account AppID.
     */
    public Long getAppID() {
        return this.AppID;
    }

    /**
     * Set Account AppID.
     * @param AppID Account AppID.
     */
    public void setAppID(Long AppID) {
        this.AppID = AppID;
    }

    /**
     * Get Account UIN. 
     * @return Uin Account UIN.
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set Account UIN.
     * @param Uin Account UIN.
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get Account nickname. For multi-cloud accounts, the identifier name set by the account is returned first. 
     * @return NickName Account nickname. For multi-cloud accounts, the identifier name set by the account is returned first.
     */
    public String getNickName() {
        return this.NickName;
    }

    /**
     * Set Account nickname. For multi-cloud accounts, the identifier name set by the account is returned first.
     * @param NickName Account nickname. For multi-cloud accounts, the identifier name set by the account is returned first.
     */
    public void setNickName(String NickName) {
        this.NickName = NickName;
    }

    /**
     * Get Cloud type of the account
Valid values:
0: Tencent Cloud
1: AWS
2: Microsoft Azure
3: Google Cloud
4: Alibaba Cloud
5: Huawei Cloud 
     * @return CloudType Cloud type of the account
Valid values:
0: Tencent Cloud
1: AWS
2: Microsoft Azure
3: Google Cloud
4: Alibaba Cloud
5: Huawei Cloud
     */
    public Long getCloudType() {
        return this.CloudType;
    }

    /**
     * Set Cloud type of the account
Valid values:
0: Tencent Cloud
1: AWS
2: Microsoft Azure
3: Google Cloud
4: Alibaba Cloud
5: Huawei Cloud
     * @param CloudType Cloud type of the account
Valid values:
0: Tencent Cloud
1: AWS
2: Microsoft Azure
3: Google Cloud
4: Alibaba Cloud
5: Huawei Cloud
     */
    public void setCloudType(Long CloudType) {
        this.CloudType = CloudType;
    }

    /**
     * Get Indicates whether the account can manage all group members. true: Can manage all members; false: A delegated administrator that can manage only some members and cannot be saved as an order account. 
     * @return ManageAllMembers Indicates whether the account can manage all group members. true: Can manage all members; false: A delegated administrator that can manage only some members and cannot be saved as an order account.
     */
    public Boolean getManageAllMembers() {
        return this.ManageAllMembers;
    }

    /**
     * Set Indicates whether the account can manage all group members. true: Can manage all members; false: A delegated administrator that can manage only some members and cannot be saved as an order account.
     * @param ManageAllMembers Indicates whether the account can manage all group members. true: Can manage all members; false: A delegated administrator that can manage only some members and cannot be saved as an order account.
     */
    public void setManageAllMembers(Boolean ManageAllMembers) {
        this.ManageAllMembers = ManageAllMembers;
    }

    public AutoShareOwnerAccount() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AutoShareOwnerAccount(AutoShareOwnerAccount source) {
        if (source.AppID != null) {
            this.AppID = new Long(source.AppID);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.NickName != null) {
            this.NickName = new String(source.NickName);
        }
        if (source.CloudType != null) {
            this.CloudType = new Long(source.CloudType);
        }
        if (source.ManageAllMembers != null) {
            this.ManageAllMembers = new Boolean(source.ManageAllMembers);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppID", this.AppID);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "NickName", this.NickName);
        this.setParamSimple(map, prefix + "CloudType", this.CloudType);
        this.setParamSimple(map, prefix + "ManageAllMembers", this.ManageAllMembers);

    }
}

