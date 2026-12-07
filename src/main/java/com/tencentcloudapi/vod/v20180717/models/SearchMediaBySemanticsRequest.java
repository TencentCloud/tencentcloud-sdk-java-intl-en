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

public class SearchMediaBySemanticsRequest extends AbstractModel {

    /**
    * <p><b>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. Customers who activate VOD on or after December 25, 2023 must set this field to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</b></p>
    */
    @SerializedName("SubAppId")
    @Expose
    private Long SubAppId;

    /**
    * <p>Content to search for</p>
    */
    @SerializedName("Text")
    @Expose
    private String Text;

    /**
    * <p>Image FileId to search for.</p><p>Input restriction: The media asset must be of the <strong>image</strong> type, and this parameter, <code>Text</code>, and <code>Url</code> are <strong>mutually exclusive and only one of them can be specified</strong>.</p>
    */
    @SerializedName("FileId")
    @Expose
    private String FileId;

    /**
    * <p>Image Url to search for.</p><p>Input restriction: The Url must point to an <strong>image</strong>, and this parameter, <code>Text</code>, and <code>FileId</code> are <strong>mutually exclusive and only one of them can be specified</strong>.</p>
    */
    @SerializedName("Url")
    @Expose
    private String Url;

    /**
    * <p>Knowledge base ID. If this parameter is left empty, the default knowledge base is used.</p>
    */
    @SerializedName("KnowledgeBaseId")
    @Expose
    private String KnowledgeBaseId;

    /**
    * <p>Number of records to return. Default value: 20.</p><p>Value range: [1, 100]</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>File type. Match any element in the set: <li>Video: video file</li> <li>Audio: audio file</li> <li>Image: image file</li></p>
    */
    @SerializedName("Categories")
    @Expose
    private String [] Categories;

    /**
    * <p>Set of category IDs. Match the categories with the specified IDs and all their subcategories.</p><li>Array length limit: 10.</li>
    */
    @SerializedName("ClassIds")
    @Expose
    private Long [] ClassIds;

    /**
    * <p>Set of tags. Match any element in the set.</p><p>Input restriction: Length limit of a single tag: 32 characters. Array length limit: 16.</p>
    */
    @SerializedName("Tags")
    @Expose
    private String [] Tags;

    /**
    * <p>Set of persons. Match segments where all the specified persons appear.</p><p>Input restriction: Array length limit: 16</p>
    */
    @SerializedName("Persons")
    @Expose
    private String [] Persons;

    /**
    * <p>Type of task to search for. Valid values:</p><ul><li>AiAnalysis.DescriptionTask </li><li>SmartSubtitle.AsrFullTextTask</li></ul>
    */
    @SerializedName("TaskTypes")
    @Expose
    private String [] TaskTypes;

    /**
     * Get <p><b>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. Customers who activate VOD on or after December 25, 2023 must set this field to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</b></p> 
     * @return SubAppId <p><b>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. Customers who activate VOD on or after December 25, 2023 must set this field to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</b></p>
     */
    public Long getSubAppId() {
        return this.SubAppId;
    }

    /**
     * Set <p><b>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. Customers who activate VOD on or after December 25, 2023 must set this field to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</b></p>
     * @param SubAppId <p><b>VOD <a href="https://www.tencentcloud.com/document/product/266/14574?from_cn_redirect=1">application</a> ID. Customers who activate VOD on or after December 25, 2023 must set this field to the application ID when accessing resources in a VOD application (whether the default application or a newly created application).</b></p>
     */
    public void setSubAppId(Long SubAppId) {
        this.SubAppId = SubAppId;
    }

    /**
     * Get <p>Content to search for</p> 
     * @return Text <p>Content to search for</p>
     */
    public String getText() {
        return this.Text;
    }

    /**
     * Set <p>Content to search for</p>
     * @param Text <p>Content to search for</p>
     */
    public void setText(String Text) {
        this.Text = Text;
    }

    /**
     * Get <p>Image FileId to search for.</p><p>Input restriction: The media asset must be of the <strong>image</strong> type, and this parameter, <code>Text</code>, and <code>Url</code> are <strong>mutually exclusive and only one of them can be specified</strong>.</p> 
     * @return FileId <p>Image FileId to search for.</p><p>Input restriction: The media asset must be of the <strong>image</strong> type, and this parameter, <code>Text</code>, and <code>Url</code> are <strong>mutually exclusive and only one of them can be specified</strong>.</p>
     */
    public String getFileId() {
        return this.FileId;
    }

    /**
     * Set <p>Image FileId to search for.</p><p>Input restriction: The media asset must be of the <strong>image</strong> type, and this parameter, <code>Text</code>, and <code>Url</code> are <strong>mutually exclusive and only one of them can be specified</strong>.</p>
     * @param FileId <p>Image FileId to search for.</p><p>Input restriction: The media asset must be of the <strong>image</strong> type, and this parameter, <code>Text</code>, and <code>Url</code> are <strong>mutually exclusive and only one of them can be specified</strong>.</p>
     */
    public void setFileId(String FileId) {
        this.FileId = FileId;
    }

    /**
     * Get <p>Image Url to search for.</p><p>Input restriction: The Url must point to an <strong>image</strong>, and this parameter, <code>Text</code>, and <code>FileId</code> are <strong>mutually exclusive and only one of them can be specified</strong>.</p> 
     * @return Url <p>Image Url to search for.</p><p>Input restriction: The Url must point to an <strong>image</strong>, and this parameter, <code>Text</code>, and <code>FileId</code> are <strong>mutually exclusive and only one of them can be specified</strong>.</p>
     */
    public String getUrl() {
        return this.Url;
    }

    /**
     * Set <p>Image Url to search for.</p><p>Input restriction: The Url must point to an <strong>image</strong>, and this parameter, <code>Text</code>, and <code>FileId</code> are <strong>mutually exclusive and only one of them can be specified</strong>.</p>
     * @param Url <p>Image Url to search for.</p><p>Input restriction: The Url must point to an <strong>image</strong>, and this parameter, <code>Text</code>, and <code>FileId</code> are <strong>mutually exclusive and only one of them can be specified</strong>.</p>
     */
    public void setUrl(String Url) {
        this.Url = Url;
    }

    /**
     * Get <p>Knowledge base ID. If this parameter is left empty, the default knowledge base is used.</p> 
     * @return KnowledgeBaseId <p>Knowledge base ID. If this parameter is left empty, the default knowledge base is used.</p>
     */
    public String getKnowledgeBaseId() {
        return this.KnowledgeBaseId;
    }

    /**
     * Set <p>Knowledge base ID. If this parameter is left empty, the default knowledge base is used.</p>
     * @param KnowledgeBaseId <p>Knowledge base ID. If this parameter is left empty, the default knowledge base is used.</p>
     */
    public void setKnowledgeBaseId(String KnowledgeBaseId) {
        this.KnowledgeBaseId = KnowledgeBaseId;
    }

    /**
     * Get <p>Number of records to return. Default value: 20.</p><p>Value range: [1, 100]</p> 
     * @return Limit <p>Number of records to return. Default value: 20.</p><p>Value range: [1, 100]</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>Number of records to return. Default value: 20.</p><p>Value range: [1, 100]</p>
     * @param Limit <p>Number of records to return. Default value: 20.</p><p>Value range: [1, 100]</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>File type. Match any element in the set: <li>Video: video file</li> <li>Audio: audio file</li> <li>Image: image file</li></p> 
     * @return Categories <p>File type. Match any element in the set: <li>Video: video file</li> <li>Audio: audio file</li> <li>Image: image file</li></p>
     */
    public String [] getCategories() {
        return this.Categories;
    }

    /**
     * Set <p>File type. Match any element in the set: <li>Video: video file</li> <li>Audio: audio file</li> <li>Image: image file</li></p>
     * @param Categories <p>File type. Match any element in the set: <li>Video: video file</li> <li>Audio: audio file</li> <li>Image: image file</li></p>
     */
    public void setCategories(String [] Categories) {
        this.Categories = Categories;
    }

    /**
     * Get <p>Set of category IDs. Match the categories with the specified IDs and all their subcategories.</p><li>Array length limit: 10.</li> 
     * @return ClassIds <p>Set of category IDs. Match the categories with the specified IDs and all their subcategories.</p><li>Array length limit: 10.</li>
     */
    public Long [] getClassIds() {
        return this.ClassIds;
    }

    /**
     * Set <p>Set of category IDs. Match the categories with the specified IDs and all their subcategories.</p><li>Array length limit: 10.</li>
     * @param ClassIds <p>Set of category IDs. Match the categories with the specified IDs and all their subcategories.</p><li>Array length limit: 10.</li>
     */
    public void setClassIds(Long [] ClassIds) {
        this.ClassIds = ClassIds;
    }

    /**
     * Get <p>Set of tags. Match any element in the set.</p><p>Input restriction: Length limit of a single tag: 32 characters. Array length limit: 16.</p> 
     * @return Tags <p>Set of tags. Match any element in the set.</p><p>Input restriction: Length limit of a single tag: 32 characters. Array length limit: 16.</p>
     */
    public String [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Set of tags. Match any element in the set.</p><p>Input restriction: Length limit of a single tag: 32 characters. Array length limit: 16.</p>
     * @param Tags <p>Set of tags. Match any element in the set.</p><p>Input restriction: Length limit of a single tag: 32 characters. Array length limit: 16.</p>
     */
    public void setTags(String [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>Set of persons. Match segments where all the specified persons appear.</p><p>Input restriction: Array length limit: 16</p> 
     * @return Persons <p>Set of persons. Match segments where all the specified persons appear.</p><p>Input restriction: Array length limit: 16</p>
     */
    public String [] getPersons() {
        return this.Persons;
    }

    /**
     * Set <p>Set of persons. Match segments where all the specified persons appear.</p><p>Input restriction: Array length limit: 16</p>
     * @param Persons <p>Set of persons. Match segments where all the specified persons appear.</p><p>Input restriction: Array length limit: 16</p>
     */
    public void setPersons(String [] Persons) {
        this.Persons = Persons;
    }

    /**
     * Get <p>Type of task to search for. Valid values:</p><ul><li>AiAnalysis.DescriptionTask </li><li>SmartSubtitle.AsrFullTextTask</li></ul> 
     * @return TaskTypes <p>Type of task to search for. Valid values:</p><ul><li>AiAnalysis.DescriptionTask </li><li>SmartSubtitle.AsrFullTextTask</li></ul>
     */
    public String [] getTaskTypes() {
        return this.TaskTypes;
    }

    /**
     * Set <p>Type of task to search for. Valid values:</p><ul><li>AiAnalysis.DescriptionTask </li><li>SmartSubtitle.AsrFullTextTask</li></ul>
     * @param TaskTypes <p>Type of task to search for. Valid values:</p><ul><li>AiAnalysis.DescriptionTask </li><li>SmartSubtitle.AsrFullTextTask</li></ul>
     */
    public void setTaskTypes(String [] TaskTypes) {
        this.TaskTypes = TaskTypes;
    }

    public SearchMediaBySemanticsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SearchMediaBySemanticsRequest(SearchMediaBySemanticsRequest source) {
        if (source.SubAppId != null) {
            this.SubAppId = new Long(source.SubAppId);
        }
        if (source.Text != null) {
            this.Text = new String(source.Text);
        }
        if (source.FileId != null) {
            this.FileId = new String(source.FileId);
        }
        if (source.Url != null) {
            this.Url = new String(source.Url);
        }
        if (source.KnowledgeBaseId != null) {
            this.KnowledgeBaseId = new String(source.KnowledgeBaseId);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Categories != null) {
            this.Categories = new String[source.Categories.length];
            for (int i = 0; i < source.Categories.length; i++) {
                this.Categories[i] = new String(source.Categories[i]);
            }
        }
        if (source.ClassIds != null) {
            this.ClassIds = new Long[source.ClassIds.length];
            for (int i = 0; i < source.ClassIds.length; i++) {
                this.ClassIds[i] = new Long(source.ClassIds[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new String[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new String(source.Tags[i]);
            }
        }
        if (source.Persons != null) {
            this.Persons = new String[source.Persons.length];
            for (int i = 0; i < source.Persons.length; i++) {
                this.Persons[i] = new String(source.Persons[i]);
            }
        }
        if (source.TaskTypes != null) {
            this.TaskTypes = new String[source.TaskTypes.length];
            for (int i = 0; i < source.TaskTypes.length; i++) {
                this.TaskTypes[i] = new String(source.TaskTypes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SubAppId", this.SubAppId);
        this.setParamSimple(map, prefix + "Text", this.Text);
        this.setParamSimple(map, prefix + "FileId", this.FileId);
        this.setParamSimple(map, prefix + "Url", this.Url);
        this.setParamSimple(map, prefix + "KnowledgeBaseId", this.KnowledgeBaseId);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamArraySimple(map, prefix + "Categories.", this.Categories);
        this.setParamArraySimple(map, prefix + "ClassIds.", this.ClassIds);
        this.setParamArraySimple(map, prefix + "Tags.", this.Tags);
        this.setParamArraySimple(map, prefix + "Persons.", this.Persons);
        this.setParamArraySimple(map, prefix + "TaskTypes.", this.TaskTypes);

    }
}

