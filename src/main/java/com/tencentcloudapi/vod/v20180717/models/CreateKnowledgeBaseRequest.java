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
package com.tencentcloudapi.vod.v20180717.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateKnowledgeBaseRequest extends AbstractModel {

    /**
    * <p>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. For customers who activated VOD on or after December 25, 2023, this field must be set to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</p>
    */
    @SerializedName("SubAppId")
    @Expose
    private Long SubAppId;

    /**
    * <p>Knowledge base name. Length limit: 1-64 characters.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Knowledge base description. Length limit: up to 256 characters.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Index type of the knowledge base.</p><p>Valid values:</p><ul><li>Semantic: Semantic index</li><li>DNA: DNA index</li></ul><p>Default value: Semantic</p>
    */
    @SerializedName("IndexType")
    @Expose
    private String IndexType;

    /**
    * <p>Media types allowed for ingestion.</p><p>Valid values:</p><ul><li>Video: Video</li><li>Image: Image</li></ul><p>Default value: Video</p>
    */
    @SerializedName("MediaType")
    @Expose
    private String MediaType;

    /**
     * Get <p>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. For customers who activated VOD on or after December 25, 2023, this field must be set to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</p> 
     * @return SubAppId <p>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. For customers who activated VOD on or after December 25, 2023, this field must be set to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</p>
     */
    public Long getSubAppId() {
        return this.SubAppId;
    }

    /**
     * Set <p>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. For customers who activated VOD on or after December 25, 2023, this field must be set to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</p>
     * @param SubAppId <p>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. For customers who activated VOD on or after December 25, 2023, this field must be set to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</p>
     */
    public void setSubAppId(Long SubAppId) {
        this.SubAppId = SubAppId;
    }

    /**
     * Get <p>Knowledge base name. Length limit: 1-64 characters.</p> 
     * @return Name <p>Knowledge base name. Length limit: 1-64 characters.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Knowledge base name. Length limit: 1-64 characters.</p>
     * @param Name <p>Knowledge base name. Length limit: 1-64 characters.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Knowledge base description. Length limit: up to 256 characters.</p> 
     * @return Description <p>Knowledge base description. Length limit: up to 256 characters.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Knowledge base description. Length limit: up to 256 characters.</p>
     * @param Description <p>Knowledge base description. Length limit: up to 256 characters.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Index type of the knowledge base.</p><p>Valid values:</p><ul><li>Semantic: Semantic index</li><li>DNA: DNA index</li></ul><p>Default value: Semantic</p> 
     * @return IndexType <p>Index type of the knowledge base.</p><p>Valid values:</p><ul><li>Semantic: Semantic index</li><li>DNA: DNA index</li></ul><p>Default value: Semantic</p>
     */
    public String getIndexType() {
        return this.IndexType;
    }

    /**
     * Set <p>Index type of the knowledge base.</p><p>Valid values:</p><ul><li>Semantic: Semantic index</li><li>DNA: DNA index</li></ul><p>Default value: Semantic</p>
     * @param IndexType <p>Index type of the knowledge base.</p><p>Valid values:</p><ul><li>Semantic: Semantic index</li><li>DNA: DNA index</li></ul><p>Default value: Semantic</p>
     */
    public void setIndexType(String IndexType) {
        this.IndexType = IndexType;
    }

    /**
     * Get <p>Media types allowed for ingestion.</p><p>Valid values:</p><ul><li>Video: Video</li><li>Image: Image</li></ul><p>Default value: Video</p> 
     * @return MediaType <p>Media types allowed for ingestion.</p><p>Valid values:</p><ul><li>Video: Video</li><li>Image: Image</li></ul><p>Default value: Video</p>
     */
    public String getMediaType() {
        return this.MediaType;
    }

    /**
     * Set <p>Media types allowed for ingestion.</p><p>Valid values:</p><ul><li>Video: Video</li><li>Image: Image</li></ul><p>Default value: Video</p>
     * @param MediaType <p>Media types allowed for ingestion.</p><p>Valid values:</p><ul><li>Video: Video</li><li>Image: Image</li></ul><p>Default value: Video</p>
     */
    public void setMediaType(String MediaType) {
        this.MediaType = MediaType;
    }

    public CreateKnowledgeBaseRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateKnowledgeBaseRequest(CreateKnowledgeBaseRequest source) {
        if (source.SubAppId != null) {
            this.SubAppId = new Long(source.SubAppId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.IndexType != null) {
            this.IndexType = new String(source.IndexType);
        }
        if (source.MediaType != null) {
            this.MediaType = new String(source.MediaType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SubAppId", this.SubAppId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "IndexType", this.IndexType);
        this.setParamSimple(map, prefix + "MediaType", this.MediaType);

    }
}

