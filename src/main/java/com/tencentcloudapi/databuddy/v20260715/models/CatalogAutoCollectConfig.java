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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CatalogAutoCollectConfig extends AbstractModel {

    /**
    * Compute resource ID. Required. After the directory is stored, the collection orchestration verifies the resource, and the collection process verifies resource availability and network.
    */
    @SerializedName("ResourceGroupId")
    @Expose
    private String ResourceGroupId;

    /**
    * Collection scheduling configuration. Required. Reuses the existing MetaCollectTriggerConfig. After the directory is stored, the existing collection process verifies it.
    */
    @SerializedName("TriggerConfig")
    @Expose
    private MetaCollectTriggerConfig TriggerConfig;

    /**
     * Get Compute resource ID. Required. After the directory is stored, the collection orchestration verifies the resource, and the collection process verifies resource availability and network. 
     * @return ResourceGroupId Compute resource ID. Required. After the directory is stored, the collection orchestration verifies the resource, and the collection process verifies resource availability and network.
     */
    public String getResourceGroupId() {
        return this.ResourceGroupId;
    }

    /**
     * Set Compute resource ID. Required. After the directory is stored, the collection orchestration verifies the resource, and the collection process verifies resource availability and network.
     * @param ResourceGroupId Compute resource ID. Required. After the directory is stored, the collection orchestration verifies the resource, and the collection process verifies resource availability and network.
     */
    public void setResourceGroupId(String ResourceGroupId) {
        this.ResourceGroupId = ResourceGroupId;
    }

    /**
     * Get Collection scheduling configuration. Required. Reuses the existing MetaCollectTriggerConfig. After the directory is stored, the existing collection process verifies it. 
     * @return TriggerConfig Collection scheduling configuration. Required. Reuses the existing MetaCollectTriggerConfig. After the directory is stored, the existing collection process verifies it.
     */
    public MetaCollectTriggerConfig getTriggerConfig() {
        return this.TriggerConfig;
    }

    /**
     * Set Collection scheduling configuration. Required. Reuses the existing MetaCollectTriggerConfig. After the directory is stored, the existing collection process verifies it.
     * @param TriggerConfig Collection scheduling configuration. Required. Reuses the existing MetaCollectTriggerConfig. After the directory is stored, the existing collection process verifies it.
     */
    public void setTriggerConfig(MetaCollectTriggerConfig TriggerConfig) {
        this.TriggerConfig = TriggerConfig;
    }

    public CatalogAutoCollectConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CatalogAutoCollectConfig(CatalogAutoCollectConfig source) {
        if (source.ResourceGroupId != null) {
            this.ResourceGroupId = new String(source.ResourceGroupId);
        }
        if (source.TriggerConfig != null) {
            this.TriggerConfig = new MetaCollectTriggerConfig(source.TriggerConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceGroupId", this.ResourceGroupId);
        this.setParamObj(map, prefix + "TriggerConfig.", this.TriggerConfig);

    }
}

