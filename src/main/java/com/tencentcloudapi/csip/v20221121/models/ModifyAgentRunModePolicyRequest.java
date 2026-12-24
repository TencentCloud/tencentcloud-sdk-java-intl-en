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

public class ModifyAgentRunModePolicyRequest extends AbstractModel {

    /**
    * <p>Member id of the organization account</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>Custom runtime parameters. If omitted, no update is performed.</p>
    */
    @SerializedName("CustomPolicy")
    @Expose
    private CsipRunModeCustomPolicyInput CustomPolicy;

    /**
    * <p>ID of the instance to add to security-first machines</p>
    */
    @SerializedName("AddAdvanceModeInstanceIDs")
    @Expose
    private String [] AddAdvanceModeInstanceIDs;

    /**
    * <p>ID of the instance to remove from security-first machines</p>
    */
    @SerializedName("DelAdvanceModeInstanceIDs")
    @Expose
    private String [] DelAdvanceModeInstanceIDs;

    /**
    * <p>ID of the instance to add to custom machines</p>
    */
    @SerializedName("AddCustomModeInstanceIDs")
    @Expose
    private String [] AddCustomModeInstanceIDs;

    /**
    * <p>ID of the instance to remove from custom machines</p>
    */
    @SerializedName("DelCustomModeInstanceIDs")
    @Expose
    private String [] DelCustomModeInstanceIDs;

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
     * Get <p>Custom runtime parameters. If omitted, no update is performed.</p> 
     * @return CustomPolicy <p>Custom runtime parameters. If omitted, no update is performed.</p>
     */
    public CsipRunModeCustomPolicyInput getCustomPolicy() {
        return this.CustomPolicy;
    }

    /**
     * Set <p>Custom runtime parameters. If omitted, no update is performed.</p>
     * @param CustomPolicy <p>Custom runtime parameters. If omitted, no update is performed.</p>
     */
    public void setCustomPolicy(CsipRunModeCustomPolicyInput CustomPolicy) {
        this.CustomPolicy = CustomPolicy;
    }

    /**
     * Get <p>ID of the instance to add to security-first machines</p> 
     * @return AddAdvanceModeInstanceIDs <p>ID of the instance to add to security-first machines</p>
     */
    public String [] getAddAdvanceModeInstanceIDs() {
        return this.AddAdvanceModeInstanceIDs;
    }

    /**
     * Set <p>ID of the instance to add to security-first machines</p>
     * @param AddAdvanceModeInstanceIDs <p>ID of the instance to add to security-first machines</p>
     */
    public void setAddAdvanceModeInstanceIDs(String [] AddAdvanceModeInstanceIDs) {
        this.AddAdvanceModeInstanceIDs = AddAdvanceModeInstanceIDs;
    }

    /**
     * Get <p>ID of the instance to remove from security-first machines</p> 
     * @return DelAdvanceModeInstanceIDs <p>ID of the instance to remove from security-first machines</p>
     */
    public String [] getDelAdvanceModeInstanceIDs() {
        return this.DelAdvanceModeInstanceIDs;
    }

    /**
     * Set <p>ID of the instance to remove from security-first machines</p>
     * @param DelAdvanceModeInstanceIDs <p>ID of the instance to remove from security-first machines</p>
     */
    public void setDelAdvanceModeInstanceIDs(String [] DelAdvanceModeInstanceIDs) {
        this.DelAdvanceModeInstanceIDs = DelAdvanceModeInstanceIDs;
    }

    /**
     * Get <p>ID of the instance to add to custom machines</p> 
     * @return AddCustomModeInstanceIDs <p>ID of the instance to add to custom machines</p>
     */
    public String [] getAddCustomModeInstanceIDs() {
        return this.AddCustomModeInstanceIDs;
    }

    /**
     * Set <p>ID of the instance to add to custom machines</p>
     * @param AddCustomModeInstanceIDs <p>ID of the instance to add to custom machines</p>
     */
    public void setAddCustomModeInstanceIDs(String [] AddCustomModeInstanceIDs) {
        this.AddCustomModeInstanceIDs = AddCustomModeInstanceIDs;
    }

    /**
     * Get <p>ID of the instance to remove from custom machines</p> 
     * @return DelCustomModeInstanceIDs <p>ID of the instance to remove from custom machines</p>
     */
    public String [] getDelCustomModeInstanceIDs() {
        return this.DelCustomModeInstanceIDs;
    }

    /**
     * Set <p>ID of the instance to remove from custom machines</p>
     * @param DelCustomModeInstanceIDs <p>ID of the instance to remove from custom machines</p>
     */
    public void setDelCustomModeInstanceIDs(String [] DelCustomModeInstanceIDs) {
        this.DelCustomModeInstanceIDs = DelCustomModeInstanceIDs;
    }

    public ModifyAgentRunModePolicyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAgentRunModePolicyRequest(ModifyAgentRunModePolicyRequest source) {
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.CustomPolicy != null) {
            this.CustomPolicy = new CsipRunModeCustomPolicyInput(source.CustomPolicy);
        }
        if (source.AddAdvanceModeInstanceIDs != null) {
            this.AddAdvanceModeInstanceIDs = new String[source.AddAdvanceModeInstanceIDs.length];
            for (int i = 0; i < source.AddAdvanceModeInstanceIDs.length; i++) {
                this.AddAdvanceModeInstanceIDs[i] = new String(source.AddAdvanceModeInstanceIDs[i]);
            }
        }
        if (source.DelAdvanceModeInstanceIDs != null) {
            this.DelAdvanceModeInstanceIDs = new String[source.DelAdvanceModeInstanceIDs.length];
            for (int i = 0; i < source.DelAdvanceModeInstanceIDs.length; i++) {
                this.DelAdvanceModeInstanceIDs[i] = new String(source.DelAdvanceModeInstanceIDs[i]);
            }
        }
        if (source.AddCustomModeInstanceIDs != null) {
            this.AddCustomModeInstanceIDs = new String[source.AddCustomModeInstanceIDs.length];
            for (int i = 0; i < source.AddCustomModeInstanceIDs.length; i++) {
                this.AddCustomModeInstanceIDs[i] = new String(source.AddCustomModeInstanceIDs[i]);
            }
        }
        if (source.DelCustomModeInstanceIDs != null) {
            this.DelCustomModeInstanceIDs = new String[source.DelCustomModeInstanceIDs.length];
            for (int i = 0; i < source.DelCustomModeInstanceIDs.length; i++) {
                this.DelCustomModeInstanceIDs[i] = new String(source.DelCustomModeInstanceIDs[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamObj(map, prefix + "CustomPolicy.", this.CustomPolicy);
        this.setParamArraySimple(map, prefix + "AddAdvanceModeInstanceIDs.", this.AddAdvanceModeInstanceIDs);
        this.setParamArraySimple(map, prefix + "DelAdvanceModeInstanceIDs.", this.DelAdvanceModeInstanceIDs);
        this.setParamArraySimple(map, prefix + "AddCustomModeInstanceIDs.", this.AddCustomModeInstanceIDs);
        this.setParamArraySimple(map, prefix + "DelCustomModeInstanceIDs.", this.DelCustomModeInstanceIDs);

    }
}

