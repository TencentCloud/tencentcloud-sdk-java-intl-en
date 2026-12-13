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

public class DescribeDataKeysRequest extends AbstractModel {

    /**
    * <p>List of DataKey IDs to query. A maximum of 100 DataKeyIds are supported for a batch query. You can obtain the IDs by calling the data key list API or viewing them in the console.</p>
    */
    @SerializedName("DataKeyIds")
    @Expose
    private String [] DataKeyIds;

    /**
    * <p>Member account information of the trusted service. This parameter is valid only when the current account is an administrator or delegated administrator.</p>
    */
    @SerializedName("MemberAccount")
    @Expose
    private MemberAccount MemberAccount;

    /**
     * Get <p>List of DataKey IDs to query. A maximum of 100 DataKeyIds are supported for a batch query. You can obtain the IDs by calling the data key list API or viewing them in the console.</p> 
     * @return DataKeyIds <p>List of DataKey IDs to query. A maximum of 100 DataKeyIds are supported for a batch query. You can obtain the IDs by calling the data key list API or viewing them in the console.</p>
     */
    public String [] getDataKeyIds() {
        return this.DataKeyIds;
    }

    /**
     * Set <p>List of DataKey IDs to query. A maximum of 100 DataKeyIds are supported for a batch query. You can obtain the IDs by calling the data key list API or viewing them in the console.</p>
     * @param DataKeyIds <p>List of DataKey IDs to query. A maximum of 100 DataKeyIds are supported for a batch query. You can obtain the IDs by calling the data key list API or viewing them in the console.</p>
     */
    public void setDataKeyIds(String [] DataKeyIds) {
        this.DataKeyIds = DataKeyIds;
    }

    /**
     * Get <p>Member account information of the trusted service. This parameter is valid only when the current account is an administrator or delegated administrator.</p> 
     * @return MemberAccount <p>Member account information of the trusted service. This parameter is valid only when the current account is an administrator or delegated administrator.</p>
     */
    public MemberAccount getMemberAccount() {
        return this.MemberAccount;
    }

    /**
     * Set <p>Member account information of the trusted service. This parameter is valid only when the current account is an administrator or delegated administrator.</p>
     * @param MemberAccount <p>Member account information of the trusted service. This parameter is valid only when the current account is an administrator or delegated administrator.</p>
     */
    public void setMemberAccount(MemberAccount MemberAccount) {
        this.MemberAccount = MemberAccount;
    }

    public DescribeDataKeysRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeDataKeysRequest(DescribeDataKeysRequest source) {
        if (source.DataKeyIds != null) {
            this.DataKeyIds = new String[source.DataKeyIds.length];
            for (int i = 0; i < source.DataKeyIds.length; i++) {
                this.DataKeyIds[i] = new String(source.DataKeyIds[i]);
            }
        }
        if (source.MemberAccount != null) {
            this.MemberAccount = new MemberAccount(source.MemberAccount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "DataKeyIds.", this.DataKeyIds);
        this.setParamObj(map, prefix + "MemberAccount.", this.MemberAccount);

    }
}

