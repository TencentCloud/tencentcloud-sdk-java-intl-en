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

public class FieldInfo extends AbstractModel {

    /**
    * <p>Field name</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Field description</p>
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * <p>Field type</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Language type</p>
    */
    @SerializedName("Lang")
    @Expose
    private String Lang;

    /**
    * <p>Field content or code snippet</p>
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * <p>Field sample value</p>
    */
    @SerializedName("SampleValues")
    @Expose
    private String [] SampleValues;

    /**
     * Get <p>Field name</p> 
     * @return Name <p>Field name</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Field name</p>
     * @param Name <p>Field name</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Field description</p> 
     * @return Comment <p>Field description</p>
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set <p>Field description</p>
     * @param Comment <p>Field description</p>
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get <p>Field type</p> 
     * @return Type <p>Field type</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Field type</p>
     * @param Type <p>Field type</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Language type</p> 
     * @return Lang <p>Language type</p>
     */
    public String getLang() {
        return this.Lang;
    }

    /**
     * Set <p>Language type</p>
     * @param Lang <p>Language type</p>
     */
    public void setLang(String Lang) {
        this.Lang = Lang;
    }

    /**
     * Get <p>Field content or code snippet</p> 
     * @return Content <p>Field content or code snippet</p>
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set <p>Field content or code snippet</p>
     * @param Content <p>Field content or code snippet</p>
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get <p>Field sample value</p> 
     * @return SampleValues <p>Field sample value</p>
     */
    public String [] getSampleValues() {
        return this.SampleValues;
    }

    /**
     * Set <p>Field sample value</p>
     * @param SampleValues <p>Field sample value</p>
     */
    public void setSampleValues(String [] SampleValues) {
        this.SampleValues = SampleValues;
    }

    public FieldInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public FieldInfo(FieldInfo source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Lang != null) {
            this.Lang = new String(source.Lang);
        }
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.SampleValues != null) {
            this.SampleValues = new String[source.SampleValues.length];
            for (int i = 0; i < source.SampleValues.length; i++) {
                this.SampleValues[i] = new String(source.SampleValues[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Lang", this.Lang);
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamArraySimple(map, prefix + "SampleValues.", this.SampleValues);

    }
}

