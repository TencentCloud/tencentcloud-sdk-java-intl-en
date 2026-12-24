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

public class ModifySandboxAutoHookSwitchRequest extends AbstractModel {

    /**
    * <p>Whether to deliver the configuration for enabling the hook.<br>true: Enable<br>false: Disable</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>Member id of the organization account</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>List of target host instance IDs. If this parameter is left empty, all AI Agent hosts under the current account are selected.<br>Input limit: Up to 1,000 elements, and no element can be an empty string.</p>
    */
    @SerializedName("InstanceIDs")
    @Expose
    private String [] InstanceIDs;

    /**
     * Get <p>Whether to deliver the configuration for enabling the hook.<br>true: Enable<br>false: Disable</p> 
     * @return Enable <p>Whether to deliver the configuration for enabling the hook.<br>true: Enable<br>false: Disable</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>Whether to deliver the configuration for enabling the hook.<br>true: Enable<br>false: Disable</p>
     * @param Enable <p>Whether to deliver the configuration for enabling the hook.<br>true: Enable<br>false: Disable</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>Member id of the organization account</p> 
     * @return MemberId <p>Member id of the organization account</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Member id of the organization account</p>
     * @param MemberId <p>Member id of the organization account</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>List of target host instance IDs. If this parameter is left empty, all AI Agent hosts under the current account are selected.<br>Input limit: Up to 1,000 elements, and no element can be an empty string.</p> 
     * @return InstanceIDs <p>List of target host instance IDs. If this parameter is left empty, all AI Agent hosts under the current account are selected.<br>Input limit: Up to 1,000 elements, and no element can be an empty string.</p>
     */
    public String [] getInstanceIDs() {
        return this.InstanceIDs;
    }

    /**
     * Set <p>List of target host instance IDs. If this parameter is left empty, all AI Agent hosts under the current account are selected.<br>Input limit: Up to 1,000 elements, and no element can be an empty string.</p>
     * @param InstanceIDs <p>List of target host instance IDs. If this parameter is left empty, all AI Agent hosts under the current account are selected.<br>Input limit: Up to 1,000 elements, and no element can be an empty string.</p>
     */
    public void setInstanceIDs(String [] InstanceIDs) {
        this.InstanceIDs = InstanceIDs;
    }

    public ModifySandboxAutoHookSwitchRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifySandboxAutoHookSwitchRequest(ModifySandboxAutoHookSwitchRequest source) {
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.InstanceIDs != null) {
            this.InstanceIDs = new String[source.InstanceIDs.length];
            for (int i = 0; i < source.InstanceIDs.length; i++) {
                this.InstanceIDs[i] = new String(source.InstanceIDs[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamArraySimple(map, prefix + "InstanceIDs.", this.InstanceIDs);

    }
}

