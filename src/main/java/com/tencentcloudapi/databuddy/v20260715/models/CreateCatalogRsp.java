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

public class CreateCatalogRsp extends AbstractModel {

    /**
    * id of the newly created data directory.
    */
    @SerializedName("CatalogId")
    @Expose
    private String CatalogId;

    /**
    * Indicates whether the collection task is configured properly. The value is `true` only when the task is confirmed to be persisted; it is `false` when the task is not enabled, fails to be created, or cannot be confirmed. This field does not include the first execution result, and the directory creation result is not affected by this field.
    */
    @SerializedName("MetaCollectTaskConfigured")
    @Expose
    private Boolean MetaCollectTaskConfigured;

    /**
     * Get id of the newly created data directory. 
     * @return CatalogId id of the newly created data directory.
     */
    public String getCatalogId() {
        return this.CatalogId;
    }

    /**
     * Set id of the newly created data directory.
     * @param CatalogId id of the newly created data directory.
     */
    public void setCatalogId(String CatalogId) {
        this.CatalogId = CatalogId;
    }

    /**
     * Get Indicates whether the collection task is configured properly. The value is `true` only when the task is confirmed to be persisted; it is `false` when the task is not enabled, fails to be created, or cannot be confirmed. This field does not include the first execution result, and the directory creation result is not affected by this field. 
     * @return MetaCollectTaskConfigured Indicates whether the collection task is configured properly. The value is `true` only when the task is confirmed to be persisted; it is `false` when the task is not enabled, fails to be created, or cannot be confirmed. This field does not include the first execution result, and the directory creation result is not affected by this field.
     */
    public Boolean getMetaCollectTaskConfigured() {
        return this.MetaCollectTaskConfigured;
    }

    /**
     * Set Indicates whether the collection task is configured properly. The value is `true` only when the task is confirmed to be persisted; it is `false` when the task is not enabled, fails to be created, or cannot be confirmed. This field does not include the first execution result, and the directory creation result is not affected by this field.
     * @param MetaCollectTaskConfigured Indicates whether the collection task is configured properly. The value is `true` only when the task is confirmed to be persisted; it is `false` when the task is not enabled, fails to be created, or cannot be confirmed. This field does not include the first execution result, and the directory creation result is not affected by this field.
     */
    public void setMetaCollectTaskConfigured(Boolean MetaCollectTaskConfigured) {
        this.MetaCollectTaskConfigured = MetaCollectTaskConfigured;
    }

    public CreateCatalogRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateCatalogRsp(CreateCatalogRsp source) {
        if (source.CatalogId != null) {
            this.CatalogId = new String(source.CatalogId);
        }
        if (source.MetaCollectTaskConfigured != null) {
            this.MetaCollectTaskConfigured = new Boolean(source.MetaCollectTaskConfigured);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CatalogId", this.CatalogId);
        this.setParamSimple(map, prefix + "MetaCollectTaskConfigured", this.MetaCollectTaskConfigured);

    }
}

