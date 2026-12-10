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

public class QueryStorage extends AbstractModel {

    /**
    * <p>SQL script content. Content must be passed in base64.</p>
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * <p>Storage path</p>
    */
    @SerializedName("StoragePath")
    @Expose
    private String StoragePath;

    /**
    * <p>Storage type. For details, see platform_business.Workspace.StorageType.</p>
    */
    @SerializedName("StorageType")
    @Expose
    private Long StorageType;

    /**
     * Get <p>SQL script content. Content must be passed in base64.</p> 
     * @return Content <p>SQL script content. Content must be passed in base64.</p>
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set <p>SQL script content. Content must be passed in base64.</p>
     * @param Content <p>SQL script content. Content must be passed in base64.</p>
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get <p>Storage path</p> 
     * @return StoragePath <p>Storage path</p>
     */
    public String getStoragePath() {
        return this.StoragePath;
    }

    /**
     * Set <p>Storage path</p>
     * @param StoragePath <p>Storage path</p>
     */
    public void setStoragePath(String StoragePath) {
        this.StoragePath = StoragePath;
    }

    /**
     * Get <p>Storage type. For details, see platform_business.Workspace.StorageType.</p> 
     * @return StorageType <p>Storage type. For details, see platform_business.Workspace.StorageType.</p>
     */
    public Long getStorageType() {
        return this.StorageType;
    }

    /**
     * Set <p>Storage type. For details, see platform_business.Workspace.StorageType.</p>
     * @param StorageType <p>Storage type. For details, see platform_business.Workspace.StorageType.</p>
     */
    public void setStorageType(Long StorageType) {
        this.StorageType = StorageType;
    }

    public QueryStorage() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QueryStorage(QueryStorage source) {
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.StoragePath != null) {
            this.StoragePath = new String(source.StoragePath);
        }
        if (source.StorageType != null) {
            this.StorageType = new Long(source.StorageType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamSimple(map, prefix + "StoragePath", this.StoragePath);
        this.setParamSimple(map, prefix + "StorageType", this.StorageType);

    }
}

