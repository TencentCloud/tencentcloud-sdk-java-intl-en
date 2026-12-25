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

public class DescribeLogAnalysisKafkaTopicsRequest extends AbstractModel {

    /**
    * <p>ID of the region where the CKafka instance resides, for example, ap-guangzhou.</p>
    */
    @SerializedName("RegionId")
    @Expose
    private String RegionId;

    /**
    * <p>ID of the CKafka instance for the Topic to query, for example, CKafka-7ghz3q2m.</p>
    */
    @SerializedName("Instance")
    @Expose
    private String Instance;

    /**
    * <p>UIN of the account to which the CKafka resource belongs. When called by the current account, it must match the UIN of the login account.</p>
    */
    @SerializedName("CkafkaUin")
    @Expose
    private String CkafkaUin;

    /**
    * <p>Group account member id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
     * Get <p>ID of the region where the CKafka instance resides, for example, ap-guangzhou.</p> 
     * @return RegionId <p>ID of the region where the CKafka instance resides, for example, ap-guangzhou.</p>
     */
    public String getRegionId() {
        return this.RegionId;
    }

    /**
     * Set <p>ID of the region where the CKafka instance resides, for example, ap-guangzhou.</p>
     * @param RegionId <p>ID of the region where the CKafka instance resides, for example, ap-guangzhou.</p>
     */
    public void setRegionId(String RegionId) {
        this.RegionId = RegionId;
    }

    /**
     * Get <p>ID of the CKafka instance for the Topic to query, for example, CKafka-7ghz3q2m.</p> 
     * @return Instance <p>ID of the CKafka instance for the Topic to query, for example, CKafka-7ghz3q2m.</p>
     */
    public String getInstance() {
        return this.Instance;
    }

    /**
     * Set <p>ID of the CKafka instance for the Topic to query, for example, CKafka-7ghz3q2m.</p>
     * @param Instance <p>ID of the CKafka instance for the Topic to query, for example, CKafka-7ghz3q2m.</p>
     */
    public void setInstance(String Instance) {
        this.Instance = Instance;
    }

    /**
     * Get <p>UIN of the account to which the CKafka resource belongs. When called by the current account, it must match the UIN of the login account.</p> 
     * @return CkafkaUin <p>UIN of the account to which the CKafka resource belongs. When called by the current account, it must match the UIN of the login account.</p>
     */
    public String getCkafkaUin() {
        return this.CkafkaUin;
    }

    /**
     * Set <p>UIN of the account to which the CKafka resource belongs. When called by the current account, it must match the UIN of the login account.</p>
     * @param CkafkaUin <p>UIN of the account to which the CKafka resource belongs. When called by the current account, it must match the UIN of the login account.</p>
     */
    public void setCkafkaUin(String CkafkaUin) {
        this.CkafkaUin = CkafkaUin;
    }

    /**
     * Get <p>Group account member id</p> 
     * @return MemberId <p>Group account member id</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Group account member id</p>
     * @param MemberId <p>Group account member id</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    public DescribeLogAnalysisKafkaTopicsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeLogAnalysisKafkaTopicsRequest(DescribeLogAnalysisKafkaTopicsRequest source) {
        if (source.RegionId != null) {
            this.RegionId = new String(source.RegionId);
        }
        if (source.Instance != null) {
            this.Instance = new String(source.Instance);
        }
        if (source.CkafkaUin != null) {
            this.CkafkaUin = new String(source.CkafkaUin);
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
        this.setParamSimple(map, prefix + "RegionId", this.RegionId);
        this.setParamSimple(map, prefix + "Instance", this.Instance);
        this.setParamSimple(map, prefix + "CkafkaUin", this.CkafkaUin);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);

    }
}

