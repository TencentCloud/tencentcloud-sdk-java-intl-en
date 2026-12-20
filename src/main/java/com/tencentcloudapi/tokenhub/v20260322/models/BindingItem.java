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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class BindingItem extends AbstractModel {

    /**
    * <p>Resource ID (model ID or service ID).</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>Resource type. Value: endpoint (inference service), model. It is recommended to bind endpoint. Binding model is about to go offline. API keys already bound to model are still usable, but the console will not show the model bound list.</p><p>Enumeration values:</p><ul><li>endpoint: bind to endpoint (default inference service or custom inference service)</li></ul>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>Resource status</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
     * Get <p>Resource ID (model ID or service ID).</p> 
     * @return ResourceId <p>Resource ID (model ID or service ID).</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>Resource ID (model ID or service ID).</p>
     * @param ResourceId <p>Resource ID (model ID or service ID).</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>Resource type. Value: endpoint (inference service), model. It is recommended to bind endpoint. Binding model is about to go offline. API keys already bound to model are still usable, but the console will not show the model bound list.</p><p>Enumeration values:</p><ul><li>endpoint: bind to endpoint (default inference service or custom inference service)</li></ul> 
     * @return ResourceType <p>Resource type. Value: endpoint (inference service), model. It is recommended to bind endpoint. Binding model is about to go offline. API keys already bound to model are still usable, but the console will not show the model bound list.</p><p>Enumeration values:</p><ul><li>endpoint: bind to endpoint (default inference service or custom inference service)</li></ul>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>Resource type. Value: endpoint (inference service), model. It is recommended to bind endpoint. Binding model is about to go offline. API keys already bound to model are still usable, but the console will not show the model bound list.</p><p>Enumeration values:</p><ul><li>endpoint: bind to endpoint (default inference service or custom inference service)</li></ul>
     * @param ResourceType <p>Resource type. Value: endpoint (inference service), model. It is recommended to bind endpoint. Binding model is about to go offline. API keys already bound to model are still usable, but the console will not show the model bound list.</p><p>Enumeration values:</p><ul><li>endpoint: bind to endpoint (default inference service or custom inference service)</li></ul>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>Resource status</p> 
     * @return Status <p>Resource status</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Resource status</p>
     * @param Status <p>Resource status</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    public BindingItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BindingItem(BindingItem source) {
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "Status", this.Status);

    }
}

