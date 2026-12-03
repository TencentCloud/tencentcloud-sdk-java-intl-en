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

public class ResourceProtection extends AbstractModel {

    /**
    * <p>Six-segment resource identifier of the protected resource.</p>
    */
    @SerializedName("Resource")
    @Expose
    private String Resource;

    /**
    * <p>ID of the protection instance bound to the resource.</p>
    */
    @SerializedName("ProtectionId")
    @Expose
    private String ProtectionId;

    /**
     * Get <p>Six-segment resource identifier of the protected resource.</p> 
     * @return Resource <p>Six-segment resource identifier of the protected resource.</p>
     */
    public String getResource() {
        return this.Resource;
    }

    /**
     * Set <p>Six-segment resource identifier of the protected resource.</p>
     * @param Resource <p>Six-segment resource identifier of the protected resource.</p>
     */
    public void setResource(String Resource) {
        this.Resource = Resource;
    }

    /**
     * Get <p>ID of the protection instance bound to the resource.</p> 
     * @return ProtectionId <p>ID of the protection instance bound to the resource.</p>
     */
    public String getProtectionId() {
        return this.ProtectionId;
    }

    /**
     * Set <p>ID of the protection instance bound to the resource.</p>
     * @param ProtectionId <p>ID of the protection instance bound to the resource.</p>
     */
    public void setProtectionId(String ProtectionId) {
        this.ProtectionId = ProtectionId;
    }

    public ResourceProtection() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ResourceProtection(ResourceProtection source) {
        if (source.Resource != null) {
            this.Resource = new String(source.Resource);
        }
        if (source.ProtectionId != null) {
            this.ProtectionId = new String(source.ProtectionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Resource", this.Resource);
        this.setParamSimple(map, prefix + "ProtectionId", this.ProtectionId);

    }
}

