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
package com.tencentcloudapi.antiddos.v20250903.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyDDoSProtectionPolicyRequest extends AbstractModel {

    /**
    * <p>Protected instance ID.</p>
    */
    @SerializedName("ProtectionId")
    @Expose
    private String ProtectionId;

    /**
    * <p>Protection policy.</p><p>Partial modification is supported: For each sub-policy under <code>ProtectionPolicy</code>, sub-policies not passed in the input parameters remain unchanged.</p>
    */
    @SerializedName("ProtectionPolicy")
    @Expose
    private ProtectionPolicy ProtectionPolicy;

    /**
     * Get <p>Protected instance ID.</p> 
     * @return ProtectionId <p>Protected instance ID.</p>
     */
    public String getProtectionId() {
        return this.ProtectionId;
    }

    /**
     * Set <p>Protected instance ID.</p>
     * @param ProtectionId <p>Protected instance ID.</p>
     */
    public void setProtectionId(String ProtectionId) {
        this.ProtectionId = ProtectionId;
    }

    /**
     * Get <p>Protection policy.</p><p>Partial modification is supported: For each sub-policy under <code>ProtectionPolicy</code>, sub-policies not passed in the input parameters remain unchanged.</p> 
     * @return ProtectionPolicy <p>Protection policy.</p><p>Partial modification is supported: For each sub-policy under <code>ProtectionPolicy</code>, sub-policies not passed in the input parameters remain unchanged.</p>
     */
    public ProtectionPolicy getProtectionPolicy() {
        return this.ProtectionPolicy;
    }

    /**
     * Set <p>Protection policy.</p><p>Partial modification is supported: For each sub-policy under <code>ProtectionPolicy</code>, sub-policies not passed in the input parameters remain unchanged.</p>
     * @param ProtectionPolicy <p>Protection policy.</p><p>Partial modification is supported: For each sub-policy under <code>ProtectionPolicy</code>, sub-policies not passed in the input parameters remain unchanged.</p>
     */
    public void setProtectionPolicy(ProtectionPolicy ProtectionPolicy) {
        this.ProtectionPolicy = ProtectionPolicy;
    }

    public ModifyDDoSProtectionPolicyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyDDoSProtectionPolicyRequest(ModifyDDoSProtectionPolicyRequest source) {
        if (source.ProtectionId != null) {
            this.ProtectionId = new String(source.ProtectionId);
        }
        if (source.ProtectionPolicy != null) {
            this.ProtectionPolicy = new ProtectionPolicy(source.ProtectionPolicy);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ProtectionId", this.ProtectionId);
        this.setParamObj(map, prefix + "ProtectionPolicy.", this.ProtectionPolicy);

    }
}

