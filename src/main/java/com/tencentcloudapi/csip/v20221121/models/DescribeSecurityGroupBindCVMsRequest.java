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

public class DescribeSecurityGroupBindCVMsRequest extends AbstractModel {

    /**
    * <p>Security group ID<br>Parameter format: In the format of sg-xxxxxxxx<br>Input limit: Cannot be empty and cannot exceed 64 characters<br>Value reference: Obtained from the security group asset list in Asset Center</p>
    */
    @SerializedName("SecurityGroupID")
    @Expose
    private String SecurityGroupID;

    /**
    * <p>Member id of the group account</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
     * Get <p>Security group ID<br>Parameter format: In the format of sg-xxxxxxxx<br>Input limit: Cannot be empty and cannot exceed 64 characters<br>Value reference: Obtained from the security group asset list in Asset Center</p> 
     * @return SecurityGroupID <p>Security group ID<br>Parameter format: In the format of sg-xxxxxxxx<br>Input limit: Cannot be empty and cannot exceed 64 characters<br>Value reference: Obtained from the security group asset list in Asset Center</p>
     */
    public String getSecurityGroupID() {
        return this.SecurityGroupID;
    }

    /**
     * Set <p>Security group ID<br>Parameter format: In the format of sg-xxxxxxxx<br>Input limit: Cannot be empty and cannot exceed 64 characters<br>Value reference: Obtained from the security group asset list in Asset Center</p>
     * @param SecurityGroupID <p>Security group ID<br>Parameter format: In the format of sg-xxxxxxxx<br>Input limit: Cannot be empty and cannot exceed 64 characters<br>Value reference: Obtained from the security group asset list in Asset Center</p>
     */
    public void setSecurityGroupID(String SecurityGroupID) {
        this.SecurityGroupID = SecurityGroupID;
    }

    /**
     * Get <p>Member id of the group account</p> 
     * @return MemberId <p>Member id of the group account</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Member id of the group account</p>
     * @param MemberId <p>Member id of the group account</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    public DescribeSecurityGroupBindCVMsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeSecurityGroupBindCVMsRequest(DescribeSecurityGroupBindCVMsRequest source) {
        if (source.SecurityGroupID != null) {
            this.SecurityGroupID = new String(source.SecurityGroupID);
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SecurityGroupID", this.SecurityGroupID);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);

    }
}

