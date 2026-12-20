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

public class DescribeModelListRequest extends AbstractModel {

    /**
    * <p>Model ID list. Supports up to 10, duplicates not supported.</p>
    */
    @SerializedName("ModelIds")
    @Expose
    private String [] ModelIds;

    /**
    * <p>Model name list. A maximum of 10, duplicates not supported.</p>
    */
    @SerializedName("ModelNames")
    @Expose
    private String [] ModelNames;

    /**
    * <p>Model type list, filter models of the specified type. A maximum of 10, no support for duplicates. Values: Text, Vision, Multimodal, Speech, Embedding.</p>
    */
    @SerializedName("ModelTypes")
    @Expose
    private String [] ModelTypes;

    /**
    * <p>Model tag</p>
    */
    @SerializedName("Tags")
    @Expose
    private String [] Tags;

    /**
    * <p>Number of returned results. Default value: 20. Maximum value: 100.</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>Offset. Default value: 0.</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
     * Get <p>Model ID list. Supports up to 10, duplicates not supported.</p> 
     * @return ModelIds <p>Model ID list. Supports up to 10, duplicates not supported.</p>
     */
    public String [] getModelIds() {
        return this.ModelIds;
    }

    /**
     * Set <p>Model ID list. Supports up to 10, duplicates not supported.</p>
     * @param ModelIds <p>Model ID list. Supports up to 10, duplicates not supported.</p>
     */
    public void setModelIds(String [] ModelIds) {
        this.ModelIds = ModelIds;
    }

    /**
     * Get <p>Model name list. A maximum of 10, duplicates not supported.</p> 
     * @return ModelNames <p>Model name list. A maximum of 10, duplicates not supported.</p>
     */
    public String [] getModelNames() {
        return this.ModelNames;
    }

    /**
     * Set <p>Model name list. A maximum of 10, duplicates not supported.</p>
     * @param ModelNames <p>Model name list. A maximum of 10, duplicates not supported.</p>
     */
    public void setModelNames(String [] ModelNames) {
        this.ModelNames = ModelNames;
    }

    /**
     * Get <p>Model type list, filter models of the specified type. A maximum of 10, no support for duplicates. Values: Text, Vision, Multimodal, Speech, Embedding.</p> 
     * @return ModelTypes <p>Model type list, filter models of the specified type. A maximum of 10, no support for duplicates. Values: Text, Vision, Multimodal, Speech, Embedding.</p>
     */
    public String [] getModelTypes() {
        return this.ModelTypes;
    }

    /**
     * Set <p>Model type list, filter models of the specified type. A maximum of 10, no support for duplicates. Values: Text, Vision, Multimodal, Speech, Embedding.</p>
     * @param ModelTypes <p>Model type list, filter models of the specified type. A maximum of 10, no support for duplicates. Values: Text, Vision, Multimodal, Speech, Embedding.</p>
     */
    public void setModelTypes(String [] ModelTypes) {
        this.ModelTypes = ModelTypes;
    }

    /**
     * Get <p>Model tag</p> 
     * @return Tags <p>Model tag</p>
     */
    public String [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Model tag</p>
     * @param Tags <p>Model tag</p>
     */
    public void setTags(String [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>Number of returned results. Default value: 20. Maximum value: 100.</p> 
     * @return Limit <p>Number of returned results. Default value: 20. Maximum value: 100.</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of returned results. Default value: 20. Maximum value: 100.</p>
     * @param Limit <p>Number of returned results. Default value: 20. Maximum value: 100.</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>Offset. Default value: 0.</p> 
     * @return Offset <p>Offset. Default value: 0.</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Offset. Default value: 0.</p>
     * @param Offset <p>Offset. Default value: 0.</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    public DescribeModelListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeModelListRequest(DescribeModelListRequest source) {
        if (source.ModelIds != null) {
            this.ModelIds = new String[source.ModelIds.length];
            for (int i = 0; i < source.ModelIds.length; i++) {
                this.ModelIds[i] = new String(source.ModelIds[i]);
            }
        }
        if (source.ModelNames != null) {
            this.ModelNames = new String[source.ModelNames.length];
            for (int i = 0; i < source.ModelNames.length; i++) {
                this.ModelNames[i] = new String(source.ModelNames[i]);
            }
        }
        if (source.ModelTypes != null) {
            this.ModelTypes = new String[source.ModelTypes.length];
            for (int i = 0; i < source.ModelTypes.length; i++) {
                this.ModelTypes[i] = new String(source.ModelTypes[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new String[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new String(source.Tags[i]);
            }
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "ModelIds.", this.ModelIds);
        this.setParamArraySimple(map, prefix + "ModelNames.", this.ModelNames);
        this.setParamArraySimple(map, prefix + "ModelTypes.", this.ModelTypes);
        this.setParamArraySimple(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);

    }
}

