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

public class VulFixItem extends AbstractModel {

    /**
    * List of host instance IDs to fix.
Input parameter limit: Up to 3,000 instance IDs per item.
    */
    @SerializedName("InstanceIds")
    @Expose
    private String [] InstanceIds;

    /**
    * Vulnerability ID. Either this parameter or KBId must be specified.
    */
    @SerializedName("VulId")
    @Expose
    private Long VulId;

    /**
    * KB patch ID. Either this parameter or VulId must be specified.
    */
    @SerializedName("KBId")
    @Expose
    private Long KBId;

    /**
     * Get List of host instance IDs to fix.
Input parameter limit: Up to 3,000 instance IDs per item. 
     * @return InstanceIds List of host instance IDs to fix.
Input parameter limit: Up to 3,000 instance IDs per item.
     */
    public String [] getInstanceIds() {
        return this.InstanceIds;
    }

    /**
     * Set List of host instance IDs to fix.
Input parameter limit: Up to 3,000 instance IDs per item.
     * @param InstanceIds List of host instance IDs to fix.
Input parameter limit: Up to 3,000 instance IDs per item.
     */
    public void setInstanceIds(String [] InstanceIds) {
        this.InstanceIds = InstanceIds;
    }

    /**
     * Get Vulnerability ID. Either this parameter or KBId must be specified. 
     * @return VulId Vulnerability ID. Either this parameter or KBId must be specified.
     */
    public Long getVulId() {
        return this.VulId;
    }

    /**
     * Set Vulnerability ID. Either this parameter or KBId must be specified.
     * @param VulId Vulnerability ID. Either this parameter or KBId must be specified.
     */
    public void setVulId(Long VulId) {
        this.VulId = VulId;
    }

    /**
     * Get KB patch ID. Either this parameter or VulId must be specified. 
     * @return KBId KB patch ID. Either this parameter or VulId must be specified.
     */
    public Long getKBId() {
        return this.KBId;
    }

    /**
     * Set KB patch ID. Either this parameter or VulId must be specified.
     * @param KBId KB patch ID. Either this parameter or VulId must be specified.
     */
    public void setKBId(Long KBId) {
        this.KBId = KBId;
    }

    public VulFixItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VulFixItem(VulFixItem source) {
        if (source.InstanceIds != null) {
            this.InstanceIds = new String[source.InstanceIds.length];
            for (int i = 0; i < source.InstanceIds.length; i++) {
                this.InstanceIds[i] = new String(source.InstanceIds[i]);
            }
        }
        if (source.VulId != null) {
            this.VulId = new Long(source.VulId);
        }
        if (source.KBId != null) {
            this.KBId = new Long(source.KBId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "InstanceIds.", this.InstanceIds);
        this.setParamSimple(map, prefix + "VulId", this.VulId);
        this.setParamSimple(map, prefix + "KBId", this.KBId);

    }
}

