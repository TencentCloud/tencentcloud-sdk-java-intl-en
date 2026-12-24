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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DeleteAIGWLLMCustomModelRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Custom model ID. It starts with cm- and the rest can only contain letters, digits, hyphens (-), underscores (_), and periods (.), and it must belong to this instance. The ID returned by the create API is cm- plus 8 hexadecimal characters.</p>
    */
    @SerializedName("CustomModelId")
    @Expose
    private String CustomModelId;

    /**
     * Get <p>Gateway instance ID.</p> 
     * @return GatewayId <p>Gateway instance ID.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Gateway instance ID.</p>
     * @param GatewayId <p>Gateway instance ID.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>Custom model ID. It starts with cm- and the rest can only contain letters, digits, hyphens (-), underscores (_), and periods (.), and it must belong to this instance. The ID returned by the create API is cm- plus 8 hexadecimal characters.</p> 
     * @return CustomModelId <p>Custom model ID. It starts with cm- and the rest can only contain letters, digits, hyphens (-), underscores (_), and periods (.), and it must belong to this instance. The ID returned by the create API is cm- plus 8 hexadecimal characters.</p>
     */
    public String getCustomModelId() {
        return this.CustomModelId;
    }

    /**
     * Set <p>Custom model ID. It starts with cm- and the rest can only contain letters, digits, hyphens (-), underscores (_), and periods (.), and it must belong to this instance. The ID returned by the create API is cm- plus 8 hexadecimal characters.</p>
     * @param CustomModelId <p>Custom model ID. It starts with cm- and the rest can only contain letters, digits, hyphens (-), underscores (_), and periods (.), and it must belong to this instance. The ID returned by the create API is cm- plus 8 hexadecimal characters.</p>
     */
    public void setCustomModelId(String CustomModelId) {
        this.CustomModelId = CustomModelId;
    }

    public DeleteAIGWLLMCustomModelRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteAIGWLLMCustomModelRequest(DeleteAIGWLLMCustomModelRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.CustomModelId != null) {
            this.CustomModelId = new String(source.CustomModelId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "CustomModelId", this.CustomModelId);

    }
}

